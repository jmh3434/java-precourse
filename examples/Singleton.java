// Lesson 11: both variables point to the same TeslaCar.
class Singleton {
    public static void main(String[] args){
        TeslaCar car1 = TeslaCar.getInstance();
        TeslaCar car2 = TeslaCar.getInstance();

        System.out.println(car1);
        System.out.println(car2);
    }
}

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
