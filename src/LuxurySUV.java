
public class LuxurySUV extends Vehicle {
	
	public LuxurySUV(String carID, String model) {
		super(carID, model);
	}
	
	@Override
	public String getCategory() {
		return "Luxury SUV";
	}

	@Override
	public double getDailyRentalFee() {
		return 15000.0;
	}

	@Override
	public int getFreeKmPerDay() {
		return 250;
	}

	@Override
	public double getExtraKmCharge() {
		return 75.0;
	}

	@Override
	public double getTaxRate() {
		return 0.15;
	}

}
