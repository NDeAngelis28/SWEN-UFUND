package com.ufund.api.ufundapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.ufund.api.ufundapi.model.Need;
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

    /**
     * Before each test, create a new UserService object and inject a mock UserDAO
     */
    @BeforeEach
    public void setupUserController() {
        mockUserDAO = mock(UserDAO.class);
        mockCupboardService = mock(CupboardService.class);
        userService = new UserService(mockUserDAO, mockCupboardService);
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

}
