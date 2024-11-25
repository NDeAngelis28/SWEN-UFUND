package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Donator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Tag("Persistence-tier")
class DonatorFileDAOTest {

    private ObjectMapper mockObjectMapper;
    private DonatorFileDAO donatorFileDAO;
    HashMap<String, Donator> donatorMap;

    @BeforeEach
    void setUp() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        String filename = "test-donators.json";

        donatorMap = new HashMap<>();
        donatorMap.put("Bill", new Donator("Bill", 10.29));
        donatorMap.put("Gale", new Donator("Gale", 69.69));
        donatorMap.put("Alice", new Donator("Alice", 100.00));

        Donator[] donatorList = new Donator[3];
        donatorList[0] = new Donator("Bill", 10.29);
        donatorList[1] = new Donator("Gale", 69.69);
        donatorList[2] = new Donator("Alice", 100.00);

        when(mockObjectMapper.readValue(new File(filename), Donator[].class))
                .thenReturn(donatorList);

        // Instantiate DonatorFileDAO with test parameters
        donatorFileDAO = new DonatorFileDAO(filename, mockObjectMapper);
        donatorFileDAO.donators = donatorMap;
    }

    @Test
    void testGetDonators_Success() throws IOException {
        // Arrange
        HashMap<String, Donator> mockDonators = new HashMap<>();
        mockDonators.put("Alice", new Donator("Alice", 100.0));
        donatorFileDAO.donators = mockDonators;

        // Act
        Donator[] donators = donatorFileDAO.getDonators();

        // Assert
        assertEquals(1, donators.length);
        assertEquals("Alice", donators[0].getName());
        assertEquals(100.0, donators[0].getDonations());
    }

    @Test
    void testGetDonator_ExistingDonator() throws IOException {
        // Act
        Donator result = donatorFileDAO.getDonator("Alice");

        // Assert
        assertNotNull(result);
        assertEquals("Alice", result.getName());
        assertEquals(100.0, result.getDonations());
    }

    @Test
    void testGetDonator_NonExistingDonator() throws IOException {
        // Act
        Donator result = donatorFileDAO.getDonator("NonExistent");

        // Assert
        assertNull(result);
    }

    @Test
    void testUpdateDonator_NewDonator() throws IOException {
        // Started with NewDonator not a donator
        // Act
        donatorFileDAO.updateDonator("NewDonator", 50.0);
        Donator result = donatorFileDAO.getDonator("NewDonator");

        // Assert
        assertNotNull(result);
        assertEquals("NewDonator", result.getName());
        assertEquals(50.0, result.getDonations());
        verify(mockObjectMapper, times(1)).writeValue(any(File.class), any());
    }

    @Test
    void testUpdateDonator_ExistingDonator() throws IOException {
        // Started at Alice => 100.00
        // Act
        donatorFileDAO.updateDonator("Alice", 50.0);
        Donator result = donatorFileDAO.getDonator("Alice");

        // Assert
        assertNotNull(result);
        assertEquals("Alice", result.getName());
        assertEquals(150.0, result.getDonations());
        verify(mockObjectMapper, times(1)).writeValue(any(File.class), any());
    }

    @Test
    void testGetTotalDonationAmount() {
        // Act
        double result = assertDoesNotThrow(() -> donatorFileDAO.getTotalDonationAmount(),
                "Unexpected exception thrown");

        // Assert
        assertEquals(179.98, result, 0.001);
    }

    @Test
    void testGetTotalDonationAmount_NoDonators() {
        // Arrange
        donatorFileDAO.donators = new HashMap<>();

        // Act
        double result = assertDoesNotThrow(() -> donatorFileDAO.getTotalDonationAmount(),
                "Unexpected exception thrown");

        // Assert
        assertEquals(0.0, result, 0.001);
    }
}
