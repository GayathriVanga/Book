package Controller;
import java.util.ArrayList;
import java.util.List;

import Model.ContactModel;


public class ContactController {
    private List<ContactModel> contacts;

    public ContactController() {
        contacts = new ArrayList<>();
    }

    public void addContact(String name, String phoneNumber, String email) {
        ContactModel newContact = new ContactModel(name, phoneNumber, email);
        contacts.add(newContact);
    }

    public boolean updateContact(String oldName, String newName, String newPhone, String newEmail) {
        for (ContactModel contact : contacts) {
            if (contact.getName().equalsIgnoreCase(oldName)) {
                contact.setName(newName);
                contact.setPhoneNumber(newPhone);
                contact.setEmail(newEmail);
                return true;
            }
        }
        return false;
    }

    public boolean deleteContact(String name) {
        return contacts.removeIf(contact -> contact.getName().equalsIgnoreCase(name));
    }

    public void listAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        System.out.println("Contact List:");
        for (ContactModel contact : contacts) {
            System.out.println("Name: " + contact.getName());
            System.out.println("Phone: " + contact.getPhoneNumber());
            System.out.println("Email: " + contact.getEmail());
            System.out.println("---------------------------");
        }
    }

    public void searchContact(String keyword) {
        boolean found = false;
        for (ContactModel contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                contact.getPhoneNumber().contains(keyword) ||
                contact.getEmail().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println("Name: " + contact.getName());
                System.out.println("Phone: " + contact.getPhoneNumber());
                System.out.println("Email: " + contact.getEmail());
                System.out.println("---------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No contacts matched the search criteria.");
        }
    }
}
