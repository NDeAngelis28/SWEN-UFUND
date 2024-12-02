package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
        LOG.log(Level.INFO, "POST /basket/need {0}", need);
        try {
            HttpStatus status = userService.addToBasket(need);
            return new ResponseEntity<>(status);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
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
        LOG.log(Level.INFO, "GET /basket/login/?username={0}", username);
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
        LOG.log(Level.INFO, "POST /basket/signup/?username={0}", username);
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
        LOG.log(Level.INFO, "PUT /basket/logout");
        try {
            boolean result = userService.logOut();
            if (result) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // no user signed in
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the getNeed request from CupboardDAO with an array of
     * {@link Need needs}
     * 
     * @return ResponsiteEntity with an array of every {@link Need need} objects
     *         that the cupboard is holding (These needs may be empty) it also
     *         returns
     *         HTTP status of OK<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     *         <p>
     * 
     * @author Nick DeAngelis ndd7026
     */
    @GetMapping("")
    public ResponseEntity<Need[]> getBasket() {
        LOG.log(Level.INFO, "GET /basket");
        try {
            Need[] needArray = userService.getBasket();
            if (needArray == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(needArray, HttpStatus.OK);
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
     * 
     * @author Travis Brown (tmb5932)
     */
    @GetMapping("user")
    public ResponseEntity<User> getUser() {
        LOG.log(Level.INFO, "GET /basket/user");
        try {
            User user = userService.getUser();
            if (user != null) {
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // No user signed in
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /*
     * Deletes a {@linkplain Need need} from the basket.
     *
     * @param name - The name of the {@link Need need} to delete.
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     * ResponseEntity with HTTP status of 404 (NOT FOUND) if the need does not exist
     * <br>
     * ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) otherwise
     */
    @DeleteMapping("need/{name}")
    public ResponseEntity<Need> deleteNeedBasket(@PathVariable String name) {
        LOG.log(Level.INFO, "DELETE /basket/need/{0}", name);
        try {
            boolean success = userService.deleteNeed(name);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /*
     * Checks out all the {@linkplain Need needs} in the basket.
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     * ResponseEntity with HTTP status of 400 (BAD REQUEST) if the user is not
     * signed in
     * ResponseEntity with HTTP status 409 (CONFLICT) if the needs are no longer in
     * the cupboard or invalid quantity<br>
     * 
     * ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) otherwise
     */
    @PutMapping("checkout")
    public ResponseEntity<User> checkoutBasket() {
        LOG.log(Level.INFO, "PUT /basket/checkout");
        try {
            HttpStatus status = userService.checkoutBasket();
            return new ResponseEntity<>(status);

        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /*
     * Updates the amount of a {@linkplain Need need} in the basket.
     *
     * @param need - The {@link Need need} to update the value of.
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     * ResponseEntity with HTTP status of 404 (NOT FOUND) if the need does not exist
     * <br>
     * ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) otherwise
     */
    @PutMapping("edit")
    public ResponseEntity<User> editBasketNeed(@RequestBody Need need) {
        LOG.log(Level.INFO, "PUT /basket/edit {0}", need);
        try {
            if (userService.editBasketNeed(need)) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
