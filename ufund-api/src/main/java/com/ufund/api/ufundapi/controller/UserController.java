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
     * Creates a REST API controller to respond to requests
     * 
     * @param cupboardService The {@link CupboardService cupboard service class} to
     *                        link the DAO to perform CRUD operations <br>
     *                        This dependency is injected by the Spring Framework
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Other existing methods

    /**
     * Deletes a {@linkplain Need need} from the basket.
     *
     * @param name - The name of the {@link Need need} to delete.
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     *         ResponseEntity with HTTP status of 404 (NOT FOUND) if the need does not exist <br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) otherwise
     */
    @DeleteMapping("need/{name}")
    public ResponseEntity<Need[]> deleteNeedBasket(@PathVariable String name) {
        LOG.info("DELETE /basket/need/" + name);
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

    /**
     * Gets the currently signed-in user.
     *
     * @return if successful, ResponseEntity with HTTP status of 200 (OK) <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if no user is
     *         signed in <br>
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
