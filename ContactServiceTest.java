// Rebekah Cruz
// CS 320 Software Test, Automation QA
// Professor Lewis
// November 15th, 2026

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

//Test for ContactService class
class ContactServiceTest {

	// Make sure contact can be added and found by ID
	@Test
	void testAddContact() {

		ContactService service = new ContactService();

		Contact contact = new Contact("C123", "Rebekah", "Cruz", "1234567890", "Central Perk, NYC");

		// Add contact to service
		service.addContact(contact);

		// Check that contact was saved
		assertEquals(contact, service.getContact("C123"));
	}
	
    // Make sure duplicate contact IDs aren't allowed
    @Test
    void testDuplicateContact() {

        ContactService service = new ContactService();

        // Create two contacts with the same ID
        Contact contact1 = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        Contact contact2 = new Contact("C123", "Chandler", "Bing",
                "9876543210", "New York, NYC");

        // Add first contact
        service.addContact(contact1);

        // Check that second contact gets rejected
        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(contact2));
    }
    
    // Make sure contacts can be deleted by ID
    @Test
    void testDeleteContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        // Add contact before deleting it
        service.addContact(contact);

        // Delete contact using its ID
        service.deleteContact("C123");

        // Check that contact is no longer there
        assertNull(service.getContact("C123"));
    }
    
    // Make sure contact information can be updated by ID
    @Test
    void testUpdateContact() {

        ContactService service = new ContactService();

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        // Add contact before updating
        service.addContact(contact);

        // Update contact information
        service.updateContact("C123", "Chandler", "Bing",
                "9876543210", "New York, NYC");

        // Check that changes were saved
        Contact updated = service.getContact("C123");

        assertEquals("Chandler", updated.getFirstName());
        assertEquals("Bing", updated.getLastName());
        assertEquals("9876543210", updated.getPhone());
        assertEquals("New York, NYC", updated.getAddress());

        // Make sure contact ID didn't change
        assertEquals("C123", updated.getContactId());
    }
    
    // Make sure invalid contact operations are rejected
    @Test
    void testInvalidContactOperations() {

        ContactService service = new ContactService();

        // Can't add null contact
        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(null));

        // Can't delete contact that doesn't exist
        assertThrows(IllegalArgumentException.class, () ->
                service.deleteContact("C000"));

        // Can't update contact that doesn't exist
        assertThrows(IllegalArgumentException.class, () ->
                service.updateContact("C000", "Chandler", "Bing",
                        "9876543210", "New York, NYC"));
    }
    
    // Make sure invalid updates don't change existing information
    @Test
    void testFailedUpdate() {

        ContactService service = new ContactService();

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        service.addContact(contact);

        // Update with an invalid phone number
        assertThrows(IllegalArgumentException.class, () ->
                service.updateContact("C123", "Chandler", "Bing",
                        "12345", "New York, NYC"));

        // Check that original information is still there
        assertEquals("Rebekah", contact.getFirstName());
        assertEquals("Cruz", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("Central Perk, NYC", contact.getAddress());
    } 
}