package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the VolunteerBlock Model class
 * 
 * @author Nick DeAngelis ndd7026
 */
@Tag("Model-tier")
public class VolunteerBlockTest {
    // test creatation
    @Test
    public void testCreate() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = new String[maxVols];

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        assertEquals(date, newVolunteerBlock.getDate());
        assertEquals(startTime, newVolunteerBlock.getStartTime());
        assertEquals(maxVols, newVolunteerBlock.getMaxVols());
        assertEquals(signedUp, newVolunteerBlock.getSignedUp());
    }

    // test set date
    @Test
    public void testDate() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = null;

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        int newDate = 20251108;
        newVolunteerBlock.setDate(newDate);

        assertEquals(newDate, newVolunteerBlock.getDate());
    }

    // test set startTime
    @Test
    public void testTime() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = null;

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        int newTime = 4;

        newVolunteerBlock.setStartTime(newTime);

        assertEquals(newTime, newVolunteerBlock.getStartTime());
    }

    // test maxVols
    @Test
    public void testMaxVols() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = null;

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        int newMaxVols = 2;

        newVolunteerBlock.setMaxVols(newMaxVols);

        assertEquals(newMaxVols, newVolunteerBlock.getMaxVols());
    }

    // test get signedUp
    @Test
    public void testSignedUp() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;

        // Initialize the signedUp array
        String[] signedUp = new String[maxVols];
        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        // add newUser
        signedUp[0] = "TesterMan";

        // Update
        newVolunteerBlock.setSignedUp(signedUp);

        // Check if the newUser has been added to the signedUp array in VolunteerBlock
        assertTrue(Arrays.asList(newVolunteerBlock.getSignedUp()).contains("TesterMan"));
    }

    // test to string
    @Test
    public void testToString() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = new String[2];

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
        String expected = String.format(VolunteerBlock.STRING_FORMAT, date, startTime, maxVols,
                Arrays.toString(signedUp));

        assertEquals(expected, newVolunteerBlock.toString());
    }

    @Test
    public void testEquals() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = new String[maxVols]; // Initialize as an empty array of appropriate size

        String[] diffSignedUp = { "Hey", "USer 2" };
        // Create VolunteerBlock instances for testing equality and differences
        VolunteerBlock block1 = new VolunteerBlock(date, startTime, maxVols, signedUp);
        VolunteerBlock block2 = new VolunteerBlock(date, startTime, maxVols, signedUp);
        VolunteerBlock blockDifferentDate = new VolunteerBlock(20241106, startTime, maxVols, signedUp);
        VolunteerBlock blockDifferentStartTime = new VolunteerBlock(date, 16, maxVols, signedUp);
        VolunteerBlock blockDifferentMaxVols = new VolunteerBlock(date, startTime, 10, signedUp);
        VolunteerBlock blockDifferentVolunteers = new VolunteerBlock(date, startTime, maxVols, diffSignedUp);

        // Testing equality and inequality
        assertFalse(block1.equals(null)); // Check against null
        assertFalse(block1.equals(Integer.valueOf(0))); // Check against a different type
        assertTrue(block1.equals(block2)); // Same attributes
        assertFalse(block1.equals(blockDifferentDate)); // Different date
        assertFalse(block1.equals(blockDifferentStartTime)); // Different start time
        assertFalse(block1.equals(blockDifferentMaxVols)); // Different max volunteers
        assertFalse(block1.equals(blockDifferentVolunteers)); // Different volunteers
    }

    @Test
    public void testRemoveVolunteer() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = { "bill", "cliff", "travis" };

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        newVolunteerBlock.removeVolunteerSignUp("travis");
    }

    @Test
    public void testAddVolunteer() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = { "bill", "cliff" };

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        newVolunteerBlock.volunteerSignUp("travis");
    }
}
