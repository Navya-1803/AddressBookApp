
package com.example.addressbookapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressBookDTOTest {

    @Test
    void testDefaultConstructor() {
        AddressBookDTO dto = new AddressBookDTO();

        assertNull(dto.getName());
        assertNull(dto.getPhoneNumber());
    }

    @Test
    void testParameterizedConstructor() {
        AddressBookDTO dto =
                new AddressBookDTO("Navya", "9876543210");

        assertEquals("Navya", dto.getName());
        assertEquals("9876543210", dto.getPhoneNumber());
    }

    @Test
    void testSetName() {
        AddressBookDTO dto = new AddressBookDTO();

        dto.setName("Rahul");

        assertEquals("Rahul", dto.getName());
    }

    @Test
    void testSetPhoneNumber() {
        AddressBookDTO dto = new AddressBookDTO();

        dto.setPhoneNumber("9123456780");

        assertEquals("9123456780", dto.getPhoneNumber());
    }

    @Test
    void testSetNullValues() {
        AddressBookDTO dto =
                new AddressBookDTO("Navya", "9876543210");

        dto.setName(null);
        dto.setPhoneNumber(null);

        assertNull(dto.getName());
        assertNull(dto.getPhoneNumber());
    }

    @Test
    void testSetEmptyValues() {
        AddressBookDTO dto = new AddressBookDTO();

        dto.setName("");
        dto.setPhoneNumber("");

        assertEquals("", dto.getName());
        assertEquals("", dto.getPhoneNumber());
    }
}
