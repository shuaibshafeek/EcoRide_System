
public class ElectricCar extends Vehicle {
	
	public ElectricCar(String carID, String model) {
		super(carID, model);
	}
	
	@Override
	public String getCategory() {
		return "Electric Car";
	}

	@Override
	public double getDailyRentalFee() {
		return 10000.0;
	}

	@Override
	public int getFreeKmPerDay() {
		return 200;
	}

	@Override
	public double getExtraKmCharge() {
		return 40.0;
	}

	@Override
	public double getTaxRate() {
		return 0.08;
	}

}
