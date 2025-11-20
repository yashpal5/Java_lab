/* Question: A software company is developing a vehicle management system. As part of this  system, they have created a class named Car to represent basic car information. The design of the class uses constructor overloading.
    The class includes:
        • A no-argument constructor,
        • A one-argument constructor (brand),
        • A three-argument constructor (brand, model, year).
        • A method displayInfo() to print the car's details.
The constructors are designed to call each other using the this() keyword. */

public class Car {
    private String brand;
    private String model;
    private int year;

    // No-argument constructor
    public Car() { 
        this("Unknown Brand"); // call the one-argument constructor
    }

    // One-argument constructor    
    public Car(String brand) {
        this(brand, "Unknown Model", 0); // call the three-argument constructor
    }

    // Three-argument constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("-------------------------");
        System.out.println("Car Information:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        System.out.println("Creating car object using the no-argument constructor:");
        Car car1 = new Car();
        car1.displayInfo();

        System.out.println("Creating car object using the one-argument constructor:");
        Car car2 = new Car("Ford");
        car2.displayInfo();

        System.out.println("Creating car object using the three-argument constructor:");
        Car car3 = new Car("Toyota", "Camry", 2024);
        car3.displayInfo();
    }
}