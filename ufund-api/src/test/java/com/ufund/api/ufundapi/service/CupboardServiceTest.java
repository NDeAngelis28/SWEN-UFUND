package com.ufund.api.ufundapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.CupboardDAO;

/**
 * Test the Cupboard Service class
 * 
 * @author Travis Brown
 */
@Tag("Service-tier")
public class CupboardServiceTest {
    private CupboardService cupboardService;
    private CupboardDAO mockCupboardDAO;

    /**
     * Before each test, create a new CupboardService object and inject a mock
     * CupboardDAO
     */
    @BeforeEach
    public void setupCupboardController() {
        mockCupboardDAO = mock(CupboardDAO.class);
        cupboardService = new CupboardService(mockCupboardDAO);
    }

    @Test
    public void testCreateNeed() throws IOException {
        // Setup
        Need need = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");

        when(mockCupboardDAO.createNeed(need)).thenReturn(need);

        // Invoke
        Need response = cupboardService.createNeed(need);

        // Analyze
        assertEquals(need, response);
    }

    @Test
    public void testCreateNeedFailed() throws IOException {
        // Setup
        Need need = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");

        when(mockCupboardDAO.createNeed(need)).thenReturn(null);

        // Invoke
        Need response = cupboardService.createNeed(need);

        // Analyze
        assertEquals(null, response);
    }

    @Test
    public void testUpdateNeed() throws IOException {
        // Setup
        Need need = new Need("Soup", 10.99, 2, "Food", "Tomato's and garlic");

        when(mockCupboardDAO.updateNeed(need)).thenReturn(need);
        need.setQuantity(100);

        // Invoke
        Need response = cupboardService.updateNeed(need);

        // Analyze
        assertEquals(100, response.getQuantity());
        assertEquals(need, response);
    }

    @Test
    public void testUpdateNeedFailed() throws IOException {
        // Setup
        Need need = new Need("Soup", 10.99, 2, "Food", "Tomato's and garlic");

        when(mockCupboardDAO.updateNeed(need)).thenReturn(null);

        // Invoke
        Need response = cupboardService.updateNeed(need);

        // Analyze
        assertEquals(response, null);
    }

    @Test
    public void testSearchCupboard() throws IOException {
        // Setup
        String searchString = "ran";
        Need[] needs = new Need[2];
        needs[0] = new Need("Oranges", 2.99, 0, "Food", "Small and orange");
        needs[1] = new Need("Orangatan", 20.20, 1, "Animal", "Big and orange");

        when(mockCupboardDAO.findNeeds(searchString)).thenReturn(needs);

        // Invoke
        Need[] response = cupboardService.findNeeds(searchString);

        // Analyze
        assertEquals(response, needs);
    }

    @Test
    public void testSearchCupboardEmpty() throws IOException {
        // Setup
        String searchString = "ran";
        Need[] expected = new Need[0];

        when(mockCupboardDAO.findNeeds(searchString)).thenReturn(expected);

        // Invoke
        Need[] response = cupboardService.findNeeds(searchString);

        // Analyze
        assertEquals(response, expected);
    }

    @Test
    public void testDeleteNeed() throws IOException {
        // Setup
        String needName = "Italian Ice";

        when(mockCupboardDAO.deleteNeed(needName)).thenReturn(true);

        // Invoke
        boolean response = cupboardService.deleteNeed(needName);

        // Analyze
        assertEquals(response, true);
    }

    @Test
    public void testDeleteHeroNotFound() throws IOException {
        // Setup
        String needName = "Italian Ice";

        when(mockCupboardDAO.deleteNeed(needName)).thenReturn(false);

        // Invoke
        boolean response = cupboardService.deleteNeed(needName);

        // Analyze
        assertEquals(response, false);
    }

    @Test
    public void testGetNeed() throws IOException {
        // Setup
        Need need = new Need("Cannoli", 2.22, 4, "Dessert", "Tasty goodness");

        when(mockCupboardDAO.getNeed(need.getName())).thenReturn(need);

        // Invoke
        Need response = cupboardService.getNeed(need.getName());

        // Analyze
        assertEquals(need, response);
    }

    @Test
    public void testGetNeedNotFound() throws Exception {
        // Setup
        String needName = "Garlic";

        when(mockCupboardDAO.getNeed(needName)).thenReturn(null);

        // Invoke
        Need response = cupboardService.getNeed(needName);

        // Analyze
        assertEquals(response, null);
    }

    @Test
    public void testGetNeeds() throws IOException {
        // Setup
        Need[] needs = new Need[2];
        needs[0] = new Need("Oranges", 2.99, 0, "Food", "small and orange");
        needs[1] = new Need("Orangatan", 20.20, 1, "Animal", "Big and orange");

        when(mockCupboardDAO.getNeeds()).thenReturn(needs);

        // Invoke
        Need[] response = cupboardService.getNeeds();

        // Analyze
        assertEquals(response, needs);
    }

    @Test
    public void testGetNeedsEmpty() throws IOException {
        // Setup
        Need[] expected = new Need[0];

        when(mockCupboardDAO.getNeeds()).thenReturn(expected);

        // Invoke
        Need[] response = cupboardService.getNeeds();

        // Analyze
        assertEquals(response, expected);
    }

    @Test
    public void testSearchType() throws IOException {
        // Setup
        String searchString = "Foo";
        Need[] needs = new Need[2];
        needs[0] = new Need("Orange", 2.99, 10, "Food", "fruit");
        needs[1] = new Need("Apple", 20.20, 1, "Food", "fruit");

        when(mockCupboardDAO.findNeedsType(searchString)).thenReturn(needs);

        // Invoke
        Need[] response = cupboardService.findNeedsType(searchString);

        // Analyze
        assertEquals(response, needs);
    }

    @Test
    public void testSearchTypeEmpty() throws IOException {
        // Setup
        String searchString = "an";
        Need[] expected = new Need[0];

        when(mockCupboardDAO.findNeedsType(searchString)).thenReturn(expected);

        // Invoke
        Need[] response = cupboardService.findNeedsType(searchString);

        // Analyze
        assertEquals(response, expected);
    }
}
