
public abstract class Customer {
	private String name;
	private String contactNumber;
	private String email;
	
	public Customer(String name, String contactNumber, String email) {
		this.name = name;
		this.contactNumber = contactNumber;
		this.email = email;
	}
	
	public abstract String getCustomerID();
	
	public String getName() {
		return name;
	}
	
	public String getContactNumber() {
		return contactNumber;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void displayDetails() {
		System.out.println("Customer Name: " + name);
		System.out.println("Customer ID: " + getCustomerID());
		System.out.println("Contact: " + contactNumber);
		System.out.println("Email: " + email);
	}
}
