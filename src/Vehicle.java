
public abstract class Vehicle {
	
	private String carID;
	private String model;
	private AvailabilityStatus status;
	
	
	public Vehicle(String carID, String model) {
		this.carID = carID;
		this.model = model;
		
		this.status = AvailabilityStatus.AVAILABLE;
	}
//Abstract method to get the category of the vehicle.
public abstract String getCategory();

//Abstract method to get the daily cost for the vehicle type.
public abstract double getDailyRentalFee();

//Abstract method to get the free kilometers per day.
public abstract int getFreeKmPerDay();

//Abstract method to get the extra kilometer charge.
public abstract double getExtraKmCharge();

//Abstract method to get the tax rate.
public abstract double getTaxRate();

public String getCarID() {
	return carID;
}

public String getModel() {
	return model;
}
public AvailabilityStatus getStatus() {
	return status;
}

public void setStatus(AvailabilityStatus status) {
    this.status = status;
}

public void displayDetails() {
	System.out.println("Car ID: " + carID);
	System.out.println("Model: " + model);
	System.out.println("Category: " + getCategory());
	System.out.println("Status: " + status);
	System.out.println("Daily Rate: " + getDailyRentalFee());
}

public void setModel(String model) {
    this.model = model;
	}
}
