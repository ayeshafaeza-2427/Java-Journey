class Vehicle {
    protected String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println(brand + " vehicle is starting.");
    }
}

class Car extends Vehicle {
    private final int numberOfDoors;

    Car(String brand, int numberOfDoors) {
        super(brand);
        this.numberOfDoors = numberOfDoors;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Doors: " + numberOfDoors);
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 4);
        car.start();
        car.displayDetails();
    }
}