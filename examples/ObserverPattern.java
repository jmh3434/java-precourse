import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Lesson 14: one weather station updates every display.
class ObserverPattern {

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

interface Subject {
    public void registerObserver(Observer o); // takes in an observer
    public void removeObserver(Observer o);
    public void notifyObservers(); // calls the update method for all the observers
}

interface Observer {
    public void update(int temp, int humidity); // whenever the update is triggered, here is the new measurement
}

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
