package controller;

import model.Contact;
import model.ContactDAO;
import view.ContactView;
import java.util.List;

public class ContactController {
    private ContactDAO model;
    private ContactView view;

    public ContactController(ContactDAO model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void addContact(String name, String phone, String email, String address) {
        model.addContact(new Contact(name, phone, email, address));
        view.showMessage("Contact added successfully.");
    }

    public void editContact(int index, String name, String phone, String email, String address) {
        model.updateContact(index, new Contact(name, phone, email, address));
        view.showMessage("Contact updated successfully.");
    }

    public void deleteContact(int index) {
        model.deleteContact(index);
        view.showMessage("Contact deleted successfully.");
    }

    public void displayAllContacts() {
        view.displayContacts(model.getAllContacts());
    }

    public void searchContact(String keyword) {
        List<Contact> results = model.search(keyword);
        view.displayContacts(results);
    }

    public void sortContacts(String criteria) {
        List<Contact> sorted;
        switch (criteria.toLowerCase()) {
            case "name":
                sorted = model.sortByName();
                break;
            case "phone":
                sorted = model.sortByPhone();
                break;
            case "email":
                sorted = model.sortByEmail();
                break;
            default:
                view.showMessage("Invalid sorting criteria.");
                return;
        }
        view.displayContacts(sorted);
    }
}
