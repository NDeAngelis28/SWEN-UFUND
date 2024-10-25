package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Persistence-tier")
public class CupboardFileDAOTest {

    CupboardFileDAO cupboardFileDAO;
    Need[] testNeeds;
    ObjectMapper mockObjectMapper;

    @BeforeEach
    public void setupHeroFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        testNeeds = new Need[3];
        testNeeds[0] = new Need("PetFood", 5, 1, "food", "description");

        testNeeds[1] = new Need("PaperTowels", 10, 4, "toiletry", "description");

        testNeeds[2] = new Need("Jacket", 20, 1, "clothing", "description");

        // When the object mapper is supposed to read from the file
        // the mock object mapper will return the hero array above
        when(mockObjectMapper
                .readValue(new File("doesnt_matter.txt"), Need[].class))
                .thenReturn(testNeeds);
        cupboardFileDAO = new CupboardFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    // Create Test success
    @Test
    public void testCreateNeed() {
        // Setup Variables
        String name = "CatFood";
        int cost = 5;
        int quanity = 1;
        String type = "food";
        Need newNeed = new Need(name, cost, quanity, type, "description");
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(newNeed),
                "Unexpected exception thrown");
        assertNotNull(result);
        assertEquals(result, newNeed);
    }

    // Create Need Test Fail
    @Test
    public void testCreateNeedFail() {
        // Setup Variables
        String name = "PetFood";
        int cost = 5;
        int quanity = 1;
        String type = "food";
        Need newNeed = new Need(name, cost, quanity, type, "description");
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.createNeed(newNeed),
                "Unexpected exception thrown");
        assertNull(result);
    }

    // Delete Need success
    @Test
    public void testDeleteNeed() {
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed("PetFood"),
                "Unexpected exception thrown");

        // Analzye
        assertEquals(result, true);
        assertEquals(cupboardFileDAO.needs.size(), testNeeds.length - 1);

    }

    // Delete need Fail
    @Test
    public void testDeleteNeedFail() {
        boolean result = assertDoesNotThrow(() -> cupboardFileDAO.deleteNeed("CatFood"),
                "Unexpected exception thrown");

        // Analzye
        assertEquals(result, false);
        assertEquals(cupboardFileDAO.needs.size(), testNeeds.length);
    }

    // Update Need success
    @Test
    public void testUpdateNeed() {
        // Setup
        Need need = new Need("PetFood", 5, 1, "food", "description");

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                "Unexpected exception thrown");

        // Analyze
        assertNotNull(result);
        Need actual = cupboardFileDAO.getNeed(need.getName());
        assertEquals(actual, need);

        // Setup
        Need needNone = new Need("Jacket", 49.99, 0, "clothing", "description");

        // Invoke
        assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(needNone), "Unexpected exception thrown");
        boolean falseResult = cupboardFileDAO.needs.containsKey(needNone.getName());

        // Analyze
        assertFalse(falseResult);
    }

    // Update Need Fail
    @Test
    public void testUpdateNeedFail() {
        // Setup
        Need need = new Need("Sweater", 10, 2, "clothing", "description");

        // Invoke
        Need result = assertDoesNotThrow(() -> cupboardFileDAO.updateNeed(need),
                "Unexpected exception thrown");

        // Analyze
        assertNull(result);
    }

    // Save test
    @Test
    public void testSaveException() throws IOException {
        doThrow(new IOException())
                .when(mockObjectMapper)
                .writeValue(any(File.class), any(Need[].class));

        Need need = new Need("Gloves", 10, 2, "clothing", "description");

        assertThrows(IOException.class,
                () -> cupboardFileDAO.createNeed(need),
                "IOException not thrown");
    }

    // Test Find needs
    @Test
    public void testFindNeeds() {
        // Invoke
        Need[] needs = cupboardFileDAO.findNeeds("P");
        ArrayList<Need> needsArray = new ArrayList<>(Arrays.asList(needs));
        Need[] expected = { testNeeds[0], testNeeds[1] };
        ArrayList<Need> expectedArray = new ArrayList<>(Arrays.asList(expected));

        // Analyze
        assertEquals(needs.length, 2);
        assertTrue(expectedArray.containsAll(needsArray) && needsArray.containsAll(expectedArray));

        Need[] needs2 = cupboardFileDAO.findNeeds("");
        ArrayList<Need> needsArray2 = new ArrayList<>(Arrays.asList(needs2));
        ArrayList<Need> expectedArray2 = new ArrayList<>(Arrays.asList(testNeeds));
        assertTrue(expectedArray2.containsAll(needsArray2) && needsArray2.containsAll(expectedArray2));
    }

    // Test getNeeds
    @Test
    public void testGetNeeds() {
        Need[] needs = cupboardFileDAO.getNeeds();
        ArrayList<Need> needsArray = new ArrayList<>(Arrays.asList(needs));
        ArrayList<Need> expectedArray = new ArrayList<>(Arrays.asList(testNeeds));

        // Analyze
        assertTrue(expectedArray.containsAll(needsArray) && needsArray.containsAll(expectedArray));
    }

    // Constructor Test
    @Test
    public void testConstructorException() throws IOException {
        // Setup
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);
        // We want to simulate with a Mock Object Mapper that an
        // exception was raised during JSON object deseerialization
        // into Java objects
        // When the Mock Object Mapper readValue method is called
        // from the HeroFileDAO load method, an IOException is
        // raised
        doThrow(new IOException())
                .when(mockObjectMapper)
                .readValue(new File("doesnt_matter.txt"), Need[].class);

        // Invoke & Analyze
        assertThrows(IOException.class,
                () -> new CupboardFileDAO("doesnt_matter.txt", mockObjectMapper),
                "IOException not thrown");
    }

    // getNeedsTypeArray test
    @Test
    public void testFileNeedsType() throws IOException {
        Need[] needsFood = cupboardFileDAO.findNeedsType("food");
        assertEquals(needsFood.length, 1);

        Need[] needsAll = cupboardFileDAO.findNeedsType("");
        assertEquals(needsAll.length, 3);
    }

    // getNeedsTypeArray fail
    @Test
    public void testFileNeedsTypeFail() throws IOException {
        Need[] needType = cupboardFileDAO.findNeedsType("eeeeee");
        assertEquals(needType.length, 0);
    }
}
