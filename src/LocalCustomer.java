
public class LocalCustomer extends Customer {
	private String nic;
	
	public LocalCustomer(String name, String contactNumber, String email, String nic) {
		super(name, contactNumber, email);
		this.nic = nic;
	}
	
	@Override
	public String getCustomerID() {

		return this.nic;
	}

}
