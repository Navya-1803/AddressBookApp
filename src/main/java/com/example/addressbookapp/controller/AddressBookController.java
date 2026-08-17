package com.example.addressbookapp.controller;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import com.example.addressbookapp.service.AddressBookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService addressBookService;

    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    @GetMapping("/")
    public ResponseEntity<List<AddressBookData>> getAllContacts() {

        return new ResponseEntity<>(
                addressBookService.getAllContacts(),
                HttpStatus.OK
        );
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<AddressBookData> getContact(
            @PathVariable int id) {

        AddressBookData contact =
                addressBookService.getContactById(id);

        if (contact == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(contact, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<AddressBookData> createContact(
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookData contact =
                addressBookService.createContact(addressBookDTO);

        return new ResponseEntity<>(
                contact,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBookData> updateContact(
            @PathVariable int id,
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookData contact =
                addressBookService.updateContact(id, addressBookDTO);

        if (contact == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(contact, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteContact(
            @PathVariable int id) {

        boolean deleted =
                addressBookService.deleteContact(id);

        if (!deleted) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}