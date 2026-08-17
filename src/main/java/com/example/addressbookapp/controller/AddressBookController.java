package com.example.addressbookapp.controller;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import com.example.addressbookapp.service.AddressBookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService addressBookService;

    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> getAllContacts() {

        Map<String, String> response = new HashMap<>();
        response.put("message", "GET Request Successful");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Map<String, Object>> getContact(
            @PathVariable int id) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", "GET Contact Successful");
        response.put("id", id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<AddressBookData> createContact(
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookData addressBook =
                addressBookService.createContact(addressBookDTO);

        return new ResponseEntity<>(addressBook, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBookData> updateContact(
            @PathVariable int id,
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookData addressBook =
                addressBookService.updateContact(addressBookDTO);

        return new ResponseEntity<>(addressBook, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteContact(
            @PathVariable int id) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", "DELETE Request Successful");
        response.put("id", id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}