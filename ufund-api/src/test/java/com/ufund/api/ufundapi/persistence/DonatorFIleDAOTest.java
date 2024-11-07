package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Donator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DonatorFileDAOTest {

    @Mock
    private ObjectMapper mockObjectMapper;

    @InjectMocks
    private DonatorFileDAO donatorFileDAO;

    @Value("${donations.file}")
    private String filename;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        donatorFileDAO = new DonatorFileDAO(filename, mockObjectMapper);
    }

    @Test
    void testGetDonators_Success() throws IOException {
        // Arrange
        HashMap<String, Donator> mockDonators = new HashMap<>();
        mockDonators.put("Alice", new Donator("Alice", 100.0));
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenReturn(mockDonators);

        // Act
        Donator[] donators = donatorFileDAO.getDonators();

        // Assert
        assertEquals(1, donators.length);
        assertEquals("Alice", donators[0].getName());
        assertEquals(100.0, donators[0].getDonations());
    }

    @Test
    void testGetDonator_ExistingDonator() throws IOException {
        // Arrange
        HashMap<String, Donator> mockDonators = new HashMap<>();
        mockDonators.put("Alice", new Donator("Alice", 100.0));
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenReturn(mockDonators);
        donatorFileDAO.load();

        // Act
        Donator result = donatorFileDAO.getDonator("Alice");

        // Assert
        assertNotNull(result);
        assertEquals("Alice", result.getName());
        assertEquals(100.0, result.getDonations());
    }

    @Test
    void testGetDonator_NonExistingDonator() throws IOException {
        // Arrange
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenReturn(new HashMap<>());

        donatorFileDAO.load();

        // Act
        Donator result = donatorFileDAO.getDonator("NonExistent");

        // Assert
        assertNull(result);
    }

    @Test
    void testUpdateDonator_NewDonator() throws IOException {
        // Arrange
        HashMap<String, Donator> mockDonators = new HashMap<>();
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenReturn(mockDonators);
        doNothing().when(mockObjectMapper).writeValue(any(File.class), any());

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
        // Arrange
        HashMap<String, Donator> mockDonators = new HashMap<>();
        Donator existingDonator = new Donator("Alice", 100.0);
        mockDonators.put("Alice", existingDonator);
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenReturn(mockDonators);
        doNothing().when(mockObjectMapper).writeValue(any(File.class), any());
        donatorFileDAO.load();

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
    void testLoad_FileNotFound() throws IOException {
        // Arrange
        when(mockObjectMapper.readValue(any(File.class), eq(new TypeReference<HashMap<String, Donator>>() {
        })))
                .thenThrow(new IOException("File not found"));
        // Act & Assert
        assertThrows(IOException.class, () -> donatorFileDAO.load());
    }
}
