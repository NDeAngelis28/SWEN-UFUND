package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the User Model class
 * 
 * @author Travis Brown (tmb5932)
 */
@Tag("Model-tier")
class UserTest {

    @Test
    void testCreate() {
        String username = "CoolGuy22";
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("need1", 1);
        basket.put("need2", 12);

        User user = new User(username, basket);

        assertEquals(username, user.getUsername());
        assertEquals(basket, user.getBasket());
    }

    @Test
    void testUsername() {
        String ogUsername = "user222";
        String newUsername = "CoolGuy";
        HashMap<String, Integer> basket = new HashMap<>();

        User user = new User(ogUsername, basket);
        user.setUsername(newUsername);

        assertEquals(newUsername, user.getUsername());
    }

    @Test
    void testBasket() {
        String username = "user222";
        HashMap<String, Integer> ogBasket = new HashMap<>();
        ogBasket.put("oldneed1", 1);
        ogBasket.put("oldneed2", 12);
        HashMap<String, Integer> newBasket = new HashMap<>();
        newBasket.put("newCoolNeed1", 1111);
        newBasket.put("newCoolNeed2", 100);

        User user = new User(username, ogBasket);
        user.setBasket(newBasket);

        assertEquals(newBasket, user.getBasket());
    }

    @Test
    void testAddToBasket() {
        String username = "user222";
        HashMap<String, Integer> basket = new HashMap<>();

        User user = new User(username, basket);
        Need inBasketNeed = new Need("someNeed", 10, 4, "Type", "desc");
        Need successfulNeed = new Need("workingSuccess", 10, 4, "Type", "desc");
        basket.put(inBasketNeed.getName(), 1);

        boolean alreadyExists = user.addToBasket(inBasketNeed, 3);
        boolean successfulAdd = user.addToBasket(successfulNeed, 2);

        assertFalse(alreadyExists);
        assertTrue(successfulAdd);
    }

    @Test
    void testToString() {
        String username = "user222";
        HashMap<String, Integer> basket = new HashMap<>();

        User user = new User(username, basket);

        String expected = String.format(User.STRING_FORMAT, username, basket);

        assertEquals(expected, user.toString());
    }

    @Test
    void testEquals() {
        String username = "user222";
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("need1", 2);
        basket.put("need4", 2);
        basket.put("need7", 2);

        HashMap<String, Integer> sameBasket = new HashMap<>();
        sameBasket.put("need1", 2);
        sameBasket.put("need4", 2);
        sameBasket.put("need7", 2);

        HashMap<String, Integer> newBasket = new HashMap<>();
        newBasket.put("weirdo", 19);
        newBasket.put("wonky", 22);

        User userSame1 = new User(username, basket);
        User userSame2 = new User(username, basket);
        User userSame3 = new User(username, sameBasket);
        User userName = new User("diffUsername", basket);
        User userBasket = new User(username, newBasket);
        User userNull = null;

        assertNotNull(userSame1);
        assertNotEquals(userSame1, Integer.valueOf(0));
        assertEquals(userSame1, userSame2);
        assertEquals(userSame1, userSame3);
        assertNotEquals(userSame1, userBasket);
        assertNotEquals(userSame1, userName);
        assertNotEquals(userSame1, userNull);
    }

    @Test
    void testHashCode() {
        // Case 1: Both fields are non-null
        String username = "user123";
        HashMap<String, Integer> basket = new HashMap<>();
        basket.put("item1", 3);
        basket.put("item2", 7);

        User user1 = new User(username, basket);
        User user2 = new User(username, basket);

        // Case 2: `username` is null
        User userNullUsername = new User(null, basket);

        // Case 3: `basket` is null
        User userNullBasket = new User(username, null);

        // Case 4: Both fields are null
        User userNullBoth = new User(null, null);

        // Different objects for null field comparisons
        User differentUserNullUsername = new User(null, new HashMap<>());
        User differentUserNullBasket = new User("differentUser", null);

        // Assertions
        // Objects with the same fields
        assertEquals(user1.hashCode(), user2.hashCode());

        // Objects with null fields should not have the same hash code as fully
        // initialized objects
        assertNotEquals(user1.hashCode(), userNullUsername.hashCode());
        assertNotEquals(user1.hashCode(), userNullBasket.hashCode());
        assertNotEquals(user1.hashCode(), userNullBoth.hashCode());

        // Comparisons of objects with different null fields
        assertNotEquals(userNullUsername.hashCode(), differentUserNullUsername.hashCode());
        assertNotEquals(userNullBasket.hashCode(), differentUserNullBasket.hashCode());

        // Comparisons for userNullBoth
        assertNotEquals(userNullBoth.hashCode(), userNullUsername.hashCode());
        assertNotEquals(userNullBoth.hashCode(), userNullBasket.hashCode());
    }
}
