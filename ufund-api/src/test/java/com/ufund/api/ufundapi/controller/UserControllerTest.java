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
import com.ufund.api.ufundapi.service.UserService;

public class UserControllerTest {
    private UserController UserController;
    private UserService mockUserService;

    /**
     * Before each test, create a new CupboardController object and inject
     * a mock Cupboard Service
     */
    @BeforeEach
    public void setupCupboardController() {
        mockUserService = mock(UserService.class);
        UserController = new UserController(mockUserService);
    }

    @Test
    public void testAddToBasket() throws IOException { // getNeed may throw IOException

        when(mockCupboardService.getNeed(need.getName())).thenReturn(need);

        // Invoke
        ResponseEntity<Need> response = CupboardController.getNeed(need.getName());

        // Analyze
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(need, response.getBody());
    }

}
