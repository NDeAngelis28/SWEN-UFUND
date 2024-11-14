package com.ufund.api.ufundapi.service;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.User;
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

    @Test
    public void testRemoveVolunteerSignUp() throws IOException {
        // Setup
        int blocktime = 2024124020;
        User user = new User("Travis", new HashMap<String, Integer>());
        when(mockUserServ.getUser()).thenReturn(user);

        when(mockVolDAO.removeVolunteerSignUp(blocktime, user.getUsername())).thenReturn(true);

        // Invoke
        boolean response = volService.removeVolunteerSignUp(blocktime);

        // Analyze
        assertTrue(response);
    }

    @Test
    public void testRemoveVolunteerSignUpFail() throws IOException {
        // Setup
        int blocktime = 2024124020;
        User user = new User("Travis", new HashMap<String, Integer>());

        when(mockUserServ.getUser()).thenReturn(null);

        when(mockVolDAO.removeVolunteerSignUp(blocktime, user.getUsername())).thenReturn(false);

        // Invoke
        boolean response = volService.removeVolunteerSignUp(blocktime);

        // Analyze
        assertFalse(response);

        when(mockUserServ.getUser()).thenReturn(user);
        boolean response2 = volService.removeVolunteerSignUp(blocktime);
        assertFalse(response2);

    }

    @Test
    public void testUpdateVolunteerBlock() throws IOException {
        // Setup
        String[] signed = { "trav", "bill" };
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, signed);
        when(mockVolDAO.updateVolunteerBlock(block)).thenReturn(block);

        // Invoke
        VolunteerBlock response = volService.updateVolunteerBlock(block);

        // Analyze
        assertEquals(block, response);
    }

    @Test
    public void testUpdateVolunteerBlockFail() throws IOException {
        // Setup
        String[] signed = { "trav", "bill" };
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, signed);
        when(mockVolDAO.updateVolunteerBlock(block)).thenReturn(null);

        // Invoke
        VolunteerBlock response = volService.updateVolunteerBlock(block);

        // Analyze
        assertNull(response);
    }

    @Test
    public void testVolunteerSignUp() throws IOException {
        // Setup
        int blocktime = 2024124020;
        User user = new User("Nick", new HashMap<String, Integer>());
        when(mockUserServ.getUser()).thenReturn(user);

        when(mockVolDAO.volunteerSignUp(blocktime, user.getUsername())).thenReturn(true);

        // Invoke
        boolean response = volService.volunteerSignUp(blocktime);

        // Analyze
        assertTrue(response);
    }

    @Test
    public void testVolunteerSignUpFail() throws IOException {
        // Setup
        int blocktime = 2024124020;
        User user = new User("Nick", new HashMap<String, Integer>());

        when(mockUserServ.getUser()).thenReturn(null);

        when(mockVolDAO.volunteerSignUp(blocktime, user.getUsername())).thenReturn(false);

        // Invoke
        boolean response = volService.volunteerSignUp(blocktime);

        // Analyze
        assertFalse(response);

        when(mockUserServ.getUser()).thenReturn(user);
        boolean response2 = volService.removeVolunteerSignUp(blocktime);
        assertFalse(response2);
    }

    @Test
    public void testGetVolunteersFromBlock() throws IOException {
        // Setup
        String[] signed = { "trav", "bill" };
        int timekey = 2024101902;
        when(mockVolDAO.getVolunteersFromBlock(timekey)).thenReturn(signed);

        // Invoke
        String[] response = volService.getVolunteersFromBlock(timekey);

        // Analyze
        assertArrayEquals(signed, response);

        when(mockVolDAO.getVolunteersFromBlock(timekey)).thenReturn(null);

        // Invoke
        String[] response2 = volService.getVolunteersFromBlock(timekey);

        // Analyze
        assertNull(response2);
    }

    @Test
    public void testGetAllVolunteerBlocks() throws IOException {
        VolunteerBlock[] blocks = new VolunteerBlock[2];
        blocks[0] = new VolunteerBlock(20241019, 5, 2, new String[0]);
        blocks[1] = new VolunteerBlock(20241022, 15, 9, new String[0]);
        when(mockVolDAO.getAllVolunteerBlocks()).thenReturn(blocks);

        // Invoke
        VolunteerBlock[] response = volService.getAllVolunteerBlocks();

        // Analyze
        assertArrayEquals(blocks, response);
    }

    @Test
    public void testGetUserBlocks() throws IOException {
        VolunteerBlock[] blocks = new VolunteerBlock[2];
        blocks[0] = new VolunteerBlock(20241019, 5, 2, new String[] { "travis" });
        blocks[1] = new VolunteerBlock(20241022, 15, 9, new String[] { "bill", "travis" });
        when(mockUserServ.getUser()).thenReturn(new User("travis", new HashMap<String, Integer>()));
        when(mockVolDAO.getUserBlocks("travis")).thenReturn(blocks);

        VolunteerBlock[] res = volService.getUserBlocks();
        assertArrayEquals(blocks, res);
    }

    @Test
    public void testGetUserBlocksFails() throws IOException {
        VolunteerBlock[] blocks = new VolunteerBlock[2];
        blocks[0] = new VolunteerBlock(20241019, 5, 2, new String[] { "travis" });
        blocks[1] = new VolunteerBlock(20241022, 15, 9, new String[] { "bill", "travis" });
        when(mockUserServ.getUser()).thenReturn(null);
        when(mockVolDAO.getUserBlocks("travis")).thenReturn(blocks);

        VolunteerBlock[] res = volService.getUserBlocks();
        assertNull(res);
    }

    @Test
    public void testDelete() throws IOException {
        int blockid = 20241019;
        when(mockVolDAO.delete(blockid)).thenReturn(true);
        boolean res = volService.delete(blockid);
        assertTrue(res);
    }
}