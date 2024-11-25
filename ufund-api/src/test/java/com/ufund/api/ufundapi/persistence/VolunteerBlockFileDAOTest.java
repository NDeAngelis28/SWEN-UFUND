package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.VolunteerBlock;

@Tag("Persistence-tier")
public class VolunteerBlockFileDAOTest {

        VolunteerBlockFileDAO volFileDAO;
        VolunteerBlock[] testBlocks;
        ObjectMapper mockObjectMapper;

        @BeforeEach
        public void setupVolunteerBlockFileDAO() throws IOException {
                mockObjectMapper = mock(ObjectMapper.class);

                // Initialize test blocks with date, startTime, maxVols, signedUp array, and
                // description
                testBlocks = new VolunteerBlock[3];
                testBlocks[0] = new VolunteerBlock(20241105, 15, 5, new String[] { "bill", "travis" });
                testBlocks[1] = new VolunteerBlock(20241106, 10, 4, new String[] { "john" });
                testBlocks[2] = new VolunteerBlock(20241107, 20, 2, new String[0]);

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
                String[] signedUp = new String[maxVols];

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

                VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.createBlock(newVolunteerBlock),
                                "Unexpected exception thrown");

                assertNotNull(result);
                assertEquals(result, newVolunteerBlock);
        }

        // Test for failure when creating a VolunteerBlock with a duplicate event
        @Test
        public void testCreateVolunteerBlockFail() {
                // Create a block identical to an existing one to simulate failure (duplicate
                // event)
                int date = 20241105;
                int startTime = 15;
                int maxVols = 5;
                String[] signedUp = new String[maxVols];

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

                VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.createBlock(newVolunteerBlock),
                                "Unexpected exception thrown");

                assertNull(result); // Expecting null as the event already exists
        }

        // Test for successful removal of a volunteer
        @Test
        public void testRemoveVolunteerSignUp() {
                User user = new User("Travis", new HashMap<String, Integer>());

                int date = 20241108;
                int startTime = 12;
                int maxVols = 3;
                String[] signedUp = new String[1];
                signedUp[0] = user.getUsername();

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);
                assertTrue(new VolunteerBlock(date, startTime, maxVols, signedUp).isSignedUp(user.getUsername()));
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                boolean result = assertDoesNotThrow(
                                () -> volFileDAO.removeVolunteerSignUp(date * 100 + startTime, user.getUsername()),
                                "Unexpected exception thrown");

                assertTrue(result);
                assertFalse(volFileDAO.blocksMap.get(date * 100 + startTime).isSignedUp(user.getUsername()));
        }

        // Test for failure when removing a volunteer
        @Test
        public void testRemoveVolunteerSignUpFail() {
                User user = new User("Travis", new HashMap<String, Integer>());

                int date = 20241108;
                int startTime = 12;
                int maxVols = 3;
                String[] signedUp = { "bill", "cliff" };

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);

                assertFalse(new VolunteerBlock(date, startTime, maxVols, signedUp).isSignedUp(user.getUsername()));
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                boolean result = assertDoesNotThrow(
                                () -> volFileDAO.removeVolunteerSignUp(date * 100 + startTime, user.getUsername()),
                                "Unexpected exception thrown");

                assertFalse(result);

                boolean result2 = assertDoesNotThrow(
                                () -> volFileDAO.removeVolunteerSignUp(date * 100 + startTime + 50, user.getUsername()),
                                "Unexpected exception thrown");

                assertFalse(result2);
        }

        @Test
        public void testUpdateVolunteerBlock() {
                int date = 20241105;
                int startTime = 15;
                int maxVols = 2;
                String[] signedUp = new String[maxVols];

                VolunteerBlock volBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);

                assertTrue(volFileDAO.blocksMap.containsKey(date * 100 + startTime));
                assertNotEquals(volFileDAO.blocksMap.get(date * 100 + startTime), volBlock);
                VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.updateVolunteerBlock(volBlock),
                                "Unexpected exception thrown");

                assertNotNull(result);
                assertEquals(volBlock, result);
                assertEquals(volFileDAO.blocksMap.get(date * 100 + startTime), volBlock);
        }

        @Test
        public void testUpdateVolunteerBlockFail() {
                int date = 20241105;
                int startTime = 15;
                int maxVols = 5;
                String[] signedUp = new String[0];

                VolunteerBlock volBlock = new VolunteerBlock(date + 10, startTime + 2, maxVols, signedUp);
                VolunteerBlock volBlockNullSigned = new VolunteerBlock(20022012, 02, maxVols, null);

                String[] signedUp2 = { "Bill", "travis", "steve" };
                VolunteerBlock volBlockGoodVols = new VolunteerBlock(20022012, 10, 6, signedUp2);
                VolunteerBlock volBlockLowMaxVols = new VolunteerBlock(20022012, 10, 2, null);

                volFileDAO.blocksMap.put(2002201202, volBlockNullSigned);
                volFileDAO.blocksMap.put(2002201210, volBlockGoodVols);

                assertArrayEquals(signedUp2, volFileDAO.blocksMap.get(2002201210).getSignedUp());
                VolunteerBlock result = assertDoesNotThrow(() -> volFileDAO.updateVolunteerBlock(volBlock),
                                "Unexpected exception thrown");
                VolunteerBlock result2 = assertDoesNotThrow(() -> volFileDAO.updateVolunteerBlock(volBlockNullSigned),
                                "Unexpected exception thrown");
                VolunteerBlock result3 = assertDoesNotThrow(() -> volFileDAO.updateVolunteerBlock(volBlockLowMaxVols),
                                "Unexpected exception thrown");

                String[] str = { "Bill", "travis" };
                assertNull(result);
                assertEquals(volBlockNullSigned, result2);
                assertEquals(volBlockLowMaxVols, result3);
                assertArrayEquals(str, result3.getSignedUp());
        }

        // Test for successful addition of a volunteer
        @Test
        public void testVolunteerSignUp() {
                User user = new User("Nick", new HashMap<String, Integer>());

                int date = 20241108;
                int startTime = 12;
                int maxVols = 3;
                String[] signedUp = new String[0];

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);
                assertFalse(new VolunteerBlock(date, startTime, maxVols, signedUp).isSignedUp(user.getUsername()));
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                boolean result = assertDoesNotThrow(
                                () -> volFileDAO.volunteerSignUp(date * 100 + startTime, user.getUsername()),
                                "Unexpected exception thrown");

                assertTrue(result);
                assertTrue(volFileDAO.blocksMap.get(date * 100 + startTime).isSignedUp(user.getUsername()));
        }

        // Test for failure when adding a volunteer
        @Test
        public void testVolunteerSignUpFail() {
                User user = new User("Nick", new HashMap<String, Integer>());

                int date = 20241108;
                int startTime = 12;
                int maxVols = 2;
                String[] signedUp = { "bill", "cliff" };

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);

                assertFalse(new VolunteerBlock(date, startTime, maxVols, signedUp).isSignedUp(user.getUsername()));
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                boolean result = assertDoesNotThrow(
                                () -> volFileDAO.volunteerSignUp(date * 100 + startTime, user.getUsername()),
                                "Unexpected exception thrown");

                assertFalse(result);

                boolean result2 = assertDoesNotThrow(
                                () -> volFileDAO.volunteerSignUp(date * 100 + startTime + 50, user.getUsername()),
                                "Unexpected exception thrown");

                assertFalse(result2);

                signedUp[1] = "Nick";

                VolunteerBlock newVolunteerBlock2 = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock2);

                assertTrue(new VolunteerBlock(date, startTime, maxVols, signedUp).isSignedUp(user.getUsername()));
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock2));

                boolean result3 = assertDoesNotThrow(
                                () -> volFileDAO.volunteerSignUp(date * 100 + startTime, user.getUsername()),
                                "Unexpected exception thrown");

                assertFalse(result3);
        }

        @Test
        public void testGetAllVolunteerBlocks() {
                VolunteerBlock[] result = volFileDAO.getAllVolunteerBlocks();

                assertTrue(Arrays.asList(testBlocks).containsAll(Arrays.asList(result))
                                && Arrays.asList(result).containsAll(Arrays.asList(testBlocks)));
        }

        @Test
        public void testGetVolunteersFromBlock() {
                int date = 20241108;
                int startTime = 12;
                int maxVols = 3;
                String[] signedUp = new String[3];
                signedUp[0] = "bill";
                signedUp[1] = "trav";
                signedUp[2] = "Joe";

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, signedUp);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);

                assertArrayEquals(signedUp, volFileDAO.blocksMap.get(date * 100 + startTime).getSignedUp());
                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                String[] result = assertDoesNotThrow(
                                () -> volFileDAO.getVolunteersFromBlock(date * 100 + startTime),
                                "Unexpected exception thrown");

                assertEquals(signedUp, result);
        }

        @Test
        public void testGetVolunteersFromBlockFail() {

                int date = 20241108;
                int startTime = 12;
                int maxVols = 2;

                VolunteerBlock newVolunteerBlock = new VolunteerBlock(date, startTime, maxVols, null);
                volFileDAO.blocksMap.put(date * 100 + startTime, newVolunteerBlock);

                assertTrue(volFileDAO.blocksMap.containsValue(newVolunteerBlock));

                String[] result = assertDoesNotThrow(
                                () -> volFileDAO.getVolunteersFromBlock(date * 100 + startTime),
                                "Unexpected exception thrown");

                assertArrayEquals(new String[0], result);

                String[] result2 = assertDoesNotThrow(
                                () -> volFileDAO.getVolunteersFromBlock(date * 100 + startTime + 50),
                                "Unexpected exception thrown");

                assertNull(result2);
        }

        @Test
        public void testGetUserBlocks() {
                VolunteerBlock[] result = volFileDAO.getUserBlocks("travis");
                VolunteerBlock[] expected = new VolunteerBlock[1];
                expected[0] = testBlocks[0];
                assertTrue(Arrays.asList(expected).containsAll(Arrays.asList(result))
                                && Arrays.asList(result).containsAll(Arrays.asList(expected)));
        }

        @Test
        public void testDeleteVolunteerBlockSuccess() throws IOException {
                int date = 20241105;
                int startTime = 15;
                int blockKey = date * 100 + startTime;

                // Ensure the block exists in the map
                assertTrue(volFileDAO.blocksMap.containsKey(blockKey));

                boolean result = assertDoesNotThrow(() -> volFileDAO.delete(blockKey),
                                "Unexpected exception thrown");

                assertTrue(result);
                assertFalse(volFileDAO.blocksMap.containsKey(blockKey));
        }

        @Test
        public void testDeleteVolunteerBlockFail() throws IOException {
                int nonExistentBlockKey = 2024110912;

                // Ensure the block does not exist in the map
                assertFalse(volFileDAO.blocksMap.containsKey(nonExistentBlockKey));

                boolean result = assertDoesNotThrow(() -> volFileDAO.delete(nonExistentBlockKey),
                                "Unexpected exception thrown");

                assertFalse(result);
        }
}
