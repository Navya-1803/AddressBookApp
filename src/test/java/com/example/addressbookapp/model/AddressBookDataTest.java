
package com.example.addressbookapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressBookDataTest {

    @Test
    void testDefaultConstructor() {
        AddressBookData data = new AddressBookData();

        assertEquals(0, data.getId());
        assertNull(data.getName());
        assertNull(data.getPhoneNumber());
    }

    @Test
    void testParameterizedConstructor() {
        AddressBookData data =
                new AddressBookData(1, "Navya", "9876543210");

        assertEquals(1, data.getId());
        assertEquals("Navya", data.getName());
        assertEquals("9876543210", data.getPhoneNumber());
    }

    @Test
    void testSetId() {
        AddressBookData data = new AddressBookData();

        data.setId(10);

        assertEquals(10, data.getId());
    }

    @Test
    void testSetName() {
        AddressBookData data = new AddressBookData();

        data.setName("Rahul");

        assertEquals("Rahul", data.getName());
    }

    @Test
    void testSetPhoneNumber() {
        AddressBookData data = new AddressBookData();

        data.setPhoneNumber("9123456780");

        assertEquals("9123456780", data.getPhoneNumber());
    }

    @Test
    void testUpdateContactDetails() {
        AddressBookData data =
                new AddressBookData(1, "Navya", "9876543210");

        data.setName("Priya");
        data.setPhoneNumber("9999999999");

        assertEquals(1, data.getId());
        assertEquals("Priya", data.getName());
        assertEquals("9999999999", data.getPhoneNumber());
    }

    @Test
    void testSetNullValues() {
        AddressBookData data =
                new AddressBookData(1, "Navya", "9876543210");

        data.setName(null);
        data.setPhoneNumber(null);

        assertNull(data.getName());
        assertNull(data.getPhoneNumber());
    }

    @Test
    void testZeroId() {
        AddressBookData data =
                new AddressBookData(0, "Navya", "9876543210");

        assertEquals(0, data.getId());
    }
}
