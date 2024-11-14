package com.ufund.api.ufundapi.service;

import com.ufund.api.ufundapi.persistence.DonatorDAO;
import com.ufund.api.ufundapi.model.Donator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Tag("Service-tier")
class DonatorServiceTest {

    @Mock
    private DonatorDAO donatorDao;

    @InjectMocks
    private DonatorService donatorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetDonator_Success() throws IOException {
        // Arrange
        String name = "John Doe";
        Donator expectedDonator = new Donator(name, 100.0);
        when(donatorDao.getDonator(name)).thenReturn(expectedDonator);

        // Act
        Donator result = donatorService.getDonator(name);

        // Assert
        assertNotNull(result);
        assertEquals(expectedDonator, result);
        verify(donatorDao, times(1)).getDonator(name);
    }

    @Test
    void testGetDonator_NotFound() throws IOException {
        // Arrange
        String name = "Non Existent Donator";
        when(donatorDao.getDonator(name)).thenReturn(null);

        // Act
        Donator result = donatorService.getDonator(name);

        // Assert
        assertNull(result);
        verify(donatorDao, times(1)).getDonator(name);
    }

    @Test
    void testGetDonators_Success() throws IOException {
        // Arrange
        Donator[] expectedDonators = {
                new Donator("Alice", 50.0),
                new Donator("Bob", 75.0)
        };
        when(donatorDao.getDonators()).thenReturn(expectedDonators);

        // Act
        Donator[] result = donatorService.getDonators();

        // Assert
        assertNotNull(result);
        assertArrayEquals(expectedDonators, result);
        verify(donatorDao, times(1)).getDonators();
    }

    @Test
    void testUpdateDonator_Success() throws IOException {
        // Arrange
        String name = "John Doe";
        Double donations = 150.0;

        // Act
        donatorService.updateDonator(name, donations);

        // Assert
        verify(donatorDao, times(1)).updateDonator(name, donations);
    }

    @Test
    void testUpdateDonator_IOException() throws IOException {
        // Arrange
        String name = "John Doe";
        Double donations = 150.0;
        doThrow(new IOException("Storage issue")).when(donatorDao).updateDonator(name, donations);

        // Act & Assert
        assertThrows(IOException.class, () -> donatorService.updateDonator(name, donations));
        verify(donatorDao, times(1)).updateDonator(name, donations);
    }

    @Test
    public void testDelete() throws IOException {
        Double total = 100.01;

        when(donatorDao.getTotalDonationAmount()).thenReturn(total);
        Double res = donatorService.getTotalDonationAmount();

        assertEquals(total, res);
    }
}
