package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import com.ufund.api.ufundapi.service.CupboardService;
import com.ufund.api.ufundapi.model.Need;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Test the Cupboard Controller class
 * 
 * @author Nick DeAngelis
 * @author Travis Brown (tmb5932)
 */
@Tag("Controller-tier")
class CupboardControllerTest {
    private CupboardController cupboardController;
    private CupboardService mockCupboardService;

    /**
     * Before each test, create a new CupboardController object and inject
     * a mock Cupboard Service
     */
    @BeforeEach
    void setupCupboardController() {
        mockCupboardService = mock(CupboardService.class);
        cupboardController = new CupboardController(mockCupboardService);
    }

    @Test
    void testGetNeed() throws IOException { // getNeed may throw IOException
        // Setup
        Need need = new Need("Soup", 5, 12, "Food", "Hot and Steamy");
        // When the same id is passed in, our mock Cupboard Service will return the Need
        // object
        when(mockCupboardService.getNeed(need.getName())).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(need.getName());

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

    @Test
    void testGetNeedNotFound() throws Exception { // createNeed may throw IOException
        // Setup
        String needName = "Bread";
        // When the same id is passed in, our mock Cupboard Service will return null,
        // simulating
        // no Need found
        when(mockCupboardService.getNeed(needName)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(needName);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testGetNeedHandleException() throws Exception { // createNeed may throw IOException
        // Setup
        String needName = "Bread";
        // When getNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).getNeed(needName);

        // Invoke
        ResponseEntity<Need> response = cupboardController.getNeed(needName);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testCreateNeed() throws IOException { // createNeed may throw IOException
        // Setup
        Need need = new Need("Pillow", 20, 1, "Bedding", "a nice soft one");
        // when createNeed is called, return true simulating successful
        // creation and save
        when(mockCupboardService.createNeed(need)).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

    @Test
    void testCreateNeedFailed() throws IOException { // createNeed may throw IOException
        // Setup
        Need need = new Need("Pillow", 15, 2, "Bedding", "a nice hard one");
        // when createNeed is called, return false simulating failed
        // creation and save
        when(mockCupboardService.createNeed(need)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    void testCreateNeedHandleException() throws IOException { // createNeed may throw IOException
        // Setup
        Need need = new Need("Blanket", 1, 2, "Bedding", "soft");

        // When createNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).createNeed(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.createNeed(need);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testUpdateNeed() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need("Pillow", 20, 1, "Bedding", "a nice soft one");
        // when updateNeed is called, return true simulating successful
        // update and save
        when(mockCupboardService.updateNeed(need)).thenReturn(need);
        cupboardController.updateNeed(need);
        need.setCost(2.99);

        // Invoke
        ResponseEntity<Need> response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

    @Test
    void testUpdateNeedFailed() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need("Sheets", 1, 2, "Bedding", "white");
        // when updateNeed is called, return true simulating successful
        // update and save
        when(mockCupboardService.updateNeed(need)).thenReturn(null);

        // Invoke
        ResponseEntity<Need> response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testUpdateNeedHandleException() throws IOException { // updateNeed may throw IOException
        // Setup
        Need need = new Need("Sheets", 1, 2, "Bedding", "white");
        // When updateNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).updateNeed(need);

        // Invoke
        ResponseEntity<Need> response = cupboardController.updateNeed(need);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testGetNeeds() throws IOException { // getNeeds may throw IOException
        // Setup
        Need[] needs = new Need[2];
        needs[0] = new Need("Sheets", 1, 2, "Bedding", "white");
        needs[1] = new Need("Shoup", 5, 12, "Food", "Hot and Steamy");
        // When getNeeds is called return the needs created above
        when(mockCupboardService.getNeeds()).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.getNeeds();

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    void testGetNeedsHandleException() throws IOException { // getNeeds may throw IOException
        // Setup
        // When getNeeds is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).getNeeds();

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.getNeeds();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testSearchNeeds() throws IOException { // findNeeds may throw IOException
        // Setup
        String searchString = "Sh";
        Need[] needs = new Need[2];
        needs[0] = new Need("Sheets", 1, 2, "Bedding", "white");
        needs[1] = new Need("Shoup", 5, 12, "Food", "Hot and Steamy");
        // When findNeeds is called with the search string, return the two
        /// needs above
        when(mockCupboardService.findNeeds(searchString)).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    void testSearchNeedsHandleException() throws IOException { // findNeeds may throw IOException
        // Setup
        String searchString = "an";
        // When createNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).findNeeds(searchString);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testDeleteNeed() throws IOException { // deleteNeed may throw IOException
        // Setup
        String needName = "Sheets";
        // when deleteNeed is called return true, simulating successful deletion
        when(mockCupboardService.deleteNeed(needName)).thenReturn(true);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needName);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testDeleteNeedNotFound() throws IOException { // deleteNeed may throw IOException
        // Setup
        String needName = "Test";
        // when deleteNeed is called return false, simulating failed deletion
        when(mockCupboardService.deleteNeed(needName)).thenReturn(false);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needName);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testDeleteNeedHandleException() throws IOException { // deleteNeed may throw IOException
        // Setup
        String needName = "Test";
        // When deleteNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).deleteNeed(needName);

        // Invoke
        ResponseEntity<Need> response = cupboardController.deleteNeed(needName);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testSearchNeedsByType() throws IOException { // findNeeds may throw IOException
        // Setup
        String searchString = "Bed";
        Need[] needs = new Need[2];
        needs[0] = new Need("Sheets", 1, 2, "Bedding", "white");
        needs[1] = new Need("Shoup", 5, 12, "Bedding", "Hot and Steamy");
        // When findNeeds is called with the search string, return the two
        /// needs above
        when(mockCupboardService.findNeedsType(searchString)).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchByType(searchString);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(needs, response.getBody());
    }

    @Test
    void testSearchNeedsByTypeHandleException() throws IOException { // findNeeds may throw IOException
        // Setup
        String searchString = "Bed";
        // When createNeed is called on the Mock Cupboard Service, throw an IOException
        doThrow(new IOException()).when(mockCupboardService).findNeedsType(searchString);

        // Invoke
        ResponseEntity<Need[]> response = cupboardController.searchByType(searchString);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}