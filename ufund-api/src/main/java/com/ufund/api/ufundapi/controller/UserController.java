package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.service.CupboardService;
import com.ufund.api.ufundapi.service.UserService;

/**
 * Handles the REST API requests for the User
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST
 * API method handler to the Spring framework
 * 
 * @author Travis Brown (tmb5932)
 * @author Nick DeAngelis ndd7026@rit.edu
 * @author Colin Cannell (cjc1985)
 * @author Alexander Ruffini
 */
@RestController
@RequestMapping("basket")
public class UserController {
    private static final Logger LOG = Logger.getLogger(UserController.class.getName());
    private UserService userService;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param cupboardService The {@link CupboardService cupboard service class} to
     *                        link the DAO to perform CRUD operations <br>
     *                        This dependency is injected by the Spring Framework
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Creates a {@linkplain Need need} with the provided need object in the
     * cupboard
     * 
     * @param need - The {@link Need need} to create
     * 
     * @return ResponseEntity with created {@link Need need} object and HTTP status
     *         of 201 (CREATED) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if {@link Need
     *         need} object already exists<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Nick DeAngelis ndd7026
     */
    @PostMapping("need")
    public ResponseEntity<Need> addToBasket(@RequestBody Need need) {
        LOG.info("POST /basket/need " + need);
        try {
            int status = userService.addToBasket(need);
            if (status == 200) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else if (status == 409) {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            } else if (status == 404) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return null;
    }

    /**
     * Logs user into existing account
     * 
     * @param username - The {@link User user's} username to log in
     * 
     * @return if successful, ResponseEntity with HTTP status of 200 (OK) <br>
     *         ResponseEntity with HTTP status of 404 (NOT FOUND) if username does
     *         not exist <br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Travis Brown (tmb5932)
     */
    @GetMapping(value = "login/", params = "username")
    public ResponseEntity<User> logIn(@RequestParam String username) {
        LOG.info("GET /basket/login/?username=" + username);
        try {
            boolean result = userService.logIn(username);
            if (result) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Signs user up with new account and logs them in, should the user not exist
     * already
     *
     * @return if successful, ResponseEntity with HTTP status of 201 (Created) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if username already
     *         exists <br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Travis Brown (tmb5932)
     */
    @PostMapping(value = "signup/", params = "username")
    public ResponseEntity<User> signUp(@RequestParam String username) {
        LOG.info("POST /basket/signup/?username=" + username);
        try {
            boolean result = userService.signUp(username);
            if (result) {
                return new ResponseEntity<>(HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Logs user out of account.
     *
     * @return if successful, ResponseEntity with HTTP status of 200 (OK) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if already signed
     *         out<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Travis Brown (tmb5932)
     */
    @PutMapping("logout")
    public ResponseEntity<User> logOut() {
        LOG.info("GET /basket/logout");
        try {
            boolean result = userService.logOut();
            if (result) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Gets the currently signed in user.
     *
     * @return if successful, ResponseEntity with HTTP status of 200 (OK) <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if no user is
     *         signed in <br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Travis Brown (tmb5932)
     */
    @GetMapping("user")
    public ResponseEntity<User> getUser() {
        LOG.info("GET /basket/user");
        try {
            User user = userService.getUser();
            if (user != null) {
                return new ResponseEntity<User>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // No user signed in
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
