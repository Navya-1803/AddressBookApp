
package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBookData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AddressBookServiceTest {

    private AddressBookService addressBookService;

    @BeforeEach
    void setUp() {
        addressBookService = new AddressBookService();
    }

    @Test
    void testCreateContact() {
        AddressBookDTO dto =
                new AddressBookDTO("Navya", "9876543210");

        AddressBookData contact =
                addressBookService.createContact(dto);

        assertNotNull(contact);
        assertEquals(1, contact.getId());
        assertEquals("Navya", contact.getName());
        assertEquals("9876543210", contact.getPhoneNumber());
    }

    @Test
    void testGenerateSequentialIds() {
        AddressBookData first =
                addressBookService.createContact(
                        new AddressBookDTO("Navya", "9876543210"));

        AddressBookData second =
                addressBookService.createContact(
                        new AddressBookDTO("Rahul", "9123456780"));

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
    }

    @Test
    void testGetAllContacts() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        addressBookService.createContact(
                new AddressBookDTO("Rahul", "9123456780"));

        List<AddressBookData> contacts =
                addressBookService.getAllContacts();

        assertEquals(2, contacts.size());
    }

    @Test
    void testGetAllContactsWhenEmpty() {
        List<AddressBookData> contacts =
                addressBookService.getAllContacts();

        assertNotNull(contacts);
        assertTrue(contacts.isEmpty());
    }

    @Test
    void testGetContactById() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        AddressBookData contact =
                addressBookService.getContactById(1);

        assertNotNull(contact);
        assertEquals("Navya", contact.getName());
    }

    @Test
    void testGetContactByInvalidId() {
        AddressBookData contact =
                addressBookService.getContactById(100);

        assertNull(contact);
    }

    @Test
    void testUpdateContact() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        AddressBookDTO updatedDTO =
                new AddressBookDTO("Priya", "9999999999");

        AddressBookData updatedContact =
                addressBookService.updateContact(1, updatedDTO);

        assertNotNull(updatedContact);
        assertEquals(1, updatedContact.getId());
        assertEquals("Priya", updatedContact.getName());
        assertEquals("9999999999", updatedContact.getPhoneNumber());
    }

    @Test
    void testUpdateContactWithInvalidId() {
        AddressBookDTO dto =
                new AddressBookDTO("Priya", "9999999999");

        AddressBookData contact =
                addressBookService.updateContact(100, dto);

        assertNull(contact);
    }

    @Test
    void testDeleteContact() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        boolean deleted =
                addressBookService.deleteContact(1);

        assertTrue(deleted);
        assertTrue(addressBookService.getAllContacts().isEmpty());
    }

    @Test
    void testDeleteContactWithInvalidId() {
        boolean deleted =
                addressBookService.deleteContact(100);

        assertFalse(deleted);
    }

    @Test
    void testContactDoesNotExistAfterDeletion() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        addressBookService.deleteContact(1);

        AddressBookData contact =
                addressBookService.getContactById(1);

        assertNull(contact);
    }

    @Test
    void testDeleteOneContactFromMultipleContacts() {
        addressBookService.createContact(
                new AddressBookDTO("Navya", "9876543210"));

        addressBookService.createContact(
                new AddressBookDTO("Rahul", "9123456780"));

        boolean deleted =
                addressBookService.deleteContact(1);

        assertTrue(deleted);
        assertEquals(1, addressBookService.getAllContacts().size());
        assertEquals("Rahul",
                addressBookService.getContactById(2).getName());
    }
}
