import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        // Create a HashMap to store contacts
        HashMap<String, Contact> contacts = new HashMap<>();

        // Add five contacts
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Sarah Smith", new Contact("Sarah Smith", "+1 617 555 0102"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+1 617 555 0103"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 617 555 0104"));
        contacts.put("James Wilson", new Contact("James Wilson", "+1 617 555 0105"));

        // Look up an existing contact
        System.out.println("=== Contact Lookup ===");

        Contact found = contacts.get("Ada Lovelace");

        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(found);
        }

        // Test a contact that does not exist
        System.out.println("\n=== Unknown Contact Lookup ===");

        Contact unknown = contacts.get("John Doe");

        if (unknown == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(unknown);
        }

        // Collect all contacts into an ArrayList
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());

        // Sort contacts alphabetically by name
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        // Print all contacts
        System.out.println("\n=== All Contacts ===");

        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }
}