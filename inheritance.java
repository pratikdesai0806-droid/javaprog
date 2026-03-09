import java.util.*;

class Vehicle {
    String colour;
    int numberOfWheels;

    Vehicle(String colour, int numberOfWheels) {
        this.colour = colour;
        this.numberOfWheels = numberOfWheels;
    }

    void displayInfo() {
        System.out.println("Colour: " + colour);
        System.out.println("Number of Wheels: " + numberOfWheels);
    }
}

class Bike extends Vehicle {
    String bikeType;

    Bike(String colour, String bikeType) {
        super(colour, 2);
        this.bikeType = bikeType;
    }

    void displayInfo() {
        System.out.println("\n--- Bike ---");
        super.displayInfo();
        System.out.println("Bike Type: " + bikeType);
    }
}

class Car extends Vehicle {
    String brand;

    Car(String colour, String brand) {
        super(colour, 4);
        this.brand = brand;
    }

    void displayInfo() {
        System.out.println("\n--- Car ---");
        super.displayInfo();
        System.out.println("Brand: " + brand);
    }
}

class Truck extends Vehicle {
    double loadCapacity;

    Truck(String colour, double loadCapacity) {
        super(colour, 18);
        this.loadCapacity = loadCapacity;
    }

    void displayInfo() {
        System.out.println("\n--- Truck ---");
        super.displayInfo();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

public class Main {
    public static void main(String[] args) {
        Bike bike = new Bike("Red", "Sports");
        Car car = new Car("Blue", "Toyota");
        Truck truck = new Truck("White", 10.5);

        bike.displayInfo();
        car.displayInfo();
        truck.displayInfo();
    }
}


