package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.VolunteerBlock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("Persistence-tier")
public class VolunteerBlockFileDAOTest {

    VolunteerBlockFileDAO volFileDAO;
    VolunteerBlock[] testBlocks;
    ObjectMapper mockObjectMapper;

    @BeforeEach
    public void setupVolunteerBlockFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        
        // Initialize test blocks with date, startTime, maxVols, signedUp array, and description
        testBlocks = new VolunteerBlock[3];
        testBlocks[0] = new VolunteerBlock(20241105, 15, 5, new User[5]);
        testBlocks[1] = new VolunteerBlock(20241106, 10, 4, new User[4]);
        testBlocks[2] = new VolunteerBlock(20241107, 20, 2, new User[2]);

        // Set up the mock to return test blocks when reading from file
        when(mockObjectMapper.readValue(new File("doesnt_matter.txt"), VolunteerBlock[].class))
                .thenReturn(testBlocks);
        
        volFileDAO = new VolunteerBlockFileDAO("doesnt_matter.txt", mockObjectMapper);
    }

    // Test for successful creation of a VolunteerBlock
    @Test
    public void testCreateVolunteerBlock() {
        // Set up a new VolunteerBlock
        int date = 20241108;
        int startTime = 12;
        int maxVols = 3;
        User[] signedUp = new User[maxVols];

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
        
        VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.createBlock(newVolunteerBlock),
                "Unexpected exception thrown");
        
        assertNotNull(result);
        assertEquals(result, newVolunteerBlock);
    }

    // Test for failure when creating a VolunteerBlock with a duplicate event
    @Test
    public void testCreateVolunteerBlockFail() {
        // Create a block identical to an existing one to simulate failure (duplicate event)
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        User[] signedUp = new User[maxVols];

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
        
        VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.createBlock(newVolunteerBlock),
                "Unexpected exception thrown");
        
        assertNull(result);  // Expecting null as the event already exists
    }
}
