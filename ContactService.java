// Rebekah Cruz
// CS 320 Software Test, Automation QA
// Professor Lewis
// November 15th, 2026

import java.util.HashMap;

public class ContactService {

	// Store contacts by their unique ID
	private HashMap<String, Contact> contacts = new HashMap<>();
	
	// Add a contact, but make sure it's valid first
	public void addContact(Contact contact) {
		
		// Dont' try to add a contact if it doesn't exist
		if (contact == null) {
			throw new IllegalArgumentException("contact cannot be null");
		}
		
		// Check if someone already has this ID
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact ID already exists");
		}
		
		// If everything checks out, add the contact
		contacts.put(contact.getContactId(), contact);
	}
	
	// Delete contact using their ID
public void deleteContact(String contactId) {
		
		// Make sure the contact exists before deleting it
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID not found");
		}
		
		// Remove contact using its ID
		contacts.remove(contactId);
	}
	
public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
	
	// Look for contact by its ID
	Contact contact = contacts.get(contactId);
	
	// Make sure the contact exsists
	if (contact == null) {
		throw new IllegalArgumentException("Contact ID not found");
	}
	
	// Check all information before updating
	if (firstName == null || firstName.length() > 10 ||
		lastName == null || lastName.length() > 10 ||
		phone == null || !phone.matches("[0-9]{10}") ||
		address == null ||  address.length() > 30) {
		
		throw new IllegalArgumentException("Invalid contact information");
	}
	
	// Update contact's information
	contact.setFirstName(firstName);
	contact.setLastName(lastName);
	contact.setPhone(phone);
	contact.setAddress(address);
	}

	// Find contact using their ID
	public Contact getContact(String contactId) {
		
		// Look for contact by ID
		return contacts.get(contactId);
	}
}