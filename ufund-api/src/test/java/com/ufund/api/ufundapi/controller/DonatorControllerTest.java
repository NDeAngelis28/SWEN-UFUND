package com.ufund.api.ufundapi.controller;

import com.ufund.api.ufundapi.model.Donator;
import com.ufund.api.ufundapi.service.DonatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Tag("Controller-tier")
class DonatorControllerTest {

    private MockMvc mockMvc;

    @Mock
    private DonatorService donatorService;

    @InjectMocks
    private DonatorController donatorController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(donatorController).build();
    }

    @Test
    void testGetDonator_Success() throws Exception {
        // Arrange
        String name = "Alice";
        Donator donator = new Donator(name, 100.0);
        when(donatorService.getDonator(name)).thenReturn(donator);

        // Act & Assert
        mockMvc.perform(get("/donator/{name}", name)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name))
                .andExpect(jsonPath("$.donations").value(100.0));

        verify(donatorService, times(1)).getDonator(name);
    }

    @Test
    void testGetDonator_NotFound() throws Exception {
        // Arrange
        String name = "NonExistent";
        when(donatorService.getDonator(name)).thenReturn(null);

        // Act & Assert
        mockMvc.perform(get("/donator/{name}", name)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(donatorService, times(1)).getDonator(name);
    }

    @Test
    void testGetDonator_InternalServerError() throws Exception {
        // Arrange
        String name = "Alice";
        when(donatorService.getDonator(name)).thenThrow(new RuntimeException("Internal error"));

        // Act & Assert
        mockMvc.perform(get("/donator/{name}", name)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());

        verify(donatorService, times(1)).getDonator(name);
    }

    @Test
    void testGetDonators_Success() throws Exception {
        // Arrange
        Donator[] donators = {
                new Donator("Alice", 50.0),
                new Donator("Bob", 75.0)
        };
        when(donatorService.getDonators()).thenReturn(donators);

        // Act & Assert
        mockMvc.perform(get("/donator")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[0].donations").value(50.0))
                .andExpect(jsonPath("$[1].name").value("Bob"))
                .andExpect(jsonPath("$[1].donations").value(75.0));

        verify(donatorService, times(1)).getDonators();
    }

    @Test
    void testGetDonators_InternalServerError() throws Exception {
        // Arrange
        when(donatorService.getDonators()).thenThrow(new RuntimeException("Internal error"));

        // Act & Assert
        mockMvc.perform(get("/donator")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());

        verify(donatorService, times(1)).getDonators();
    }

    @Test
    void testGetTotalDonationAmount() throws Exception {
        // Arrange
        Double total = 150.59;

        when(donatorService.getTotalDonationAmount()).thenReturn(total);

        // Act & Assert
        ResponseEntity<Double> res = donatorController.getTotalDonationAmount();
        assertEquals(total, res.getBody());
        assertEquals(HttpStatus.OK, res.getStatusCode());
    }

    @Test
    void testGetTotalDonationAmountInternalServerError() throws Exception {
        // Arrange
        when(donatorService.getTotalDonationAmount()).thenThrow(new RuntimeException("Internal error"));

        // Act & Assert
        ResponseEntity<Double> res = donatorController.getTotalDonationAmount();
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, res.getStatusCode());
    }
}
