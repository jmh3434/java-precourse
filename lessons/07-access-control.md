# Access Control

Access control is a method of restricting access in Java but in every programming language you will encounter as well.

Access control restricts the access of certain members of a class to specific parts of a program

There are four access modifiers in Java. They are:

1.  public

2.  protected

3.  default

4.  private

    *private* is the most restrictive access modifier and *public* is the least restrictive access modifier.

```
access-modifier  data-type  variable-name;
```

A private Str

`private int side;`

In a similar way we can apply access modifiers to methods or classes although

| Access Modifier | Accessible by classes in the same package | Accessible by classes in other packages | Accessible by subclasses in the same package | Accessible by subclasses in other packages |
| --------------- | ----------------------------------------- | --------------------------------------- | -------------------------------------------- | ------------------------------------------ |
| Public          | Yes                                       | Yes                                     | Yes                                          | Yes                                        |
| Protected       | Yes                                       | No                                      | Yes                                          | Yes                                        |
| Package         | Yes                                       | No                                      | Yes                                          | No                                         |
| Private         | No                                        | No                                      | No                                           | No                                         |

#### Why Do We Need Access Control?

```java
public class AccessControl {

    public static void main(String[] args){
        Pizza pizza = new Pizza();
        pizza.pizzaCost = -5.00; // pizza becomes negative accidentally!
    }
}
class Pizza {
    int  orderNumber;
    String  pizzaName;
    double  pizzaCost;

    // Methods which operate on above data
}
```

Although above code is syntactically correct, it is logically incorrect!

Current Access Modifier: **Package Private** or **no modifier** 

The access modifier for all the three data members is *default*. 

This data is accessible throughout the package, a programmer might, by mistake, try to make an pizza's cost  negative as shown in the code example. 

#### The Fix! Don't forget getters and setters

```java
public class AccessControl {

    public static void main(String[] args){

        Pizza pizza = new Pizza();
        pizza.setPizzaCost(-5.00);  //Gives error as pizza cost cannot be negative
        pizza.setPizzaCost(10.00);  //Pizza cost will be assigned 10

        System.out.print("Pizza Cost is: " + pizza.getPizzaCost());
    }
}
class Pizza {
    private int orderNumber;
    private String pizzaName;
    private double pizzaCost;

    public double getPizzaCost() {
        return pizzaCost;
    }
    public void setPizzaCost(double newCost) {
        if(pizzaCost < 0){
        System.out.println("Pizza Cost cannot be negative");
    }
		else {
            pizzaCost = newCost;
        }
    }
}
```

The modified Pizza class is the best way of writing programs in Java.

---

[Previous: Object Oriented Programming](06-object-oriented-programming.md) | [All lessons](../README.md) | [Next: Programming Paradigms](08-programming-paradigms.md)
