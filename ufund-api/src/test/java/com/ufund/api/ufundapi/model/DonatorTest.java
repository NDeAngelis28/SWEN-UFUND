package com.ufund.api.ufundapi.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Tag;

@Tag("Model-tier")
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
        Double donation = 100.00;
        String expectedString = String.format("Need [name=%s, donations=%f]", "Alice", donation.doubleValue());

        // Act
        String result = donator.toString();

        // Assert
        assertEquals(expectedString, result);
    }
}
