// Lesson 13: add milk and sugar without a new class for every combination.
class Decorator {
    public static void main(String[] args) {

        Coffee espresso = new Espresso(); 
        printCoffee(espresso); 
        // we should see 1.99, and it should be espresso

        espresso = new WithMilk(espresso);
        printCoffee(espresso);
        // let's take that espresso object, and add some milk 

        espresso = new WithSugar(espresso);
        printCoffee(espresso);

    }

    private static void printCoffee(Coffee c) {
        System.out.println("Cost: " + c.cost() + ", Description: " + c.getDescription());
    }
}

abstract class Coffee {

    String description = "Unknown Coffee";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}

class Espresso extends Coffee {

    public Espresso() {
        description = "Espresso";
    }

    @Override
    public double cost() {
        return 1.99;
    }

}

abstract class CoffeeDecorator extends Coffee {
    public abstract String getDescription();
}

class WithMilk extends CoffeeDecorator {

    Coffee coffee;

    public WithMilk(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }

    @Override
    public double cost() {
        return coffee.cost() + .50;
    }
}

class WithSugar extends CoffeeDecorator {

    Coffee coffee;

    public WithSugar(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }

    @Override
    public double cost() {
        return coffee.cost() + .25;
    }
}
