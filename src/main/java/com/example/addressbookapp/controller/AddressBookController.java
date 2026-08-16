package com.example.addressbookapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @GetMapping("/")
    public String getALlContacts(){
        return "GET Request Successful";
    }

    @GetMapping("/get/{id}")
    public String getContactById(@PathVariable int id){
        return "GET Contact with ID: " + id;
    }

    @PostMapping("/create")
    public String createContact(@RequestBody String contact){
        return "POST Request Successful: " + contact;
    }

    @PutMapping("/update/{id}")
    public String updateContact(@PathVariable int id, @RequestBody String contact){
        return "PUT Request Successful for ID: " + id + " : "+ contact;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteContact(@PathVariable int id){
        return "DELETE contact with ID: " + id;
    }
}
