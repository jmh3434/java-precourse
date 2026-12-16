# Singleton Pattern In Java

A Singleton is a class that can only have one object (an instance of the class). 

The Singleton pattern ensures a class has only one instance and provides a global point of access to it. 

#### Singleton Use

1.   Allows for lazy loading. This means that we can initialize your object creation - only when you need it. We could use a global variable which would be created at the init step up your project. 
2.   When you only need one instance. One example could be a Database Connection. Maybe in some applications you only want one database connection. Restrict databases connections through a class. 
     -   What if you are building a Tesla Car Guidance System - it only makes sense to have one instance of the guidance system initialized at one time because the system could be performing actions on the hardware of the car. Don't want conflicting instructions in a moving car!

#### How it works

Three main things to know about the Singleton pattern.

1.   Create a class with a private constructor. (We are closing the abiliy of external classes to create an instance of this class)

2.   We need a **private static instance** of the class we are using. 

     So if our constructor is private, how do we actually create an instance of the class? 

     We have a factory method that's responsible for creating an instance.

3.   We have a Factory method for creation (a static method for creation)

### Example

```java
public static TeslaCar getInstance() {
  if (teslacar == null) {
    teslacar = new TeslaCar();
  }
  return teslacar;
}
```

-   teslacar is a class level static variable
-   create a new tesla car instance and return that back if one doesn't exist

#### The Problem With This Code

The multithreading world causes issues here! 

Take the example of two threads 

-   thread 1
-   thread 2

These two threads operate on the same machine and they want an instance of the teslacar. Remember that in the `TeslaCar` class, it will be controlling the guidance system, so its super important to only create one instance of the teslacar.. never more than 1!

Let's say the first thread enters our code block from above. 

We create a new `TeslaCar` instance. 

What happens if we have thread 2 which also calls this method at exactly the same time? 

Both of these threads both think that the instance is null. 

Whichever thread finishes last will override the teslacar with whatever instance it has created. 

#### The Fix

We could use a synchronized block which ensures that only one thread can enter a piece of code at once so we don't run into this problem.

### The Code

```java
class TeslaCar {

    // class level static instance
    private static TeslaCar car;

    // private constructor to prevent multiple instances
    private TeslaCar(){}

    // factory method to retrieve instance
    // synchronized: only one thread can be in here at a time
    public static synchronized TeslaCar getInstance(){
        if (car == null){
            car = new TeslaCar();
        }
        return car;
    }
}

// main method
public class Singleton {
    public static void main(String[] args){
        TeslaCar car1 = TeslaCar.getInstance();
        TeslaCar car2 = TeslaCar.getInstance();

        System.out.println(car1);
        System.out.println(car2);
    }
}
```

-   the private static instance of the TeslaCar class called car
-   create a private constructor of the TeslaCar type that does nothing (prevent external callers from creating an instance UNLESS they are using our factory method)
-   Factory method - check to see if the car is null (Is this the first time entering this block?)
    -   taking care of multithreading with synchronized keyword
    -   create a new instance of the TeslaCar and assign it to car!

#### Summary Singleton

If you take look in the console, you'll see the same instance of the TeslaCar object. 

-   we know we created the Singleton correctly!

Singleton - We ensured that a class only has one instance and provided a global point of access to it. 

**References**

Design Patterns in this tutorial have been inspired from the following resource:

Sierra, K. and Bates, B., 2008. *Head First Java*. Sebastopol: O'Reilly Media, Inc.

---

[Previous: Delegation Pattern](10-delegation-pattern.md) | [All lessons](../README.md) | [Next: Strategy Pattern](12-strategy-pattern.md)
