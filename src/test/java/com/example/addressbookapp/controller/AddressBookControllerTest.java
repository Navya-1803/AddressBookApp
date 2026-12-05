
package com.example.addressbookapp.controller;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import com.example.addressbookapp.service.AddressBookService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AddressBookController.class)
class AddressBookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AddressBookService addressBookService;

    @Test
    void testGetAllContacts() throws Exception {

        List<AddressBookData> contacts = List.of(
                new AddressBookData(1, "Navya", "9876543210"),
                new AddressBookData(2, "Rahul", "9123456780")
        );

        when(addressBookService.getAllContacts())
                .thenReturn(contacts);

        mockMvc.perform(get("/addressbook/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Navya"))
                .andExpect(jsonPath("$[1].name").value("Rahul"));

        verify(addressBookService).getAllContacts();
    }

    @Test
    void testGetAllContactsWhenEmpty() throws Exception {

        when(addressBookService.getAllContacts())
                .thenReturn(List.of());

        mockMvc.perform(get("/addressbook/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void testGetContactById() throws Exception {

        AddressBookData contact =
                new AddressBookData(1, "Navya", "9876543210");

        when(addressBookService.getContactById(1))
                .thenReturn(contact);

        mockMvc.perform(get("/addressbook/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Navya"))
                .andExpect(jsonPath("$.phoneNumber").value("9876543210"));
    }

    @Test
    void testGetContactWithInvalidId() throws Exception {

        when(addressBookService.getContactById(100))
                .thenReturn(null);

        mockMvc.perform(get("/addressbook/get/100"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateContact() throws Exception {

        AddressBookDTO dto =
                new AddressBookDTO("Navya", "9876543210");

        AddressBookData contact =
                new AddressBookData(1, "Navya", "9876543210");

        when(addressBookService.createContact(any(AddressBookDTO.class)))
                .thenReturn(contact);

        mockMvc.perform(post("/addressbook/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Navya"))
                .andExpect(jsonPath("$.phoneNumber").value("9876543210"));

        verify(addressBookService).createContact(any(AddressBookDTO.class));
    }

    @Test
    void testUpdateContact() throws Exception {

        AddressBookDTO dto =
                new AddressBookDTO("Priya", "9999999999");

        AddressBookData updatedContact =
                new AddressBookData(1, "Priya", "9999999999");

        when(addressBookService.updateContact(
                eq(1), any(AddressBookDTO.class)))
                .thenReturn(updatedContact);

        mockMvc.perform(put("/addressbook/update/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Priya"))
                .andExpect(jsonPath("$.phoneNumber").value("9999999999"));
    }

    @Test
    void testUpdateContactWithInvalidId() throws Exception {

        AddressBookDTO dto =
                new AddressBookDTO("Priya", "9999999999");

        when(addressBookService.updateContact(
                eq(100), any(AddressBookDTO.class)))
                .thenReturn(null);

        mockMvc.perform(put("/addressbook/update/100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteContact() throws Exception {

        when(addressBookService.deleteContact(1))
                .thenReturn(true);

        mockMvc.perform(delete("/addressbook/delete/1"))
                .andExpect(status().isNoContent());

        verify(addressBookService).deleteContact(1);
    }

    @Test
    void testDeleteContactWithInvalidId() throws Exception {

        when(addressBookService.deleteContact(100))
                .thenReturn(false);

        mockMvc.perform(delete("/addressbook/delete/100"))
                .andExpect(status().isNotFound());

        verify(addressBookService).deleteContact(100);
    }
}
