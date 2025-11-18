
public class HybridCar extends Vehicle {
	
	public HybridCar(String carID, String model) {
		super(carID, model);
	}
	
	@Override
	public String getCategory() {

		return "Hybrid Car";
	}

	@Override
	public double getDailyRentalFee() {

		return 7500.0;
	}

	@Override
	public int getFreeKmPerDay() {

		return 150;
	}

	@Override
	public double getExtraKmCharge() {

		return 60.0;
	}

	@Override
	public double getTaxRate() {

		return 0.12;
	}

}
