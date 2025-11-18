
import java.time.LocalDate;

public class Reservation {
	private LocalDate bookingCreationDate;
	private String bookingID;
	private Customer customer;
	private Vehicle vehicle;
	private LocalDate rentalDate;
	private int numberOfDays;
	private int totalKilometers;
	
	public static final double refundableDeposit = 5000.0;
	
	/**
	 * Constructs a new Reservation.
	 * Automatically sets the booking creation date to the current system date.
	 */
	public Reservation(String bookingID, Customer customer, Vehicle vehicle, LocalDate rentalDate, int numberOfDays, int totalKilometers) {
		this.bookingID = bookingID;
		this.customer = customer;
		this.vehicle = vehicle;
		this.rentalDate = rentalDate;
		this.numberOfDays = numberOfDays;
		this.totalKilometers = totalKilometers;
		this.bookingCreationDate = LocalDate.now();
	}
	
	public String getBookingID() {
		return bookingID;
	}
	public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public int getTotalKilometers() {
        return totalKilometers;
    }
    
    public LocalDate getBookingCreationDate() {
        return bookingCreationDate;
    }
    
    // We need this for the "Update" feature
    public void setTotalKilometers(int totalKilometers) {
        this.totalKilometers = totalKilometers;
    }
    
    public void displayDetails() {
    	System.out.println(" RESERVATION DETAILS (ID: " + bookingID + ")");
    	System.out.println("======================================");
    	
    	System.out.println("\n--- Customer Details ---");
    	customer.displayDetails();
    	
    	System.out.println("\n--- Vehicle Details ---");
    	vehicle.displayDetails();
    	
    	System.out.println("\n--- Booking Details ---");
    	System.out.println("Rental Date: " + rentalDate);
    	System.out.println("Duration: " + numberOfDays + "days");
    	System.out.println("Estimated Kilometers: " + totalKilometers + "km");
    	System.out.println("Deposit Paid: "+ "Rs." + refundableDeposit);
    	
    	System.out.println("======================================"); 
    }
	
}
