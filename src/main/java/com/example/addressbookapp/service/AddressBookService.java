package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;

@Service
public class AddressBookService {

    public AddressBookData createContact(AddressBookDTO addressBookDTO) {

        return new AddressBookData(
                addressBookDTO.getName(),
                addressBookDTO.getPhoneNumber()
        );
    }

    public AddressBookData updateContact(AddressBookDTO addressBookDTO) {

        return new AddressBookData(
                addressBookDTO.getName(),
                addressBookDTO.getPhoneNumber()
        );
    }
}