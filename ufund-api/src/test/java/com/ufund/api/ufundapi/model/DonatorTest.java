package com.ufund.api.ufundapi.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DonatorTest {

    @Test
    void testConstructorAndGetters() {
        // Arrange
        String name = "Alice";
        Double donations = 100.0;

        // Act
        Donator donator = new Donator(name, donations);

        // Assert
        assertEquals(name, donator.getName());
        assertEquals(donations, donator.getDonations());
    }

    @Test
    void testSetName() {
        // Arrange
        Donator donator = new Donator("Initial Name", 50.0);
        String newName = "Updated Name";

        // Act
        donator.setName(newName);

        // Assert
        assertEquals(newName, donator.getName());
    }

    @Test
    void testSetDonations() {
        // Arrange
        Donator donator = new Donator("Alice", 50.0);
        Double newDonations = 75.0;

        // Act
        donator.setDonations(newDonations);

        // Assert
        assertEquals(newDonations, donator.getDonations());
    }

    @Test
    void testToString() {
        // Arrange
        Donator donator = new Donator("Alice", 100.0);
        String expectedString = "Need [name=Alice, dontions=100]"; // Note the typo "dontions" matches the original STRING_FORMAT constant

        // Act
        String result = donator.toString();

        // Assert
        assertEquals(expectedString, result);
    }
}
