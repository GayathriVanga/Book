package Main;
import View.ContactView;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactView view = new ContactView();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Address Book Menu ---");
            System.out.println("1. Add New Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1 -> view.addContactView();
                case 2 -> view.listContactsView();
                case 3 -> view.updateContactView();
                case 4 -> view.deleteContactView();
                case 5 -> view.searchContactView();
                case 6 -> {
                    exit = true;
                    System.out.println("Exiting Address Book. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select between 1 and 6.");
            }
        }
        scanner.close();
    }
}
