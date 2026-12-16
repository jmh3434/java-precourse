# Delegation Pattern

We can use the delegation pattern in order to achieve the following

-   Delegation can be an alternative to inheritance
-   Delegation means that you use an object of another class as an instance variable, and forward messages to the instance.

When you delegate, you are simply calling up some class which knows what must be done. You do not really care how it does it, all you care about is that the class you are calling knows what needs doing.

#### Example Using Delegation

**We are passing the responsibility to someone else.** In OOP, delegation is when you pass a task of an object to another one. 

Let's imagine that we need to build an application and for that we need:

-   a coder
-   a designer 

We are looking for people who can code and who can design.. 

```java
class DelegationDemonstration {
  // we will add the main method here
}
interface WhoCanCode {
    void writeCode();
}
interface WhoCanDesign {
    void design();
}
```

Now, we are going to hire an employee who is capable of doing both of these (coding and designing). This employee must implement the methods from our interfaces. 

```java
class Employee implements WhoCanCode, WhoCanDesign {
    @Override
    public void writeCode() {
    }
    @Override
    public void design() {
    }
}
```

This employee is smart enough to **delegate** responsibility to someone else. 

Let's say we are searching for a coder, and we find this coder (this person is a Swift coder)...

Notice the **implements** keyword. Remember, this is how we **implement** the methods from an **interface**!

```java
class SwiftDeveloper implements WhoCanCode {
    @Override
    public void writeCode() {
        System.out.println("I'm writing Swift Code");
    }
}
class UXDesigner implements  WhoCanDesign {
    @Override
    public void design() {
        System.out.println("I'm designing UX");
    }
}
```

Now, what the `Employee` will do.. it will take an instance of `WhoCanCode` ...coder and designer

Whenever there is an employee, it will take a coder and a designer, and pass that responsibility to them. 

```java
class Employee implements WhoCanCode, WhoCanDesign {
    WhoCanCode developer;
    WhoCanDesign designer;

    public Employee(WhoCanCode developer, WhoCanDesign designer){
        this.developer = developer;
        this.designer = designer;
    }

    @Override
    public void writeCode() {
        developer.writeCode();
    }
    @Override
    public void design() {
        designer.design();
    }
}
```

To execute this, we need a main method!

```java
public class DelegationDemonstration {
    public static void main(String[] args){

        SwiftDeveloper swiftDev = new SwiftDeveloper();
        UXDesigner designer = new UXDesigner();

        Employee james = new Employee(swiftDev,designer);

        james.writeCode();
        james.design();
    }
}
```

Now, we could easily add in a new Kotlin developer too!

```java
class KotlinDeveloper implements WhoCanCode {
    @Override
    public void writeCode() {
        System.out.println("I'm writing Kotlin Code");
    }
}
```

and update the main method ...

```java
public class DelegationDemonstration {
    public static void main(String[] args){

        SwiftDeveloper swiftDev = new SwiftDeveloper();
        UXDesigner designer = new UXDesigner();
        KotlinDeveloper kotlinDev = new KotlinDeveloper();

        Employee james = new Employee(swiftDev,designer);
        Employee david = new Employee(kotlinDev,designer);

        james.writeCode();
        james.design();

        david.writeCode();
        david.design();
    }
}
```

#### Delegation Pattern Summary

-   Reduce the coupling of methods to their class
-   Use for components that behave identically, but realize that this situation can change in the future.
-   If you need to use functionality in another class but you do not want to change that functionality then use delegation instead of inheritance.

Here's the full code for your clarification..

```java
public class DelegationDemonstration {
    public static void main(String[] args){

        SwiftDeveloper swiftDev = new SwiftDeveloper();
        UXDesigner designer = new UXDesigner();

        Employee james = new Employee(swiftDev,designer);

        james.writeCode();
        james.design();

        // Your assignment: add a KotlinDeveloper and hire david
    }
}

interface WhoCanCode {
    void writeCode();
}
interface WhoCanDesign {
    void design();
}

class Employee implements WhoCanCode, WhoCanDesign {
    WhoCanCode developer;
    WhoCanDesign designer;

    public Employee(WhoCanCode developer, WhoCanDesign designer){
        this.developer = developer;
        this.designer = designer;
    }

    @Override
    public void writeCode() {
        developer.writeCode();
    }
    @Override
    public void design() {
        designer.design();
    }
}

class SwiftDeveloper implements WhoCanCode {
    @Override
    public void writeCode() {
        System.out.println("I'm writing Swift Code");
    }
}
class UXDesigner implements  WhoCanDesign {
    @Override
    public void design() {
        System.out.println("I'm designing UX");
    }
}
```

**References**

Design Patterns in this tutorial have been inspired from the following resource:

Sierra, K. and Bates, B., 2008. *Head First Java*. Sebastopol: O'Reilly Media, Inc.

## Delegation Assignment

Assignment Part 1

-   use the Delegation Code and add a class that implements `WhoCanCode`.
-   In the console, you should see ``"I'm writing Kotlin Code"``
-   upload your code 

Assignment Part 2 

-   it is important that you understand what is going on in the code. Please provide **comments** throughout each class and interface explaining what each part does in your code
-   comment and explain the new class that you have implemented called "KotlinDeveloper"

---

[Previous: Model View Controller](09-model-view-controller.md) | [All lessons](../README.md) | [Next: Singleton Pattern In Java](11-singleton-pattern-in-java.md)
