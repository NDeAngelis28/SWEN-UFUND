package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.service.UserService;

/**
 * Test the User Controller class
 * 
 * @author Travis Brown (tmb5932)
 */
@Tag("Controller-tier")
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
    public void testAddToBasket() throws IOException {
        Need need = new Need("ketchup", 2.99, 10, "Condiment", "description");

        when(mockUserService.addToBasket(need)).thenReturn(HttpStatus.OK);

        // Invoke
        ResponseEntity<Need> response = userController.addToBasket(need);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddToBasketError() throws IOException {
        Need fail = new Need("ketchup", 2.99, 10, "Condiment", "description");

        when(mockUserService.addToBasket(fail)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<Need> failResponse = userController.addToBasket(fail);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, failResponse.getStatusCode());
    }

    @Test
    public void testLogIn() throws IOException {
        String username = "coolGuy1000";

        when(mockUserService.logIn(username)).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testLogInFail() throws IOException {
        String username = "badUsernamae";

        when(mockUserService.logIn(username)).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testLogInError() throws IOException {
        String username = "badUsernamae";

        when(mockUserService.logIn(username)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.logIn(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testSignUp() throws IOException {
        String username = "coolGuy1000";

        when(mockUserService.signUp(username)).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    public void testSignUpFail() throws IOException {
        String username = "badUsernamae";

        when(mockUserService.signUp(username)).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testSignUpError() throws IOException {
        String username = "badUsernamae";

        when(mockUserService.signUp(username)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.signUp(username);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testLogOut() throws IOException {
        when(mockUserService.logOut()).thenReturn(true);

        // Invoke
        ResponseEntity<User> response = userController.logOut();

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testLogOutFail() throws IOException {
        when(mockUserService.logOut()).thenReturn(false);

        // Invoke
        ResponseEntity<User> response = userController.logOut();

        // Analyze
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    public void testLogOutError() throws IOException {
        when(mockUserService.logOut()).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.logOut();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetUser() throws IOException {
        User user = new User("CoolMan21", new HashMap<String, Integer>());

        when(mockUserService.getUser()).thenReturn(user);

        // Invoke
        ResponseEntity<User> response = userController.getUser();

        // Analyze
        assertEquals(user, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testGetUserFail() throws IOException {
        when(mockUserService.getUser()).thenReturn(null);

        // Invoke
        ResponseEntity<User> response = userController.getUser();

        // Analyze
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    public void testGetUserError() throws IOException {
        when(mockUserService.getUser()).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<User> response = userController.getUser();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetBasket() throws IOException {
        Need need1 = new Need("coolneed1", 2.11, 10, "Abstract", "Weird");
        Need need2 = new Need("ketchup", 5.22, 1, "Condiment", "Red");
        Need need3 = new Need("chips", 0.99, 99, "Snack", "tasty");
        Need[] needs = { need1, need2, need3 };

        when(mockUserService.getBasket()).thenReturn(needs);

        // Invoke
        ResponseEntity<Need[]> response = userController.getBasket();

        // Analyze
        assertEquals(needs, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testGetBasketFail() throws IOException {
        when(mockUserService.getBasket()).thenReturn(null);

        // Invoke
        ResponseEntity<Need[]> response = userController.getBasket();

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetBasketError() throws IOException { // getNeed may throw IOException
        when(mockUserService.getBasket()).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<Need[]> response = userController.getBasket();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testDeleteNeedBasket() throws IOException {
        String name = "needname";

        when(mockUserService.deleteNeed(name)).thenReturn(true);

        // Invoke
        ResponseEntity<Need> response = userController.deleteNeedBasket(name);

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteNeedBasketFail() throws IOException {
        String name = "needname";
        when(mockUserService.deleteNeed(name)).thenReturn(false);

        // Invoke
        ResponseEntity<Need> response = userController.deleteNeedBasket(name);

        // Analyze
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testDeleteNeedBasketError() throws IOException {
        String name = "needname";
        when(mockUserService.deleteNeed(name)).thenThrow(IOException.class);

        // Invoke
        ResponseEntity<Need> response = userController.deleteNeedBasket(name);

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testCheckoutBasket() throws IOException {

        when(mockUserService.checkoutBasket()).thenReturn(HttpStatus.OK);

        ResponseEntity<User> response = userController.checkoutBasket();

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testCheckoutBasketError() throws IOException {

        when(mockUserService.checkoutBasket()).thenThrow(IOException.class);

        ResponseEntity<User> response = userController.checkoutBasket();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testEditBasketNeedSuccess() throws IOException {
        Need need = new Need("Food", 10.1, 10, "Food", "description");
        when(mockUserService.editBasketNeed(need)).thenReturn(true);

        ResponseEntity<User> response = userController.editBasketNeed(need);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testEditBasketNeedFail() throws IOException {
        Need need = new Need("Food", 10.1, 10, "Food", "description");
        when(mockUserService.editBasketNeed(need)).thenReturn(false);

        ResponseEntity<User> responseFail = userController.editBasketNeed(need);

        assertEquals(HttpStatus.BAD_REQUEST, responseFail.getStatusCode());

        when(mockUserService.editBasketNeed(need)).thenThrow(IOException.class);

        ResponseEntity<User> responseError = userController.editBasketNeed(need);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseError.getStatusCode());
    }
}
