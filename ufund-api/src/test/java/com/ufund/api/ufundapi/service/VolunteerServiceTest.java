package com.ufund.api.ufundapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.VolunteerBlock;
import com.ufund.api.ufundapi.persistence.VolunteerBlockDAO;

/**
 * Test the Volunteer Service class
 * 
 * @author Nick DeAngelis ndd7026
 */
@Tag("Service-tier")
public class VolunteerServiceTest {
    private VolunteerService volService;
    private VolunteerBlockDAO mockVolDAO;
    private UserService mockUserServ;

    /**
     * Before each test, create a new volService object and inject a mock
     * volDAO
     */
    @BeforeEach
    public void setupCupboardController() {
        mockVolDAO = mock(VolunteerBlockDAO.class);
        mockUserServ = mock(UserService.class);
        volService = new VolunteerService(mockVolDAO, mockUserServ);
    }

    @Test
    public void testCreateBlock() throws IOException {
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);

        when(mockVolDAO.createBlock(block)).thenReturn(block);

        // Invoke
        VolunteerBlock response = volService.createBlock(block);

        // Analyze
        assertEquals(block, response);
    }

    @Test
    public void testCreateBlockFailed() throws IOException {
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);
        VolunteerBlock blockLowMax = new VolunteerBlock(20241105, 15, 0, null);
        VolunteerBlock blockLowTime = new VolunteerBlock(20241105, -5, 5, null);
        VolunteerBlock blockHighTime = new VolunteerBlock(20241105, 30, 5, null);

        // Start
        when(mockVolDAO.createBlock(block)).thenReturn(null);
        // Invoke
        VolunteerBlock response = volService.createBlock(block);
        // End

        // Start
        when(mockVolDAO.createBlock(blockLowMax)).thenReturn(null);
        // Invoke
        VolunteerBlock responseLowMax = volService.createBlock(blockLowMax);
        // End

        // Start
        when(mockVolDAO.createBlock(blockLowTime)).thenReturn(null);
        // Invoke
        VolunteerBlock responseLowTime = volService.createBlock(blockLowTime);
        // End

        // Start
        when(mockVolDAO.createBlock(blockHighTime)).thenReturn(null);
        // Invoke
        VolunteerBlock responseHighTime = volService.createBlock(blockHighTime);
        // End

        // Analyze
        assertNull(response);
        assertNull(responseLowMax);
        assertNull(responseLowTime);
        assertNull(responseHighTime);
    }
}