package View;

import Controller.ContactController;
import java.util.Scanner;
public class ContactView {
    private ContactController controller = new ContactController();
    private Scanner input = new Scanner(System.in);
    public void addContactView() {
        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Enter phone number: ");
        String phone = input.nextLine();
        System.out.print("Enter email address: ");
        String email = input.nextLine();
        controller.addContact(name, phone, email);
        System.out.println("Contact added successfully.");
    }
    public void listContactsView() {
        controller.listAllContacts();
    }
    public void updateContactView() {
        System.out.print("Enter existing contact name to update: ");
        String oldName = input.nextLine();
        System.out.print("Enter new name: ");
        String newName = input.nextLine();
        System.out.print("Enter new phone number: ");
        String newPhone = input.nextLine();
        System.out.print("Enter new email: ");
        String newEmail = input.nextLine();
        boolean updated = controller.updateContact(oldName, newName, newPhone, newEmail);
        System.out.println(updated ? "Contact updated successfully." : "Contact not found.");
    }
    public void deleteContactView() {
        System.out.print("Enter contact name to delete: ");
        String name = input.nextLine();
        boolean deleted = controller.deleteContact(name);
        System.out.println(deleted ? "Contact deleted successfully." : "Contact not found.");
    }
    public void searchContactView() {
        System.out.print("Enter name, phone, or email to search: ");
        String keyword = input.nextLine();
        controller.searchContact(keyword);
    }
}
