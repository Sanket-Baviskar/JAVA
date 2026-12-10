import java.util.Scanner;
// Interface
interface Rentable {
    double calculateRent(int hours);
}
// Base Class
abstract class Vehicle implements Rentable {
    protected String model;
    protected double hourlyRate;

    public Vehicle(String model, double hourlyRate) {
        this.model = model;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double calculateRent(int hours) {
        return hours * hourlyRate;
    }
    public void displayDetails(int hours) {
        double totalRent = calculateRent(hours);
        System.out.println("....CUSTOMER INVOICE....");
        System.out.println("Vehicle Type   : " + getClass().getSimpleName());
        System.out.println("Model          : " + model);
        System.out.println("Rate per Hour  : ₹" + hourlyRate);
        System.out.println("Rental Duration: " + hours + " Hours");
        System.out.println("Total Rent Due : ₹" + totalRent);
    }
}
// Car Subclass
class Car extends Vehicle {
    public Car(String model) {
        super(model, 300.0); // ₹300 per hour
    }
}
// Bike Subclass
class Bike extends Vehicle {
    public Bike(String model) {
        super(model, 100.0); // ₹100 per hour
    }
}
// Truck Subclass
class Truck extends Vehicle {
    public Truck(String model) {
        super(model, 600.0); // ₹600 per hour
    }
}
public class ASS4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println(".... VEHICLE RENTAL SYSTEM ....");
            System.out.println("1. Rent a Car");
            System.out.println("2. Rent a Bike");
            System.out.println("3. Rent a Truck");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter Vehicle Model Name: ");
                String model = scanner.nextLine();
                System.out.print("Enter Rental Duration (in hours): ");
                int hours = scanner.nextInt();

                Vehicle v;
                if (choice == 1) {
                    v = new Car(model);
                } else if (choice == 2) {
                    v = new Bike(model);
                } else {
                    v = new Truck(model);
                }

                v.displayDetails(hours);
            } else if (choice == 4) {
                System.out.println("Exiting program. Thank you!");
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}