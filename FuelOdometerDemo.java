/**
 * Extra Credit Demo - FuelGauge & Odometer
 * Author: Alessandro Greco
 */
public class FuelOdometerDemo {

    public static void main(String[] args) {

        // ----- CASE 1 -----
        FuelGauge fg1 = new FuelGauge(6);
        Odometer od1 = new Odometer(1000, fg1);

        System.out.println("Starting first case:");
        System.out.println("Fuel Level: " + od1.getFuelLevel());
        System.out.println("Mileage: " + od1.getMileage());

        System.out.println("\nAdding fuel to full tank...");

        while(fg1.getFuelLevel() < 15) {
            fg1.addFuel();
            System.out.println("Fuel Level: " + fg1.getFuelLevel());
        }

        System.out.println("\nDriving until out of fuel...");

        while(od1.getFuelLevel() > 0) {
            od1.incrementMileage();
            System.out.println("Mileage: " + od1.getMileage() +
                               " Fuel Level: " + od1.getFuelLevel());
        }

        System.out.println("Out of fuel!");

        // ----- CASE 2 -----
        FuelGauge fg2 = new FuelGauge(8);
        Odometer od2 = new Odometer(999850, fg2);

        System.out.println("\nStarting second case:");
        System.out.println("Fuel Level: " + od2.getFuelLevel());
        System.out.println("Mileage: " + od2.getMileage());

        System.out.println("\nAdding fuel to full tank...");

        while(fg2.getFuelLevel() < 15) {
            fg2.addFuel();
            System.out.println("Fuel Level: " + fg2.getFuelLevel());
        }

        System.out.println("\nDriving until out of fuel...");

        while(od2.getFuelLevel() > 0) {
            od2.incrementMileage();
            System.out.println("Mileage: " + od2.getMileage() +
                               " Fuel Level: " + od2.getFuelLevel());
        }

        System.out.println("Out of fuel!");
    }
}
