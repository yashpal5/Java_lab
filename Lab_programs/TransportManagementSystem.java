import java.util.Scanner;

// ----------- Abstract Class -----------
abstract class Transport {
    abstract double calculateFare(double distance);
}

// ----------- Subclasses -----------

class Bus extends Transport {
    @Override
    double calculateFare(double distance) {
        return distance * 5;   // ₹5 per km
    }
}

class Train extends Transport {
    @Override
    double calculateFare(double distance) {
        return distance * 3;   // ₹3 per km
    }
}

class Flight extends Transport {
    @Override
    double calculateFare(double distance) {
        return distance * 10;  // ₹10 per km
    }
}

// ----------- Main Class -----------

public class TransportManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Transport Type:");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Flight");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter distance (in km): ");
        double distance = sc.nextDouble();

        Transport t;   // Parent class reference

        switch (choice) {
            case 1:
                t = new Bus();
                break;
            case 2:
                t = new Train();
                break;
            case 3:
                t = new Flight();
                break;
            default:
                System.out.println("Invalid choice! Defaulting to Bus.");
                t = new Bus();
        }

        double fare = t.calculateFare(distance);

        System.out.println("\n----- FARE DETAILS -----");
        System.out.println("Transport Type: " + t.getClass().getSimpleName());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Total Fare: " + fare);

        sc.close();
    }
}