public class Invoice {

    // The invoice holds all the calculated values.
    private Reservation reservation;
    private Vehicle vehicle;

    private double basePrice;
    private double extraKmCharge;
    private double discount;
    private double subTotal;
    private double tax;
    private double totalPayable;
    private double finalAmountDue;
    private int extraKm; // How many extra k meters were driven

    // --- Constructor ---
    
    public Invoice(Reservation reservation) {
        this.reservation = reservation;
        this.vehicle = reservation.getVehicle();

        // Calling the private calculation method
        calculateFinalFee();
    }

    /**
     * Calculates the detailed breakdown of the final fee.
     * Logic includes:
     * 1. Base rental cost (Daily Rate * Days)
     * 2. Extra kilometer charges if limit is exceeded.
     * 3. Discount application (10% for rentals of 7+ days).
     * 4. Calculate sub total
     * 5. Add tax.
     * 6. Calculate total
     * 7. Deduction of the refundable deposit.
     */
    
    private void calculateFinalFee() {
        int days = reservation.getNumberOfDays();
        int totalKm = reservation.getTotalKilometers();

        // 1. Calculating the Base Price
        // (Daily Rental Fee * Number of Days)
        this.basePrice = vehicle.getDailyRentalFee() * days;

        // 2. Calculate Extra Km Charges
        int freeKmTotal = vehicle.getFreeKmPerDay() * days;
        this.extraKm = 0; // Setting default value to 0
        
 
        if (totalKm > freeKmTotal) {
            // ...calculate the difference.
            this.extraKm = totalKm - freeKmTotal;
        }
        // The charge is only for the extra kilometers.
        this.extraKmCharge = this.extraKm * vehicle.getExtraKmCharge();

        
        // 3. Calculating 10% discount on BASE price if 7 or more days
        this.discount = 0.0;
        if (days >= 7) {
            this.discount = this.basePrice * 0.10;
        }

        // 4. Calculating Subtotal (before tax)
        this.subTotal = this.basePrice + this.extraKmCharge - this.discount;

        // 5. Adding Tax
        this.tax = this.subTotal * vehicle.getTaxRate();

        // 6. Calculating Total
        this.totalPayable = this.subTotal + this.tax;

        // 7. Deducting refundable deposit
        this.finalAmountDue = this.totalPayable - Reservation.refundableDeposit;
    }


    // --- Public Display Method ---
    
    public void display() {
        System.out.println("\n======================================");
        System.out.println("           INVOICE (Booking ID: " + reservation.getBookingID() + ")");
        System.out.println("======================================");

        // Customer Details
        System.out.println("\n--- Customer ---");
        System.out.println(" Name: " + reservation.getCustomer().getName());
        System.out.println(" ID: " + reservation.getCustomer().getCustomerID());

        // Vehicle Details
        System.out.println("\n--- Vehicle ---");
        System.out.println(" Car ID: " + vehicle.getCarID());
        System.out.println(" Model: " + vehicle.getModel());
        System.out.println(" Category: " + vehicle.getCategory());
        System.out.println(" Daily Rate: \t\tLKR " + String.format("%.2f", vehicle.getDailyRentalFee()));
        
        // Calculation Detail
        System.out.println("\n--- Calculation ---");
        System.out.println(" Rental Duration: \t" + reservation.getNumberOfDays() + " days");
        System.out.println(" Mileage Used: \t\t" + reservation.getTotalKilometers() + " km");
        System.out.println(" -------------------------------------");
        
        System.out.printf(" %-30s LKR %.2f%n", "Base Price " + reservation.getNumberOfDays() + " days", basePrice);
        System.out.printf(" %-30s LKR %.2f%n", "Extra Km Charge " + extraKm + " km", extraKmCharge);

        System.out.println(" Discount (7+ days): \t\tLKR " + String.format("%.2f", -discount));
        System.out.println(" -------------------------------------");
        System.out.println(" Subtotal: \t\t\tLKR " + String.format("%.2f", subTotal));
        System.out.println(" Tax (" + (vehicle.getTaxRate() * 100) + "%): \t\t\tLKR " + String.format("%.2f", tax));
        System.out.println(" -------------------------------------");
        System.out.println(" Total Payable: \t\tLKR " + String.format("%.2f", totalPayable));
        System.out.println(" Deposit Paid: \t\t\tLKR " + String.format("%.2f", -Reservation.refundableDeposit));
        System.out.println(" -------------------------------------");
        System.out.println(" FINAL AMOUNT DUE: \t\tLKR " + String.format("%.2f", finalAmountDue));
        System.out.println("======================================");
    }
}