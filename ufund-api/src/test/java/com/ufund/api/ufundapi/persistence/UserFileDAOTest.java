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
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.service.CupboardService;

/**
 * Test the User File DAO class
 * 
 * @author Travis Brown
 */
@Tag("Persistence-tier")
public class UserFileDAOTest {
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
    public void setupUserFileDAOController() throws IOException {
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
    public void testLogIn() throws IOException {
        boolean result = userFileDAO.logIn(user2.getUsername());
        assertTrue(result);
        assertEquals(user2, userFileDAO.user);
    }

    @Test
    public void testLogInFail() throws IOException {
        userFileDAO.user = user2;
        boolean result = userFileDAO.logIn("NotARealUsername");
        assertFalse(result);
        assertNull(userFileDAO.user);
    }

    @Test
    public void testLogOut() throws IOException {
        userFileDAO.user = null;
        boolean result = userFileDAO.logOut();
        assertTrue(result);

        userFileDAO.user = user1;
        boolean result2 = userFileDAO.logOut();
        assertTrue(result2);
        assertNull(userFileDAO.user);
    }

    @Test
    public void testUpdateBasketNeedAmount() throws IOException {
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
    public void testUpdateBasketNeedAmountFail() throws IOException {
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
    public void testSignUp() throws IOException {
        String newUsername = "brandNewUsername";
        boolean result = userFileDAO.signUp(newUsername);
        assertTrue(result);
    }
}
