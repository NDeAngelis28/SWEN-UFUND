package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.CupboardDAO;

/**
 * Handles the REST API requests for the Cupboard resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST
 * API method handler to the Spring framework
 * 
 * @author Travis Brown (tmb5932)
 * @author Nick DeAngelis ndd7026@rit.edu
 */
@RestController
@RequestMapping("cupboard")
public class CupboardController {
    private static final Logger LOG = Logger.getLogger(CupboardController.class.getName());
    private CupboardDAO cupboardDAO;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param cupboardDAO The {@link HeroDAO Hero Data Access Object} to perform
     *                    CRUD operations <br>
     *                    This dependency is injected by the Spring Framework
     */
    public CupboardController(CupboardDAO cupboardDAO) {
        this.cupboardDAO = cupboardDAO;
    }

    /**
     * Creates a {@linkplain Need need} with the provided need object
     * 
     * @param need - The {@link Need need} to create
     * 
     * @return ResponseEntity with created {@link Need need} object and HTTP status
     *         of 201 (CREATED) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if {@link Need
     *         need} object already exists<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     */
    @PostMapping("need")
    public ResponseEntity<Need> createNeed(@RequestBody Need need) {
        LOG.info("POST /cupboard/need " + need);
        try {
            Need newNeed = cupboardDAO.createNeed(need);
            if (newNeed != null) {
                return new ResponseEntity<>(newNeed, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("need/{name}")
    public ResponseEntity<Need> deleteNeed(@PathVariable String name) {
        LOG.info("DELETE /cupboard/need/" + name);

        try {
            boolean success = cupboardDAO.deleteNeed(name);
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
     * Updates a {@linkplain Need need} with the provided need object
     * 
     * @param need - The {@link Need need} to update, containing the updated info
     * 
     * @return ResponseEntity with created {@link Need need} object and HTTP status
     *         of 200 (OK) <br>
     *         ResponseEntity with HTTP status of 404 (NOT_FOUND) if {@link Need
     *         need} object doesn't exist<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Nick DeAngelis ndd7026@rit.edu
     */
    @PutMapping("need")
    public ResponseEntity<Need> updateNeed(@RequestBody Need need){
        LOG.info("PUT /cupboard/need/" + need.getName());
        try {
            Need updatedNeed = cupboardDAO.updateNeed(need);
            if (updatedNeed != null) {
                return new ResponseEntity<>(updatedNeed, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}