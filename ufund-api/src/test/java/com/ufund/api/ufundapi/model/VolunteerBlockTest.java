package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
class VolunteerBlockTest {
    // test creatation
    @Test
    void testCreate() {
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
    void testDate() {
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
    void testTime() {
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
    void testMaxVols() {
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
    void testSignedUp() {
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
    void testToString() {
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
    void testEquals() {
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
        VolunteerBlock nullBlock = null;

        // Testing equality and inequality
        assertNotNull(block1);
        assertNotEquals(block1, Integer.valueOf(0));
        assertEquals(block1, block2);
        assertNotEquals(block1, blockDifferentDate);
        assertNotEquals(block1, blockDifferentStartTime);
        assertNotEquals(block1, blockDifferentVolunteers);
        assertNotEquals(block1, blockDifferentMaxVols);
        assertNotEquals(block1, nullBlock);
    }

    @Test
    void testRemoveVolunteer() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = { "bill", "cliff", "travis" };

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
        assertTrue(newVolunteerBlock.isSignedUp("travis"));

        newVolunteerBlock.removeVolunteerSignUp("travis");
        assertFalse(newVolunteerBlock.isSignedUp("travis"));
    }

    @Test
    void testAddVolunteer() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp = { "bill", "cliff" };

        VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

        newVolunteerBlock.volunteerSignUp("travis");
        assertTrue(newVolunteerBlock.isSignedUp("travis") && newVolunteerBlock.isSignedUp("bill")
                && newVolunteerBlock.isSignedUp("cliff"));
    }

    @Test
    void testHashCode() {
        int date = 20241105;
        int startTime = 15;
        int maxVols = 5;
        String[] signedUp1 = { "user1", "user2" };
        String[] signedUp2 = { "user1", "user2" };
        String[] differentSignedUp = { "user3", "user4" };

        VolunteerBlock block1 = new VolunteerBlock(date, startTime, maxVols, signedUp1);
        VolunteerBlock block2 = new VolunteerBlock(date, startTime, maxVols, signedUp2);
        VolunteerBlock blockDifferentDate = new VolunteerBlock(20241106, startTime, maxVols, signedUp1);
        VolunteerBlock blockDifferentStartTime = new VolunteerBlock(date, 16, maxVols, signedUp1);
        VolunteerBlock blockDifferentMaxVols = new VolunteerBlock(date, startTime, 10, signedUp1);
        VolunteerBlock blockDifferentSignedUp = new VolunteerBlock(date, startTime, maxVols, differentSignedUp);

        assertEquals(block1.hashCode(), block2.hashCode());
        assertNotEquals(block1.hashCode(), blockDifferentDate.hashCode());
        assertNotEquals(block1.hashCode(), blockDifferentStartTime.hashCode());
        assertNotEquals(block1.hashCode(), blockDifferentMaxVols.hashCode());
        assertNotEquals(block1.hashCode(), blockDifferentSignedUp.hashCode());
    }
}
