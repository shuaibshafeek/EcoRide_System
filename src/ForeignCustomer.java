
public class ForeignCustomer extends Customer {
	private String passportNo;
	
	public ForeignCustomer (String name, String contactNumber, String email, String passportNo){
		super(name,contactNumber,email);
		
		this.passportNo = passportNo;
	}
	@Override
	public String getCustomerID() {
		return this.passportNo;
	}

}
