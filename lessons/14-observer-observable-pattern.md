# Observer-Observable Pattern

Where delegation was for **one to one** relationships, Observer is used for **one to many** relationships. 

-   When one object changes state, all of its dependents are notified and updated automatically. 

-   One object is the (subject) and then we have multiple (dependents) that care about that object. 

#### Weather Station

Let's take the example of a **weather station**. The weather station's job is to collect information like temperature, humidity, etc. 

The Weather Station is the one.. in the **one to many** definition and we can call the one - the subject 

-   The **observers** will be **many**

The observers want the most up to date information that this weather station retrieves. So, imagine the weather station got new information once every hour and our first observer will be the **current display**. The second observer will be in charge of forecasting. 

-   In the observer pattern, we have something called a subscription (the **observers** need to register for a **subscription** for the **subject**)

The registration goes from the observer to the subject. Whenever something changes in the subject, the subject will broadcast a message to all of its observers. 

-   New data gets populated into the weather station and the subject will broadcast a message to all of its observers. 

We can handle this in many ways. We could have an update in the Current Display which gets called by the subject. And in that  update function, you have a handler that does whatever it needs to do when the data changes.

In the case of the CurrentDisplay, we could set a local variable. In the Forecast Display, we could set a list of all the historical things.

**Recap**: One subject and multiple observers (fan out)

#### Why do we use observer pattern?

If the observers were responsible for getting the data from the subject, they would have to constantly **poll** the **subject** to ask (Did anything change? Did anything change? ...  This would not be efficient)

The number of observers would ultimately multiply the number of polling required. 

#### The solution

We do the opposite. 

All we have is one update occurring, and that's getting pushed to all the observers. 

-   allows for **loose coupling** (allows systems to operate independently) - the subjects **doesn't have to know** about the observers
-   great for testability when you're only testing one component

#### Class Diagram Example

```mermaid
classDiagram
  class Subject {
    <<interface>>
    register()
    remove()
    notify()
  }
  class Observer {
    <<interface>>
    update()
  }
  class WeatherStation {
    temp
    humidity
  }
  Subject <|.. WeatherStation
  Observer <|.. CurrentConditions
  Observer <|.. ForecastConditions
  WeatherStation --> Observer : notifies
```

Let's define an interface called Subject (the thing that broadcasts the messages out)

**Subject (interface)**

-   register() - add's an observer
-   remove() - removes an observer
-   notify() - broadcasts a message to all the observers

Next, let's create a **concrete class** called WeatherStation. The WeatherStation will implement the Subject interface and it will define the three methods above (register, remove, notify) 

Next we need a separate interface to represent the observers. 

We will call this interface Observer 

**Observer (interface)**

-   update()

The observers will implement the update method because that's what's going to tell the weather station what it should do with the observer when a change event happens. 

**The Subject:**

-   WeatherStation
    -   temp
    -   humidity 

**Our Observers:**

-   CurrentConditions (implements Observer)
    -   temp
    -   humidity
    -   getCurrent()
-   ForecastConditions (implements Observer)
    -   lastSevenDays()

**Recap**:

We have a WeatherStation that is our Subject. We register the current conditions concrete classes which are of interface observer type. Whenever there is an update the temp and humidity, let's propagate that update into the observer classes by calling the update method. 

#### Code Example:

`Subject.java`

```java
interface Subject {
    public void registerObserver(Observer o); // takes in an observer
    public void removeObserver(Observer o);
    public void notifyObservers(); // calls the update method for all the observers
}
```

`Observer.java`

```java
interface Observer {
    public void update(int temp, int humidity); // whenever the update is triggered, here is the new measurement
}
```

`WeatherStation.java`

```java
import java.util.ArrayList;
import java.util.List;

class WeatherStation implements Subject {
    private List<Observer> observers;
    private int temp; // keep track of last recorded temp and humidity
    private int humidity;

    public WeatherStation() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
      // take in the observer being passed and add it to the observer array
    }

    @Override
    public void removeObserver(Observer o) {
        int observerIndex = observers.indexOf(o); //Do I have this observer?
        if (observerIndex >= 0) {
            observers.remove(observerIndex);
        }
    }

    @Override
    public void notifyObservers() {
        observers.forEach(o -> o.update(temp, humidity));
      // taking all of the observers, and for every one, calling the update method with the temperature and the humidity
    }

    public void measurementsChanged(int temp, int humidity) {
      // called on the weather station object. (whenever someone does a recording of that weather station, they will call the weather station's measurementsChanged function, pass in the new temp and humidity, set locally, and then call the notify observers method, )
        this.temp = temp;
        this.humidity = humidity;
        notifyObservers();
    }
}
```

`ForecastDisplay.java`

```java
import java.util.ArrayList;
import java.util.List;

class ForecastDisplay implements Observer {

    private List<Integer> tempHistory;
    private List<Integer> humidityHistory;

    public ForecastDisplay(Subject weatherStation) {
        tempHistory = new ArrayList<>();
        humidityHistory = new ArrayList<>();
        weatherStation.registerObserver(this); // subscribe to the Subject
    }

    @Override
    public void update(int temp, int humidity) {
        this.tempHistory.add(temp);
        this.humidityHistory.add(humidity);
        display7DayHistory();
    }

    public void display7DayHistory() {
        //Print Last 7 days History of Temperature and Humidity
        System.out.println("Temperature History: " +
                tempHistory.subList(Math.max(tempHistory.size() - 7, 0), tempHistory.size()));
        System.out.println("Humidity History: " +
                humidityHistory.subList(Math.max(humidityHistory.size() - 7, 0), humidityHistory.size()));

    }
}
```

`CurrentConditionsDisplay.java`

```java
class CurrentConditionsDisplay implements Observer {

    private int temp;
    private int humidity;

    public CurrentConditionsDisplay(Subject weatherStation) {
      // this refers to this instance of the current conditions display class. We are registering ourselves with the subject
        weatherStation.registerObserver(this);
    }

    @Override
    public void update(int temp, int humidity) {
        this.temp = temp;
        this.humidity = humidity;
        displayCurrent();
    }

    public void displayCurrent() {
        System.out.println("Current Temperature: " + temp);
        System.out.println("Current Humidity: " + humidity);
    }
}
```

`ObserverPattern.java`

```java
import java.util.Random;

public class ObserverPattern {

    public static void main(String[] args) throws InterruptedException {
        //Create the data object (publisher / topic)
        WeatherStation weatherStation = new WeatherStation();

        //Create and register our displays (observers / subscribers)
        CurrentConditionsDisplay currentConditionsDisplay =
                new CurrentConditionsDisplay(weatherStation);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherStation);

        //Simulate updates
        for (int i = 0; i < 5; i++) {
            System.out.println("\n--- Update " + i + " ---");

            int randomTemp = getRandomInt(-50, 40);
            int randomHumidity = getRandomInt(0, 100);

            weatherStation.measurementsChanged(randomTemp, randomHumidity);

            Thread.sleep(1000);
        }
    }

    private static int getRandomInt(int min, int max) {
        Random rand = new Random();
        return rand.nextInt(max + 1 - min) + min;
    }
}
```

Don't forget to add your imports!

-   `import java.util.ArrayList;`
-   `import java.util.List;`
-   `import java.util.Random;`

**References**

Design Patterns in this tutorial have been inspired from the following resource:

Sierra, K. and Bates, B., 2008. *Head First Java*. Sebastopol: O'Reilly Media, Inc.

---

[Previous: Decorator Pattern](13-decorator-pattern.md) | [All lessons](../README.md) | [Next: Algorithms and Big O](15-algorithms-and-big-o.md)
