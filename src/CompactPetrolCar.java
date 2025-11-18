
public class CompactPetrolCar extends Vehicle {
	
	public CompactPetrolCar(String carID, String model) {
		super(carID, model);
		
	}
	
	@Override
	public String getCategory() {
		return "Compact Petrol Car";
	}

	@Override
	public double getDailyRentalFee() {
		return 5000.0;
	}

	@Override
	public int getFreeKmPerDay() {
		return 100;
	}

	@Override
	public double getExtraKmCharge() {
		return 50.0;
	}

	@Override
	public double getTaxRate() {
		return 0.10;
	}

}
