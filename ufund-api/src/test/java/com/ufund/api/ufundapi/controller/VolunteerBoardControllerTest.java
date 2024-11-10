package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import com.ufund.api.ufundapi.service.VolunteerService;
import com.ufund.api.ufundapi.model.VolunteerBlock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Test the Volunteer Board Controller class
 * 
 * @author Nick DeAngelis
 */
@Tag("Controller-tier")
public class VolunteerBoardControllerTest {
    private VolunteerBoardController VolBoardController;
    private VolunteerService mockVolService;

    /**
     * Before each test, create a new BoardController object and inject
     * a mock Volunteer Service
     */
    @BeforeEach
    public void setupVolunteerBoardController() {
        mockVolService = mock(VolunteerService.class);
        VolBoardController = new VolunteerBoardController(mockVolService);
    }

    @Test
    public void testCreateBlock() throws IOException { // createNeed may throw IOException
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);
        // when createBlock is called, return true simulating successful
        // creation and save
        when(mockVolService.createBlock(block)).thenReturn(block);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.createBlock(block);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(block, response.getBody());
    }

    @Test
    public void testCreateBlockFailed() throws IOException { // createNeed may throw IOException
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);
        // when createBlock is called, return false simulating failed
        // creation and save
        when(mockVolService.createBlock(block)).thenReturn(null);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.createBlock(block);

        // Analyze
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testCreateBlockHandleException() throws IOException { // createNeed may throw IOException
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);

        // When createBlock is called on the Mock Vol Service, throw an IOException
        doThrow(new IOException()).when(mockVolService).createBlock(block);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.createBlock(block);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testRemoveVolunteer() throws IOException {
        // Setup
        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);
        when(mockVolService.removeVolunteerSignUp(timedate)).thenReturn(true);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.removeVolunteerSignUp(timestr);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testRemoveVolunteerFailed() throws IOException {
        // Setup
        String timefake = "2024201204sad";

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.removeVolunteerSignUp(timefake);

        // Analyze
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);
        when(mockVolService.removeVolunteerSignUp(timedate)).thenReturn(false);
        ResponseEntity<VolunteerBlock> response2 = VolBoardController.removeVolunteerSignUp(timestr);
        assertEquals(HttpStatus.BAD_REQUEST, response2.getStatusCode());
    }

    @Test
    public void testRemoveVolunteerHandleException() throws IOException {
        // Setup
        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);

        doThrow(new IOException()).when(mockVolService).removeVolunteerSignUp(timedate);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.removeVolunteerSignUp(timestr);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testUpdateVolunteerBlock() throws IOException {
        // Setup
        String[] signedUp = { "Travis", "bill", "carl" };
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, signedUp);

        when(mockVolService.updateVolunteerBlock(block)).thenReturn(block);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.updateVolunteerBlock(block);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(block, response.getBody());
    }

    @Test
    public void testUpdateVolunteerBlockFailed() throws IOException { // createNeed may throw IOException
        // Setup
        String[] signedUp = { "Travis", "bill", "carl" };
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, signedUp);

        when(mockVolService.updateVolunteerBlock(block)).thenReturn(null);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.updateVolunteerBlock(block);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testUpdateVolunteerBlockHandleException() throws IOException { // createNeed may throw IOException
        // Setup
        VolunteerBlock block = new VolunteerBlock(20241105, 15, 5, null);

        // When createBlock is called on the Mock Vol Service, throw an IOException
        doThrow(new IOException()).when(mockVolService).updateVolunteerBlock(block);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.updateVolunteerBlock(block);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testAddVolunteer() throws IOException {
        // Setup
        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);
        when(mockVolService.volunteerSignUp(timedate)).thenReturn(true);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.volunteerSignUp(timestr);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddVolunteerFailed() throws IOException {
        // Setup
        String timefake = "2024201204sad";

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.volunteerSignUp(timefake);

        // Analyze
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);
        when(mockVolService.volunteerSignUp(timedate)).thenReturn(false);
        ResponseEntity<VolunteerBlock> response2 = VolBoardController.volunteerSignUp(timestr);
        assertEquals(HttpStatus.BAD_REQUEST, response2.getStatusCode());
    }

    @Test
    public void testAddVolunteerHandleException() throws IOException {
        // Setup
        String timestr = "2024201204";
        int timedate = Integer.parseInt(timestr);

        doThrow(new IOException()).when(mockVolService).volunteerSignUp(timedate);

        // Invoke
        ResponseEntity<VolunteerBlock> response = VolBoardController.volunteerSignUp(timestr);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

}
