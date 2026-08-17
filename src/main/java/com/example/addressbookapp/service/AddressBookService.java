package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private final List<AddressBookData> addressBookList = new ArrayList<>();

    private int idCounter = 1;

    public AddressBookData createContact(AddressBookDTO addressBookDTO) {

        AddressBookData addressBook = new AddressBookData(
                idCounter++,
                addressBookDTO.getName(),
                addressBookDTO.getPhoneNumber()
        );

        addressBookList.add(addressBook);

        return addressBook;
    }

    public List<AddressBookData> getAllContacts() {
        return addressBookList;
    }

    public AddressBookData getContactById(int id) {

        return addressBookList.stream()
                .filter(contact -> contact.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public AddressBookData updateContact(
            int id,
            AddressBookDTO addressBookDTO) {

        AddressBookData existingContact = getContactById(id);

        if (existingContact == null) {
            return null;
        }

        existingContact.setName(addressBookDTO.getName());
        existingContact.setPhoneNumber(addressBookDTO.getPhoneNumber());

        return existingContact;
    }

    public boolean deleteContact(int id) {

        AddressBookData contact = getContactById(id);

        if (contact == null) {
            return false;
        }

        addressBookList.remove(contact);
        return true;
    }
}