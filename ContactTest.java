// Rebekah Cruz
// CS 320 Software Test, Automation QA
// Professor Lewis
// November 15th, 2026

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// Test for Contact class
class ContactTest {

    // Make sure contact ID is saved correctly
    @Test
    void testContactId() {

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        assertEquals("C123", contact.getContactId());
    }

    // Check contact information was saved correctly
    @Test
    void testContactInformation() {

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        // Check each field
        assertEquals("Rebekah", contact.getFirstName());
        assertEquals("Cruz", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("Central Perk, NYC", contact.getAddress());
    }

    // Make sure contact IDs meet requirements
    @Test
    void testInvalidContactId() {

        // ID is too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C1234567890", "Rebekah", "Cruz",
                    "1234567890", "Central Perk, NYC");
        });

        // ID can't be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Rebekah", "Cruz",
                    "1234567890", "Central Perk, NYC");
        });
    }

    // Make sure first names meet requirements
    @Test
    void testInvalidFirstName() {

        // First name is too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Constantine", "Cruz",
                    "1234567890", "Central Perk, NYC");
        });

        // First name can't be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", null, "Cruz",
                    "1234567890", "Central Perk, NYC");
        });
    }

    // Make sure last names meet requirements
    @Test
    void testInvalidLastName() {

        // Last name is too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Bartorillos",
                    "1234567890", "Central Perk, NYC");
        });

        // Last name can't be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", null,
                    "1234567890", "Central Perk, NYC");
        });
    }

    // Make sure phone numbers have exactly 10 digits
    @Test
    void testInvalidPhone() {

        // Phone number is too short
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    "123456789", "Central Perk, NYC");
        });

        // Phone number is too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    "12345678901", "Central Perk, NYC");
        });

        // Phone number contains a letter
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    "123456789A", "Central Perk, NYC");
        });

        // Phone number can't be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    null, "Central Perk, NYC");
        });
    }

    // Make sure addresses meet requirements
    @Test
    void testInvalidAddress() {

        // Address is too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    "1234567890", "12345 Extremely Long Boulevard, NYC");
        });

        // Address can't be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("C123", "Rebekah", "Cruz",
                    "1234567890", null);
        });
    }

    // Make sure contact information can be updated
    @Test
    void testContactUpdates() {

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        // Update contact information
        contact.setFirstName("Chandler");
        contact.setLastName("Bing");
        contact.setPhone("9876543210");
        contact.setAddress("New York, NYC");

        // Check that changes were saved
        assertEquals("Chandler", contact.getFirstName());
        assertEquals("Bing", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("New York, NYC", contact.getAddress());

        // Contact ID should stay the same
        assertEquals("C123", contact.getContactId());
    }

    // Make sure invalid contact updates are rejected
    @Test
    void testInvalidContactUpdates() {

        Contact contact = new Contact("C123", "Rebekah", "Cruz",
                "1234567890", "Central Perk, NYC");

        // Check invalid first and last names
        assertThrows(IllegalArgumentException.class, () ->
                contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () ->
                contact.setLastName("Bartorillos"));

        // Check invalid phone number
        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone("123456789"));

        // Check invalid address
        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress(null));
    }
}