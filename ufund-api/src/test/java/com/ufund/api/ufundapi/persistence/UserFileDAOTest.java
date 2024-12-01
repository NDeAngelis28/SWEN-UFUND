package com.ufund.api.ufundapi.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;
import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;

/**
 * Test the User File DAO class
 * 
 * @author Travis Brown
 */
@Tag("Persistence-tier")
class UserFileDAOTest {
    ObjectMapper mockObjectMapper;
    UserFileDAO userFileDAO;
    String filename;
    User[] userArray;
    User user1;
    User user2;

    /**
     * Before each test, create a new UserFileDAO object and inject a mock
     * ObjectMapper
     */
    @BeforeEach
    void setupUserFileDAOController() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        filename = "data/users.json";

        HashMap<String, Integer> user1Map = new HashMap<>();
        user1Map.put("Soup", 2);
        user1Map.put("KitKat", 12);
        user1 = new User("travis", user1Map);

        HashMap<String, Integer> user2Map = new HashMap<>();
        user2Map.put("KitKat", 4);
        user2Map.put("Croissant", 1);
        user2 = new User("billy", user2Map);

        this.userArray = new User[2];
        this.userArray[0] = user1;
        this.userArray[1] = user2;
        when(mockObjectMapper.readValue(new File("data/users.json"), User[].class)).thenReturn(userArray);
        userFileDAO = new UserFileDAO(filename, mockObjectMapper);
    }

    @Test
    void testLogIn() throws IOException {
        boolean result = userFileDAO.logIn(user2.getUsername());
        assertTrue(result);
        assertEquals(user2, userFileDAO.user);
    }

    @Test
    void testLogInFail() throws IOException {
        userFileDAO.user = user2;
        boolean result = userFileDAO.logIn("NotARealUsername");
        assertFalse(result);
        assertNull(userFileDAO.user);
        User[] userArray2 = new User[0];
        when(mockObjectMapper.readValue(new File("data/users.json"), User[].class)).thenReturn(userArray2);
        boolean result2 = userFileDAO.logIn(user1.getUsername());
        assertTrue(result2);
    }

    @Test
    void testLogOut() throws IOException {
        userFileDAO.user = null;
        boolean result = userFileDAO.logOut();
        assertTrue(result);

        userFileDAO.user = user1;
        boolean result2 = userFileDAO.logOut();
        assertTrue(result2);
        assertNull(userFileDAO.user);
    }

    @Test
    void testUpdateBasketNeedAmount() throws IOException {
        Need need = new Need("Soup", 10.20, 2, "Food", "Chicken Noodle");
        userFileDAO.user = user1;
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("Soup", 5);
        basket.put("Kitkat", 5);
        userFileDAO.basket = basket;

        boolean result = userFileDAO.updateBasketNeedAmount(need);
        assertTrue(result);
        assertEquals(need.getQuantity(), userFileDAO.basket.get(need.getName()));
    }

    @Test
    void testUpdateBasketNeedAmountFail() throws IOException {
        Need need = new Need("Soup", 10.20, 2, "Food", "Chicken Noodle");
        userFileDAO.user = user1;
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("Chicken Lentil Soup", 1);
        basket.put("Kitkat", 5);
        userFileDAO.basket = basket;

        boolean result = userFileDAO.updateBasketNeedAmount(need);
        assertFalse(result);
        assertFalse(userFileDAO.basket.containsKey(need.getName()));
        assertEquals(1, basket.get("Chicken Lentil Soup"));
    }

    @Test
    void testSignUp() throws IOException {
        String newUsername = "brandNewUsername";
        boolean result = userFileDAO.signUp(newUsername);
        assertTrue(result);
        assertEquals(userFileDAO.user.getUsername(), newUsername);
    }

    @Test
    void testSignUpFail() throws IOException {
        userFileDAO.user = user1;

        String existingUsername = user2.getUsername();
        boolean result = userFileDAO.signUp(existingUsername);
        assertFalse(result);
    }

    @Test
    void testAddToBasket() throws IOException {
        Need need = new Need("Lasagna", 10.09, 2, filename, filename);
        userFileDAO.user = user2;
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("Soup", 2);
        basket.put("KitKat", 35);

        userFileDAO.basket = basket;
        boolean result = userFileDAO.addToBasket(need);

        assertTrue(result);
        assertTrue(userFileDAO.basket.containsKey(need.getName()));
    }

    @Test
    void testAddToBasketFails() throws IOException {
        Need need = new Need("Soup", 10.09, 2, filename, filename);
        userFileDAO.user = null;
        boolean userFail = userFileDAO.addToBasket(need);

        assertFalse(userFail);

        userFileDAO.user = user2;
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("Soup", 20);
        basket.put("KitKat", 35);

        userFileDAO.basket = basket;
        boolean result = userFileDAO.addToBasket(need);
        assertFalse(result);
        assertEquals(20, userFileDAO.basket.get(need.getName()));
    }

    @Test
    void testGetBasket() {
        userFileDAO.user = user2;
        userFileDAO.basket = (HashMap<String, Integer>) user2.getBasket();
        String expected = user2.getBasket().toString();
        String result = userFileDAO.getBasket().toString();
        assertEquals(expected, result);
    }

    @Test
    void testGetBasketFail() {
        userFileDAO.user = null;
        HashMap<String, Integer> result = userFileDAO.getBasket();
        assertNull(result);
    }

    @Test
    void testGetUser() {
        userFileDAO.user = user1;
        User result = userFileDAO.getUser();
        assertEquals(user1, result);

        userFileDAO.user = null;
        User nullResult = userFileDAO.getUser();
        assertNull(nullResult);
    }

    @Test
    void testDeleteNeed() throws IOException {
        userFileDAO.user = user1;
        user1.getBasket().put("Juice", 2);
        userFileDAO.basket = (HashMap<String, Integer>) user1.getBasket();
        assertTrue(userFileDAO.basket.containsKey("Juice"));

        boolean result = userFileDAO.deleteNeed("Juice");
        assertTrue(result);
        assertFalse(userFileDAO.basket.containsKey("Juice"));
    }

    @Test
    void testDeleteNeedFail() throws IOException {
        userFileDAO.user = null;
        boolean resultBad = userFileDAO.deleteNeed("nullUser");
        assertFalse(resultBad);

        userFileDAO.user = user1;
        userFileDAO.basket = (HashMap<String, Integer>) user1.getBasket();

        boolean resultFail = userFileDAO.deleteNeed("Juice");
        assertFalse(resultFail);
    }

    @Test
    void testClearBasket() throws IOException {
        userFileDAO.user = user1;
        userFileDAO.basket = (HashMap<String, Integer>) user1.getBasket();
        assertFalse(userFileDAO.basket.isEmpty());

        boolean result = userFileDAO.clearBasket();
        assertTrue(result);
        assertTrue(userFileDAO.basket.isEmpty());
    }

    @Test
    void testClearBasketFail() throws IOException {
        userFileDAO.user = null;

        boolean result = userFileDAO.clearBasket();
        assertFalse(result);
    }

    @Test
    void testEditBasketNeedPass() throws IOException {
        userFileDAO.user = user1;
        userFileDAO.basket = (HashMap<String, Integer>) user1.getBasket();
        Need soupReplace = new Need("Soup", 10, 15, "Food", "desc");

        boolean result = userFileDAO.editBasketNeed(soupReplace);
        assertTrue(result);
    }

    @Test
    void testEditBasketNeedFail() throws IOException {
        userFileDAO.user = null;
        userFileDAO.basket = (HashMap<String, Integer>) user1.getBasket();
        Need soupReplace = new Need("Soup", 10, 15, "Food", "desc");

        boolean result = userFileDAO.editBasketNeed(soupReplace);
        assertFalse(result);

        userFileDAO.user = user1;
        userFileDAO.basket = (HashMap<String, Integer>) user2.getBasket();
        boolean result2 = userFileDAO.editBasketNeed(soupReplace);
        assertFalse(result2);
    }
}
