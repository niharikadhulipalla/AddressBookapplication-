package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ContactDAO {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void updateContact(int index, Contact contact) {
        if (index >= 0 && index < contacts.size()) {
            contacts.set(index, contact);
        }
    }

    public void deleteContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
        }
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public List<Contact> search(String keyword) {
        return contacts.stream()
                .filter(c -> c.getName().equalsIgnoreCase(keyword) ||
                             c.getPhone().equalsIgnoreCase(keyword) ||
                             c.getEmail().equalsIgnoreCase(keyword))
                .collect(Collectors.toList());
    }

    public List<Contact> sortByName() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getName))
                .collect(Collectors.toList());
    }

    public List<Contact> sortByPhone() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getPhone))
                .collect(Collectors.toList());
    }

    public List<Contact> sortByEmail() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getEmail))
                .collect(Collectors.toList());
    }
}
