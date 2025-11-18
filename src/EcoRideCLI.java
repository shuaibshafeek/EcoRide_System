import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The main entry point for the EcoRide Command Line Interface (CLI) application.
 *
 * This class is responsible for:
 * 1. Running the `main` method to start the program.
 * 2. Displaying the main menu to the user in a loop.
 * 3. Getting the user's choice and calling the correct method in EcoRideSystem.
 
 
  // Creating a main menu that consists of two sub-menus:
 * - runCustomerMenu()
 * - runAdminMenu()
 */

public class EcoRideCLI {
    public static void main(String[] args) {

        // Create a single Scanner for the whole application.
        Scanner scanner = new Scanner(System.in);

        EcoRideSystem system = new EcoRideSystem(scanner);

        // Using a while loop to show the menu continuously until the user decides to exit.
        boolean running = true;
        while (running) {
            
            // Displaying the main menu
            System.out.println("======================================");
            System.out.println("   Welcome to EcoRide Rental System   ");
            System.out.println("======================================");
            System.out.println("--- Main Menu ---");
            System.out.println("1. Customer Portal");
            System.out.println("2. System Admin Portal");
            System.out.println("0. Exit System");
            System.out.println("======================================");
            System.out.print("Enter your choice: ");

            try {
                // Getting the user's menu choice
                int choice = scanner.nextInt();
                scanner.nextLine();

                // Using a 'switch' statement to decide what to do based on the user's choice.
                switch (choice) {
                    case 1:
                        // Call the Customer sub-menu
                        runCustomerMenu(system, scanner);
                        break;
                    case 2:
                        // Call the Admin sub-menu
                        runAdminMenu(system, scanner);
                        break;
                    case 0:
                        // If choice is 0, set 'running' to false to exit the loop.
                        running = false;
                        System.out.println("Thank you for using EcoRide System! ");
                        break;
                    default:
                        // This handles any number that isn't a valid option.
                        System.out.println("Invalid choice. Please enter 0, 1, or 2.");
                        break;
                }
            } catch (InputMismatchException e) {
                // This 'catch' block handles cases where the user types a letter (like'a') instead of a number.
                System.out.println("Invalid input. Please enter a number only.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    
     // Displays the menu for customer-facing actions.
    
    private static void runCustomerMenu(EcoRideSystem system, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Customer Portal ---");
            System.out.println("1. Register as a New Customer");
            System.out.println("2. Browse All Vehicles");
            System.out.println("3. Reserve Your Ride");
            System.out.println("4. Update My Reservation");
            System.out.println("5. Cancel My Reservation"); 
            System.out.println("6. Search Bookings by My Name");
            System.out.println("7. Search Booking by Booking ID");
            System.out.println("8. View Bookings by Date");
            System.out.println("9. Get My Invoice");
          
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        system.registerCustomer();
                        pauseForUser(scanner); 
                        break;
                    case 2:
                        system.listAllVehicles();
                        pauseForUser(scanner); 
                        break;
                    case 3:
                        system.createBooking();
                        pauseForUser(scanner); 
                        break;
                    case 4:
                        // --- ADDED ---
                        system.updateReservation();
                        pauseForUser(scanner);
                        break;
                    case 5:
                        // --- ADDED ---
                        system.cancelReservation();
                        pauseForUser(scanner);
                        break;
                    case 6:
                        system.findReservationsByCustomerName();
                        pauseForUser(scanner);
                        break;
                    case 7:
                        system.findReservationByBookingId();
                        pauseForUser(scanner); 
                        break;
                    case 8:
                        system.viewBookingsByDate();
                        pauseForUser(scanner); 
                        break;
                    case 9:
                        system.generateInvoice();
                        pauseForUser(scanner); 
                        break;
                    case 0:
                        running = false; // Exits this loop to go back to the main()
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 0 and 7.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number only.");
                scanner.nextLine();
            }
        }
    }
    
    
      //Displays the menu for admin actions.

    private static void runAdminMenu(EcoRideSystem system, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- System Admin Portal ---");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. Update Vehicle Record");
            System.out.println("3. Remove an existing Vehicle");
            System.out.println("4. Manage Vehicle Availability");
            System.out.println("5. List All Vehicles");
            System.out.println("6. List All Registered Customers");
            System.out.println("7. Generate Invoice for a Booking");

            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        system.addVehicle();
                        pauseForUser(scanner); 
                        break;
                    case 2:
                        system.updateVehicleRecord();
                        pauseForUser(scanner);
                        break;
                    case 3:
                    	system.removeVehicle();
                    	pauseForUser(scanner);
                    	break;
                    case 4:
                        system.updateVehicleStatus();
                        pauseForUser(scanner); 
                        break;
                    case 5:
                        system.listAllVehicles();
                        pauseForUser(scanner); 
                        break;
                    case 6:
                        system.listAllCustomers();
                        pauseForUser(scanner); 
                        break;
                    case 7:
                        system.generateInvoice();
                        pauseForUser(scanner);
                        break;
                    
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 0 and 6.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number only.");
                scanner.nextLine();
            }
        }
    }

   // Pause feature for easy navigation
    private static void pauseForUser(Scanner scanner) {
        System.out.println("\n--------------------------------------");
        System.out.print("Press Enter to return to the menu...");
        scanner.nextLine();
    }
}