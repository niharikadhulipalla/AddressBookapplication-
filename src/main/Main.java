package main;

import controller.ContactController;
import model.ContactDAO;
import view.ContactView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactDAO model = new ContactDAO();
        ContactView view = new ContactView();
        ContactController controller = new ContactController(model, view);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Address Book Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Search Contact");
            System.out.println("6. Sort Contacts");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    controller.addContact(name, phone, email, address);
                    break;
                case 2:
                    System.out.print("Enter contact index to edit: ");
                    int editIndex = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    name = sc.nextLine();
                    System.out.print("Phone: ");
                    phone = sc.nextLine();
                    System.out.print("Email: ");
                    email = sc.nextLine();
                    System.out.print("Address: ");
                    address = sc.nextLine();
                    controller.editContact(editIndex, name, phone, email, address);
                    break;
                case 3:
                    System.out.print("Enter contact index to delete: ");
                    int deleteIndex = sc.nextInt();
                    controller.deleteContact(deleteIndex);
                    break;
                case 4:
                    controller.displayAllContacts();
                    break;
                case 5:
                    System.out.print("Enter keyword (name/phone/email): ");
                    String keyword = sc.nextLine();
                    controller.searchContact(keyword);
                    break;
                case 6:
                    System.out.print("Sort by (name/phone/email): ");
                    String criteria = sc.nextLine();
                    controller.sortContacts(criteria);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
