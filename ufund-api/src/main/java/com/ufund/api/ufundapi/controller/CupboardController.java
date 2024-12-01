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
import com.ufund.api.ufundapi.service.CupboardService;

/**
 * Handles the REST API requests for the Cupboard resource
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
@RequestMapping("cupboard")
public class CupboardController {
    private static final Logger LOG = Logger.getLogger(CupboardController.class.getName());
    private CupboardService cupboardService;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param cupboardService The {@link CupboardService cupboard service class} to
     *                        link the DAO to perform CRUD operations <br>
     *                        This dependency is injected by the Spring Framework
     */
    public CupboardController(CupboardService cupboardService) {
        this.cupboardService = cupboardService;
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
     * 
     * @author Travis Brown (tmb5932)
     */
    @PostMapping("need")
    public ResponseEntity<Need> createNeed(@RequestBody Need need) {
        LOG.info(String.format("POST /cupboard/need %s", need));
        try {
            Need newNeed = cupboardService.createNeed(need);
            if (newNeed != null) {
                return new ResponseEntity<>(newNeed, HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes a {@linkplain Need need} with the provided need name
     * 
     * @param name - The name of the {@link Need need} to delete
     * 
     * @return ResponseEntity HTTP status of 200 (OK) if deleted<br>
     *         ResponseEntity with HTTP status of 404 (NOT_FOUND) if not found<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Travis Brown (tmb5932)
     */
    @DeleteMapping("need/{name}")
    public ResponseEntity<Need> deleteNeed(@PathVariable String name) {
        LOG.info(String.format("DELETE /cupboard/need/%s", name));
        try {
            boolean success = cupboardService.deleteNeed(name);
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
     * Handles the REST API requests for the get a single need resource
     * 
     * @param need - The {@link Need need} to get
     * 
     * @return ResponseEntity with the {@link Need need} object and HTTP status of
     *         200 (OK) <br>
     *         ResponseEntity with HTTP status of 404 (NOT_FOUND) if {@link Need
     *         need} object does not exist<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
     * 
     * @author Colin Cannell (cjc1985)
     */
    @GetMapping("need/{name}")
    public ResponseEntity<Need> getNeed(@PathVariable String name) {
        LOG.info(String.format("GET /cupboard/need/%s", name));
        try {
            Need need = cupboardService.getNeed(name);
            if (need != null) {
                return new ResponseEntity<>(need, HttpStatus.OK);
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
    public ResponseEntity<Need> updateNeed(@RequestBody Need need) {
        LOG.info(String.format("PUT /cupboard/need/%s", need.getName()));
        try {
            Need updatedNeed = cupboardService.updateNeed(need);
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

    /**
     * Responds to the GET request for all {@linkplain Need needs} whose name
     * contains the text in name
     * 
     * @param name The name parameter which contains the text used to find the
     *             {@link Need needs}
     * 
     * @return ResponseEntity with array of {@link Need need} objects (may be empty)
     *         and HTTP status of OK<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     *         <p>
     * 
     * @author Travis Brown (tmb5932)
     */
    @GetMapping(value = "/", params = "name")
    public ResponseEntity<Need[]> searchNeeds(@RequestParam String name) {
        LOG.info(String.format("GET /cupboard/?name=%s", name));
        try {
            Need[] needArray = cupboardService.findNeeds(name);
            return new ResponseEntity<>(needArray, HttpStatus.OK);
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
     * @author Alexander Ruffini (aar4896)
     */
    @GetMapping("")
    public ResponseEntity<Need[]> getNeeds() {
        LOG.info("GET /cupboard");
        try {
            Need[] needArray = cupboardService.getNeeds();
            return new ResponseEntity<>(needArray, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Responds to the GET request for all {@linkplain Need needs} whose type
     * contains the text in its type
     * 
     * @param type The type parameter which contains the text used to find the
     *             {@link Need needs}
     * 
     * @return ResponseEntity with array of {@link Need need} objects (may be empty)
     *         and HTTP status of OK<br>
     *         ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     *         <p>
     * 
     * @author Nick DeAngelis ndd7026@rit.edu
     */
    @GetMapping(value = "/", params = "type")
    public ResponseEntity<Need[]> searchByType(@RequestParam String type) {
        LOG.info(String.format("GET /cupboard/?type=%s", type));
        try {
            Need[] needArray = cupboardService.findNeedsType(type);
            return new ResponseEntity<>(needArray, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
