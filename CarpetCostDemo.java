import java.util.Scanner;

/**
 * Name: Alessandro Greco
 * Course: CISC 190
 * Lab: 8 - Empire Today
 * Professor: Rico Cassoni
 *
 * Demo application for the RoomSize and CarpetCost classes.
 * Asks the user for information about two rooms and displays
 * the calculated carpet cost for each room.
 *
 * Use Cases:
 * 1) Master Room: 8.3 x 10.5, cost 6.97
 * 2) Living Room: 12.4 x 15.6, cost 9.76
 *
 * The console output should match the lab specification.
 * 
 * author Alessandro Greco
 * @version 11/16/2025
 */
public class CarpetCostDemo {

    /**
     * Program entry point. Prompts the user for room data and displays
     * the carpet cost for each of the two rooms.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        // ---------- Primo caso: Master Room ----------
        System.out.print("Enter Room Name: ");
        String roomName = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost = keyboard.nextDouble();

        // Crea RoomSize temp e poi CarpetCost masterRoom
        RoomSize temp = new RoomSize(roomName, length, width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);

        System.out.println();
        System.out.println(masterRoom);

        // ---------- Pulisce il buffer dopo nextDouble() ----------
        // String var assegnata a keyboard.nextLine() come richiesto dal prof
        String clearLine = keyboard.nextLine();

        // ---------- Secondo caso: Living Room ----------
        System.out.print("Enter Room Name: ");
        roomName = keyboard.nextLine();

        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        // Crea direttamente il RoomSize dentro il costruttore di CarpetCost
        CarpetCost livingRoom =
            new CarpetCost(new RoomSize(roomName, length, width), cost);

        System.out.println();
        System.out.println(livingRoom);

        keyboard.close();
    }
}
