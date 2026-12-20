// Rebekah Cruz
// CS 320 Software Test, Automation QA
// Professor Lewis
// November 15th, 2026

public class Contact {

	// Keeps track of each contact's information
	private final String contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Sets up a new contact with the information entered
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		
		// Make sure the ID isn't missing or too long
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Contact ID must be 10 characters or less");
		}
		this.contactId = contactId;
		
		// Check that the first name isn't missing or longer than 10 characters
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be 10 characters or less");
		}
		this.firstName = firstName;
		
		// Check the last name too
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be 10 characters or less");
		}
		this.lastName = lastName;
		
		// Check that the phone number is exactly 10 digits long
		if (phone == null || !phone.matches("[0-9]{10}")) {
			throw new IllegalArgumentException("Phone number must be exatcly 10 digits");
		}
		this.phone = phone;
		
		// Check that the adderess isn't missing or over 30 characters
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address must be 30 characters or less");
		}
		this.address = address;
	}
	
	// Get the contact's information
	public String getContactId() {
		return contactId;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	// Check first name, then update it
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be 10 characters or less ");
		}
		this.firstName = firstName;
	}
	
	// Check last name, then update it
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be 10 charcters or less");
		}
		this.lastName = lastName;
	}
	
	// Make sure the new phone number is exactly 10 digits long
	public void setPhone(String phone) {
		if (phone == null || !phone.matches("[0-9]{10}")) {
			throw new IllegalArgumentException("Phone number must be exactly 10 digits");
		}
		this.phone = phone;
	}
	
	// Check new address before updating it
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address must be 30 characters or less");
		}
		this.address = address;
	}
}