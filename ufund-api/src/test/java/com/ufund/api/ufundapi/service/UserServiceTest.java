package com.ufund.api.ufundapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.UserDAO;

/**
 * Test the User Service class
 * 
 * @author Travis Brown
 */
@Tag("Service-tier")
public class UserServiceTest {
    private UserService userService;
    private UserDAO mockUserDAO;
    private CupboardService mockCupboardService;
    private DonatorService mockDonationService;

    /**
     * Before each test, create a new UserService object and inject a mock UserDAO
     */
    @BeforeEach
    public void setupUserController() {
        mockUserDAO = mock(UserDAO.class);
        mockCupboardService = mock(CupboardService.class);
        mockDonationService = mock(DonatorService.class);
        userService = new UserService(mockUserDAO, mockCupboardService, mockDonationService);
    }

    @Test
    public void testAddToBasket() throws IOException {
        // Setup
        Need need = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");

        when(mockCupboardService.getNeed(need.getName())).thenReturn(need);
        when(mockUserDAO.addToBasket(need)).thenReturn(true);

        // Invoke
        HttpStatus response = userService.addToBasket(need);

        // Analyze
        assertEquals(HttpStatus.OK, response);
    }

    @Test
    public void testAddToBasketFail() throws IOException {
        // Setup
        Need notRealNeed = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need badReqBasNeed = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need badReqCupNeed = new Need("Cowboy", 49.99, 2, "Bedding", "Comfy");
        Need conflictNeed = new Need("confi", 49.99, 20, "Bedding", "Comfy");

        when(mockCupboardService.getNeed(notRealNeed.getName())).thenReturn(null);
        when(mockCupboardService.getNeed(badReqBasNeed.getName())).thenReturn(badReqCupNeed);
        when(mockCupboardService.getNeed(conflictNeed.getName())).thenReturn(conflictNeed);

        when(mockUserDAO.addToBasket(notRealNeed)).thenReturn(true);
        when(mockUserDAO.addToBasket(badReqBasNeed)).thenReturn(true);
        when(mockUserDAO.addToBasket(conflictNeed)).thenReturn(false);

        // Invoke
        HttpStatus responseNF = userService.addToBasket(notRealNeed);
        HttpStatus responseBR = userService.addToBasket(badReqBasNeed);
        HttpStatus responseCN = userService.addToBasket(conflictNeed);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, responseNF);
        assertEquals(HttpStatus.BAD_REQUEST, responseBR);
        assertEquals(HttpStatus.CONFLICT, responseCN);
    }

    @Test
    public void testLogIn() throws IOException {
        // Setup
        String username = "realUser";

        when(mockUserDAO.logIn(username)).thenReturn(true);

        // Invoke
        boolean result = userService.logIn(username);
        // Analyze
        assertTrue(result);
    }

    @Test
    public void testLogInFail() throws IOException {
        // Setup
        String username = "fakeUser";

        when(mockUserDAO.logIn(username)).thenReturn(false);

        // Invoke
        boolean result = userService.logIn(username);
        // Analyze
        assertFalse(result);
    }

    @Test
    public void testSignUp() throws IOException {
        // Setup
        String username = "newUser";

        when(mockUserDAO.signUp(username)).thenReturn(true);

        // Invoke
        boolean result = userService.signUp(username);

        // Analyze
        assertTrue(result);
    }

    @Test
    public void testSignUpFail() throws IOException {
        // Setup
        String username = "existingUser";

        when(mockUserDAO.signUp(username)).thenReturn(false);

        // Invoke
        boolean result = userService.signUp(username);

        // Analyze
        assertFalse(result);
    }

    @Test
    public void testLogOut() throws IOException {
        when(mockUserDAO.logOut()).thenReturn(true);

        // Invoke
        boolean result = userService.logOut();

        // Analyze
        assertTrue(result);
    }

    @Test
    public void testLogOutFail() throws IOException {
        when(mockUserDAO.logOut()).thenReturn(false);

        // Invoke
        boolean result = userService.logOut();

        // Analyze
        assertFalse(result);
    }

    @Test
    public void testGetUser() throws IOException {
        User usr = new User("coolGuy22", new HashMap<>());

        when(mockUserDAO.getUser()).thenReturn(usr);

        // Invoke
        User result = userService.getUser();

        // Analyze
        assertEquals(usr, result);
    }

    @Test
    public void testGetUserFail() throws IOException {
        when(mockUserDAO.getUser()).thenReturn(null);

        // Invoke
        User result = userService.getUser();

        // Analyze
        assertNull(result);
    }

    @Test
    public void testDeleteNeed() throws IOException {
        String needName = "baby oil";

        when(mockUserDAO.deleteNeed(needName)).thenReturn(true);

        boolean response = userService.deleteNeed(needName);

        assertEquals(response, true);
    }

    @Test
    public void testGetBasket() throws IOException {
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");

        ArrayList<Need> expected = new ArrayList<>();
        expected.add(need1);
        expected.add(need2);
        expected.add(need3);

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need1.getName(), need1.getQuantity());
        basket.put(need2.getName(), need2.getQuantity());
        basket.put(need3.getName(), need3.getQuantity());

        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(need1);
        when(mockCupboardService.getNeed(need2.getName())).thenReturn(need2);
        when(mockCupboardService.getNeed(need3.getName())).thenReturn(need3);

        Need[] response = userService.getBasket();

        assertTrue(expected.containsAll(Arrays.asList(response)));
    }

    @Test
    public void testGetBasketFail() throws IOException {
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");

        ArrayList<Need> expected = new ArrayList<>();
        expected.add(need1);
        expected.add(need2);
        expected.add(need3);

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need1.getName(), need1.getQuantity());
        basket.put(need2.getName(), need2.getQuantity());

        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(need1);
        when(mockCupboardService.getNeed(need2.getName())).thenReturn(null);
        when(mockCupboardService.getNeed(need3.getName())).thenReturn(need3);

        Need[] response = userService.getBasket();
        assertFalse(expected.containsAll(Arrays.asList(response))
                && Arrays.asList(response).containsAll(expected));

        when(mockUserDAO.getBasket()).thenReturn(null);
        Need[] responseNull = userService.getBasket();
        assertNull(responseNull);

        when(mockCupboardService.getNeed(need3.getName())).thenThrow(IOException.class);
        when(mockUserDAO.getBasket()).thenReturn(basket);

        Need[] responseError = userService.getBasket();
        assertFalse(expected.containsAll(Arrays.asList(responseError))
                && Arrays.asList(responseError).containsAll(expected));
    }

    @Test
    public void testCheckoutBasket() throws IOException {
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need1.getName(), need1.getQuantity());
        basket.put(need2.getName(), need2.getQuantity());
        basket.put(need3.getName(), need3.getQuantity());

        User bill = new User("Bill", new HashMap<String, Integer>());
        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(need1);
        when(mockCupboardService.getNeed(need2.getName())).thenReturn(need2);
        when(mockCupboardService.getNeed(need3.getName())).thenReturn(need3);
        when(mockUserDAO.deleteNeed(need1.getName())).thenReturn(true);
        when(mockUserDAO.deleteNeed(need2.getName())).thenReturn(true);
        when(mockUserDAO.deleteNeed(need3.getName())).thenReturn(true);
        when(mockUserDAO.getUser()).thenReturn(bill);

        HttpStatus response = userService.checkoutBasket();

        assertEquals(HttpStatus.OK, response);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(null);
        HttpStatus response2 = userService.checkoutBasket();

        assertEquals(HttpStatus.BAD_REQUEST, response2);
    }

    @Test
    public void testCheckoutBasketFail() throws IOException {
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need1.getName(), need1.getQuantity());
        basket.put(need2.getName(), need2.getQuantity());
        basket.put(need3.getName(), need3.getQuantity());

        when(mockUserDAO.getBasket()).thenReturn(null);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(need1);
        when(mockCupboardService.getNeed(need2.getName())).thenReturn(need2);
        when(mockCupboardService.getNeed(need3.getName())).thenReturn(need3);
        when(mockUserDAO.deleteNeed(need1.getName())).thenReturn(true);
        when(mockUserDAO.deleteNeed(need2.getName())).thenReturn(true);
        when(mockUserDAO.deleteNeed(need3.getName())).thenReturn(true);

        HttpStatus basketBadResponse = userService.checkoutBasket();

        // Fails because basket = null
        assertEquals(HttpStatus.BAD_REQUEST, basketBadResponse);

        // Start
        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(need1.getName())).thenReturn(null);
        HttpStatus responseNeedBad = userService.checkoutBasket();

        // Fails because need = null
        assertEquals(HttpStatus.CONFLICT, responseNeedBad);
        // End
    }

    @Test
    public void testEditBasketNeedSuccess() throws IOException {
        Need need = new Need("Dog Food", 9.99, 10, "Food", "Tasty");
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");
        Need replaceNeed = new Need("Dog Food", 9.99, 2, "Food", "Tasty");

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need.getName(), need.getQuantity());
        basket.put(need1.getName(), need1.getQuantity() - 5);
        basket.put(need2.getName(), need2.getQuantity() - 199);
        basket.put(need3.getName(), need3.getQuantity());

        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(replaceNeed.getName())).thenReturn(need);
        when(mockUserDAO.editBasketNeed(replaceNeed)).thenReturn(true);
        boolean response = userService.editBasketNeed(replaceNeed);
        assertEquals(replaceNeed.getName(), need.getName());
        assertTrue(replaceNeed.getQuantity() < need.getQuantity());
        assertTrue(response);
    }

    @Test
    public void testEditBasketNeedFail() throws IOException {
        Need need = new Need("Dog Food", 9.99, 10, "Food", "Tasty");
        Need need1 = new Need("Sheets", 49.99, 25, "Bedding", "Comfy");
        Need need2 = new Need("Cowboy", 49.99, 200, "Bedding", "Comfy");
        Need need3 = new Need("Kilgy", 49.99, 2, "Bedding", "Comfy");
        Need replaceNeed = new Need("Dog Food", 9.99, 12, "Food", "Tasty");

        HashMap<String, Integer> basket = new HashMap<>();
        basket.put(need.getName(), need.getQuantity());
        basket.put(need1.getName(), need1.getQuantity() - 5);
        basket.put(need2.getName(), need2.getQuantity() - 199);
        basket.put(need3.getName(), need3.getQuantity());

        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockCupboardService.getNeed(replaceNeed.getName())).thenReturn(null);

        boolean response1 = userService.editBasketNeed(replaceNeed);
        assertFalse(response1);

        basket.remove(need.getName());
        when(mockUserDAO.getBasket()).thenReturn(basket);
        when(mockUserDAO.editBasketNeed(replaceNeed)).thenReturn(false);
        boolean response3 = userService.editBasketNeed(replaceNeed);
        assertFalse(response3);

        when(mockCupboardService.getNeed(replaceNeed.getName())).thenReturn(need);
        boolean response2 = userService.editBasketNeed(replaceNeed);
        assertFalse(response2);

    }
}
