package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.service.UserService;

public class UserControllerTest {
    private UserService mockUserService;
    private UserController userController;

    /**
     * Before each test, create a new CupboardController object and inject
     * a mock Cupboard Service
     */
    @BeforeEach
    public void setupCupboardController() {
        mockUserService = mock(UserService.class);
        userController = new UserController(mockUserService);
    }

    @Test
    public void testAddToBasket() throws IOException { // getNeed may throw IOException
        Need need = new Need("ketchup", 2.99, 10, "Condiment", "description");

        when(mockUserService.addToBasket(need)).thenReturn(HttpStatus.OK);

        // Invoke
        ResponseEntity<Need> response = userController.addToBasket(need);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddToBasketError() throws IOException { // getNeed may throw IOException
        Need fail = new Need("ketchup", 2.99, 10, "Condiment", "description");

        when(mockUserService.addToBasket(fail)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<Need> failResponse = userController.addToBasket(fail);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, failResponse.getStatusCode());
    }

    @Test
    public void testLogIn() throws IOException { // getNeed may throw IOException
        String username = "coolGuy1000";

        when(mockUserService.logIn(username)).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testLogInFail() throws IOException { // getNeed may throw IOException
        String username = "badUsernamae";

        when(mockUserService.logIn(username)).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testLogInError() throws IOException { // getNeed may throw IOException
        String username = "badUsernamae";

        when(mockUserService.logIn(username)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testSignUp() throws IOException { // getNeed may throw IOException
        String username = "coolGuy1000";

        when(mockUserService.signUp(username)).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    public void testSignUpFail() throws IOException { // getNeed may throw IOException
        String username = "badUsernamae";

        when(mockUserService.signUp(username)).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testSignUpError() throws IOException { // getNeed may throw IOException
        String username = "badUsernamae";

        when(mockUserService.signUp(username)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
