public class Abstract {
    public static void main(String[] args) {

        Vehicle v = new Car(); // reference abstract class
        v.start();
        v.fuel();

    }
}

abstract class Vehicle {
    abstract void start(); // abstract method

    void fuel() { // concrete method
        System.out.println("Vehicle is fueled");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started");
    }
}
