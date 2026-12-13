package QUE6;

public class Car extends Vehicle {

    @Override
    void start() {
        super.start();
        System.out.println("Car is starting");
    }
}