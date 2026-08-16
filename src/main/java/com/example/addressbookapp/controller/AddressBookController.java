package com.example.addressbookapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> getAllContacts(){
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
    public ResponseEntity<Map<String, Object>> createContact(
            @RequestBody Map<String, Object> contact) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", "POST Request Successful");
        response.put("data", contact);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateContact(
            @PathVariable int id,
            @RequestBody Map<String, Object> contact) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", "PUT Request Successful");
        response.put("id", id);
        response.put("data", contact);

        return new ResponseEntity<>(response, HttpStatus.OK);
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
