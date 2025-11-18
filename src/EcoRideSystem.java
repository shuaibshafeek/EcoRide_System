import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class EcoRideSystem{
	
	private List<Vehicle> vehicles;
	private List<Customer>customers;
	private List<Reservation>reservations;
	
	   private Scanner scanner;

	    // --- Constructor ---
	    public EcoRideSystem(Scanner scanner) {
	    	
	        // Initialising our data structures.   	
	        this.vehicles = new ArrayList<>();
	        this.customers = new ArrayList<>();
	        this.reservations = new ArrayList<>();

	        // Storing the scanner for all methods to use.
	        this.scanner = scanner;
	    }
	    
	    /**
	     * Prompts the admin to enter details for a new vehicle.
	     * Creates the specific subclass object (e.g., HybridCar) based on user selection
	     * and adds it to the system's vehicle inventory.
	     */
	    public void addVehicle() {
	        System.out.println("\n --- Add New Vehicle ---");
	        System.out.println("Select Vehicle Category:");
	        System.out.println("1. Compact Petrol");
	        System.out.println("2. Hybrid Car");
	        System.out.println("3. Electric Car");
	        System.out.println("4. Luxury SUV");
	        System.out.print("Enter choice: ");
	        int choice = scanner.nextInt();
	        scanner.nextLine();
	        
	        System.out.print("Enter Car ID (e.g., V001): ");
	        String carID = scanner.nextLine();
	        System.out.print("Enter Model (e.g., Toyota Aqua): ");
	        String model = scanner.nextLine();

	        // Checks if a vehicle with this ID already exist
	        if (findVehicleById(carID) != null) {
	            System.out.println("Error: Vehicle with ID " + carID + " already exists.");
	            return;
	        }

	        Vehicle newVehicle;
	        switch (choice) {
	            case 1:
	                newVehicle = new CompactPetrolCar(carID, model);
	                break;
	            case 2:
	                newVehicle = new HybridCar(carID, model);
	                break;
	            case 3:
	                newVehicle = new ElectricCar(carID, model);
	                break;
	            case 4:
	                newVehicle = new LuxurySUV(carID, model);
	                break;
	            default:
	                System.out.println("Invalid choice. Vehicle is not added.");
	                return;
	        }

	        this.vehicles.add(newVehicle);
	        System.out.println(newVehicle.getCategory() + " added successfully!");
	    }

	    
	       //Lists all vehicles currently in the system.
	     
	    public void listAllVehicles() {
	        System.out.println("\n--- All EcoRide Vehicles ---");
	        if (vehicles.isEmpty()) {
	            System.out.println("No vehicles in the system.");
	            return;
	        }

	        for (Vehicle v : vehicles) {
	            v.displayDetails();
	            System.out.println("--------------------");
	        }
	    }
	    public Vehicle findVehicleById(String carID) {
	        for (Vehicle v : vehicles) {
	            if (v.getCarID().equalsIgnoreCase(carID)) {
	                return v;
	            }
	        }
	        return null; // Not found
	    }

	    
	       //Managing availability status of vehicles.
	    public void updateVehicleStatus() {
	        System.out.println("\n --- Update Vehicle Status ---");
	        System.out.print("Enter Car ID to update: ");
	        String carID = scanner.nextLine();

	        Vehicle vehicle = findVehicleById(carID);
	        if (vehicle == null) {
	            System.out.println("Error: Vehicle not found.");
	            return;
	        }

	        System.out.println("Current Status: " + vehicle.getStatus());
	        System.out.println("Set new status:");
	        System.out.println("1. AVAILABLE");
	        System.out.println("2. RESERVED");
	        System.out.println("3. UNDER_MAINTENANCE");
	        System.out.print("Enter choice: ");
	        int choice = scanner.nextInt();
	        scanner.nextLine();

	        AvailabilityStatus newStatus;
	        switch (choice) {
	            case 1:
	                newStatus = AvailabilityStatus.AVAILABLE;
	                break;
	            case 2:
	                newStatus = AvailabilityStatus.RESERVED;
	                break;
	            case 3:
	                newStatus = AvailabilityStatus.UNDER_MAINTENANCE;
	                break;
	            default:
	                System.out.println("Invalid choice. Status is not updated.");
	                return;
	        }

	        vehicle.setStatus(newStatus);
	        System.out.println("Status for " + vehicle.getCarID() + " updated to " + newStatus);
	    }
	    	// Removes vehicle that already exist
	    public void removeVehicle() {
	        System.out.println("\n --- Remove Vehicle ---");
	        System.out.print("Enter Car ID to remove: ");
	        String carID = scanner.nextLine();
	        
	        Vehicle vehicle = findVehicleById(carID);
	        if (vehicle == null) {
	            System.out.println("Error: Vehicle not found.");
	            return;
	        }
	        
	        // Already reserved vehicles won't be removed
	        if (vehicle.getStatus() == AvailabilityStatus.RESERVED) {
	            System.out.println("Error: Cannot remove vehicle. It is currently reserved.");
	            return;
	        }
	        
	        // Displays vehicle details before removal for confirmation
	        System.out.println("\nVehicle to be removed:");
	        vehicle.displayDetails();
	        
	        System.out.print("Are you sure you want to remove this vehicle? (yes/no): ");
	        String confirmation = scanner.nextLine();
	        
	        if (confirmation.equalsIgnoreCase("yes")) {
	            vehicles.remove(vehicle);
	            System.out.println("Vehicle " + carID + " removed successfully!");
	        } else {
	            System.out.println("Vehicle removal cancelled.");
	        }
	    }
	    
	      // Updates a vehicle's record (e.g., the model name).
	
	     
	    public void updateVehicleRecord() {
	        System.out.println("\n--- Update Vehicle Record ---");
	        System.out.print("Enter Car ID to update: ");
	        String carID = scanner.nextLine();

	        Vehicle vehicle = findVehicleById(carID);
	        if (vehicle == null) {
	            System.out.println("Error: Vehicle not found.");
	            return;
	        }

	        // Show current model and ask for the new one
	        System.out.println("Current Model: " + vehicle.getModel());
	        System.out.print("Enter new Model name: ");
	        String newModel = scanner.nextLine();

	        if (newModel.isEmpty()) {
	            System.out.println("Error: Model name cannot be empty. Update cancelled.");
	            return;
	        }

	        // Use the new "setter" method
	        vehicle.setModel(newModel);

	        System.out.println("Vehicle " + carID +"'s" +  " model has been updated successfully.");
	        
	    }

	    // ---Customer Management Methods---
	    
	    // Registers a new customer in the system.

	    public void registerCustomer() {
	        System.out.println("\n--- Register New Customer ---");
	        System.out.println("Select Customer Type:");
	        System.out.println("1. Local Customer (with NIC)");
	        System.out.println("2. Foreign Customer (with Passport)");
	        System.out.print("Enter choice: ");
	        int choice = scanner.nextInt();
	        scanner.nextLine();

	        System.out.print("Enter Name: ");
	        String name = scanner.nextLine();
	        System.out.print("Enter Contact Number: ");
	        String contact = scanner.nextLine();
	        System.out.print("Enter Email: ");
	        String email = scanner.nextLine();

	        Customer newCustomer;
	        if (choice == 1) {
	            System.out.print("Enter NIC: ");
	            String nic = scanner.nextLine();
	            if (findCustomerById(nic) != null) {
	                System.out.println("Error: Customer with this NIC already exists.");
	                return;
	            }
	            newCustomer = new LocalCustomer(name, contact, email, nic);
	        } else if (choice == 2) {
	            System.out.print("Enter Passport Number: ");
	            String passport = scanner.nextLine();
	            if (findCustomerById(passport) != null) {
	                System.out.println("Error: Customer with this Passport already exists.");
	                return;
	            }
	            newCustomer = new ForeignCustomer(name, contact, email, passport);
	        } else {
	            System.out.println("Invalid choice. Customer not registered.");
	            return;
	        }

	        this.customers.add(newCustomer);
	        System.out.println("Customer " + newCustomer.getName() + " registered successfully!");
	    }
	    
	    
	    // Lists all the registered customers
	    public void listAllCustomers() {
	    	System.out.println("--- All EcoRide Customers ---");
	    	if (customers.isEmpty()) {
	            System.out.println("No customers registered.");
	            return;
	        }

	        for (Customer c : customers) {
	            c.displayDetails();
	            System.out.println("--------------------");
	        }
	    }
	    
	    // Customer can be found with customer ID (NIC/ Passport)
	    public Customer findCustomerById(String customerID) {
	    	for (Customer c: customers) {
	    		if (c.getCustomerID().equalsIgnoreCase(customerID)) {
	    			return c;
	    		}
	    	}
	    	return null;
	    }
	    
	    
	    // Creating a reservation
	    /**
	     * Handles the reservation process for a customer.
	     * Validates that:
	     * - The vehicle exists and is currently 'AVAILABLE'.
	     * - The rental duration meets the minimum requirement.
	     * Updates the vehicle status to 'RESERVED' upon success.
	     */
	    public void createBooking() {
	    	System.out.println("\n --- Create Reservation ---");
	    	
	    	System.out.print("Enter Customer ID (NIC/Passport): ");
	    	String customerID = scanner.nextLine();
	    	Customer customer = findCustomerById(customerID);
	    	if (customer == null) {
	    		System.out.println("Error: Customer not found. Please register first.");
	    		return;
	    	}
	    	
	    	// Display vehicle category
	    	System.out.println("Select Vehicle Category:");
	    	System.out.println("1. Compact Petrol");
	    	System.out.println("2. Hybrid Car");
	    	System.out.println("3. Electric Car");
	    	System.out.println("4. Luxury SUV");
	    	System.out.print("Enter choice: ");
	    	int categoryChoice = scanner.nextInt();
	    	scanner.nextLine(); // Consume newline

	    	// Convert choice to category name
	    	String selectedCategory = "";
	    	if (categoryChoice == 1) {
	    	    selectedCategory = "Compact Petrol Car";
	    	} else if (categoryChoice == 2) {
	    	    selectedCategory = "Hybrid Car";
	    	} else if (categoryChoice == 3) {
	    	    selectedCategory = "Electric Car";
	    	} else if (categoryChoice == 4) {
	    	    selectedCategory = "Luxury SUV";
	    	} else {
	    	    System.out.println("Invalid choice.");
	    	    return;
	    	}

	    	// Show AVAILABLE vehicles in that category
	    	System.out.println("--- Available Vehicles in " + selectedCategory + " ---");
	    	boolean foundAvailable = false;

	    	for (int i = 0; i < vehicles.size(); i++) {
	    	    Vehicle v = vehicles.get(i);
	    	    
	    	    // Check if vehicle is available
	    	    if (v.getStatus() == AvailabilityStatus.AVAILABLE) {
	    	        // Check if category matches using getCategory() method
	    	        if (v.getCategory().equals(selectedCategory)) {
	    	            v.displayDetails();
	    	            foundAvailable = true;
	    	        }
	    	    }
	    	}

	    	if (!foundAvailable) {
	    	    System.out.println("Sorry, no vehicles are available in this category.");
	    	    return;
	    	}

	    	System.out.print("\nEnter Car ID to book (from list above): ");
	    	String carID = scanner.nextLine();

	    	Vehicle vehicle = findVehicleById(carID);

	    	if (vehicle == null) {
	    	    System.out.println("Error: Vehicle not found.");
	    	    return;
	    	}


	    	if (vehicle.getStatus() != AvailabilityStatus.AVAILABLE) {
	    	    System.out.println("Error: Vehicle is not available.");
	    	    return;
	    	}


	    	if (!vehicle.getCategory().equals(selectedCategory)) {
	    	    System.out.println("Error: This vehicle is not in the selected category.");
	    	    return;

	    	}
	    	
	    	LocalDate rentalDate;
	    	 try {
	    	     System.out.print("Enter Rental Date (YYYY-MM-DD): ");
	    	     String dateString = scanner.nextLine();
	    	     rentalDate = LocalDate.parse(dateString);
	    	 } catch (java.time.format.DateTimeParseException e) {
	    	     System.out.println("Error: Invalid date format. Please use YYYY-MM-DD.");
	    	     System.out.println("Booking cancelled.");
	    	     return;
	    	 }
	    	 
	    	 System.out.print("Enter number of days: ");
	    	 int numDays = scanner.nextInt();
	    	 scanner.nextLine();
	    	 
	    	 System.out.print("Enter Estimated Total Kilometers: ");
	         int totalKm = scanner.nextInt();
	         scanner.nextLine();
	    	 
	    	 LocalDate today = LocalDate.now();
	    	 long daysBetween = ChronoUnit.DAYS.between(today, rentalDate);
	    	 
	    	 if (daysBetween<3) {
	    		 System.out.println("Error: Reservation must be atleast 3 days in advance.");
	    		 return;
	    	 }
	    	 
	    	 String bookingID = "B" +(reservations.size() + 1);
	    	 
	    	 Reservation newReservation = new Reservation(
	    		 bookingID, customer, vehicle, rentalDate, numDays, totalKm);
	    	 
	    	 this.reservations.add(newReservation);
	    	 
	    	 vehicle.setStatus(AvailabilityStatus.RESERVED);
	    	 
	    	 System.out.println("Booking Successful. (ID: " + bookingID + ")");
	    	 System.out.println("A refundable deposit of LKR " + Reservation.refundableDeposit + " is charged.");
	    	 }
	    
	    /**
	     * Helper method to search the reservation list.
	     * @param id The unique Booking ID to search for.
	     * @return The Reservation object if found, otherwise null.
	     */
	    public Reservation findReservationById(String bookingID) {
	    	for (Reservation r: reservations) {
	    		if (r.getBookingID().equalsIgnoreCase(bookingID)) {
	    			return r;
	    		}
	    	}
	    	return null;
	    }
	    
	    
	    
	    	// Reservation can be found by the particular customer's name
	    public void findReservationsByCustomerName() {
	        System.out.println("\n--- Find Reservations by Customer Name ---");
	        System.out.print("Enter Customer Name: ");
	        String name = scanner.nextLine();
	        boolean found = false;

	        for (Reservation r : reservations) {
	            if (r.getCustomer().getName().toLowerCase().contains(name.toLowerCase())) {
	                r.displayDetails();
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No reservations found for a customer with that name.");
	        }
	    }
	    
	    
	    // Reservation can be found by Booking ID
	    public void findReservationByBookingId() {
	        System.out.println("\n--- Find Reservation by Booking ID ---");
	        System.out.print("Enter Booking ID: ");
	        String bookingID = scanner.nextLine();

	        Reservation r = findReservationById(bookingID);
	        if (r != null) {
	            r.displayDetails();
	        } else {
	            System.out.println("No reservation found with that ID.");
	        }
	    }
	    
	    
	    // View Booking by Date
	    public void viewBookingsByDate() {
	        System.out.println("\n--- View Bookings by Date ---");
	        LocalDate date;
	        try {
	            System.out.print("Enter Rental Date (YYYY-MM-DD): ");
	            String dateString = scanner.nextLine();
	            date = LocalDate.parse(dateString);
	        } catch (java.time.format.DateTimeParseException e) {
	            System.out.println("Error: Invalid date format. Please use YYYY-MM-DD.");
	            return;
	        }
	       
	        boolean found = false;
	        
	        for (Reservation r : reservations) {
	            if (r.getRentalDate().isEqual(date)) {
	                r.displayDetails();
	                found = true;
	            }
	        }
	        
	        if (!found) {
	            System.out.println("No reservations found for that date.");
	        }
	    }
	    
	    
	    // This generates the invoice for a booking 
	    public void generateInvoice() {
	    	System.out.println("--- Generate Invoice ---");
	    	System.out.print("Enter Booking ID to generate invoice: ");
	        String bookingID = scanner.nextLine();
	        
	        Reservation r = findReservationById(bookingID);
	        if (r == null) {
	            System.out.println("Error: Reservation not found.");
	            return;
	        }

	        
	        // Creating a new Invoice object from the reservation.
	        Invoice invoice = new Invoice(r);
	        
	        // Telling the invoice to display itself.
	        invoice.display();
	    }
	    
	    // Cancelling reservation
	    public void cancelReservation() {
	        System.out.println("\n--- Cancel Reservation ---");
	        System.out.print("Enter Booking ID to cancel: ");
	        String bookingID = scanner.nextLine();
	        
	        Reservation reservation = findReservationById(bookingID);
	        if (reservation == null) {
	            System.out.println("Error: Reservation not found.");
	            return;
	        }

	        // Reservation cannot be cancelled after 2 days
	        LocalDate today = LocalDate.now();
	        LocalDate creationDate = reservation.getBookingCreationDate();
	        long daysSinceBooking = ChronoUnit.DAYS.between(creationDate, today);

	        if (daysSinceBooking > 2) {
	            System.out.println("Error: Cannot cancel reservation.");
	            System.out.println("Bookings can only be cancelled within 2 days of creation.");
	            return;
	        }

	        // Processing the cancellation
	        // 1. Setting vehicle back to AVAILABLE
	        reservation.getVehicle().setStatus(AvailabilityStatus.AVAILABLE);
	        
	        // 2. Remove reservation from the list
	        this.reservations.remove(reservation);

	        System.out.println("Booking " + bookingID + " has been successfully cancelled.");
	        System.out.println("Your deposit of LKR " + Reservation.refundableDeposit + " will be refunded.");
	    }


	     // Updates the estimated kilometers for a reservation, if it's within the 2-day window.

	    public void updateReservation() {
	        System.out.println("\n--- Update Reservation ---");
	        System.out.print("Enter Booking ID to update: ");
	        String bookingID = scanner.nextLine();
	        
	        Reservation reservation = findReservationById(bookingID);
	        if (reservation == null) {
	            System.out.println("Error: Reservation not found.");
	            return;
	        }

	        // Update cannot be done after 2 days
	        LocalDate today = LocalDate.now();
	        LocalDate creationDate = reservation.getBookingCreationDate();
	        long daysSinceBooking = ChronoUnit.DAYS.between(creationDate, today);

	        if (daysSinceBooking > 2) {
	            System.out.println("Error: Cannot update reservation.");
	            System.out.println("Bookings can only be updated within 2 days of creation.");
	            return;
	        }

	        // Processing the update
	        System.out.println("Current Estimated KMs: " + reservation.getTotalKilometers());
	        System.out.print("Enter new Estimated KMs: ");
	        int newKm = scanner.nextInt();
	        scanner.nextLine();
	        
	        if (newKm <= 0) {
	            System.out.println("Error: Kilometers must be a positive number.");
	            return;
	        }
	        
	        reservation.setTotalKilometers(newKm);
	        System.out.println("Reservation " + bookingID + " has been successfully updated.");
	        System.out.println("New Estimated KMs: " + newKm);
	    }
	 
}