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
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.model.VolunteerBlock;
import com.ufund.api.ufundapi.service.VolunteerService;

/**
 * Handles the REST API requests for the Volunteer board resource
 * <p>
 * {@literal @}RestController Spring annotation identifies this class as a REST
 * API method handler to the Spring framework
 * 
 * @author Nick DeAngelis ndd7026@rit.edu
 * @author Travis Brown tmb5932
 */
@RestController
@RequestMapping("volunteer")
public class VolunteerBoardController {
    private static final Logger LOG = Logger.getLogger(VolunteerBoardController.class.getName());
    private VolunteerService volunteerService;

    /**
     * Creates a REST API controller to reponds to requests
     * 
     * @param volunteerService The {@link VolunteerService volunteer service class}
     *                         to link the DAO to perform CRUD operations <br>
     *                         This dependency is injected by the Spring Framework
     */
    public VolunteerBoardController(VolunteerService volunteerService) {
        this.volunteerService = volunteerService;
    }

    /**
     * Creates a {@linkplain VolunteerBlock block} with the provided need object
     * 
     * @param block - The {@link VolunteerBlock block} to create
     * 
     * @return ResponseEntity with created {@link VolunteerBlock block} object and
     *         HTTP status of 201 (CREATED) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if
     *         {@link VolunteerBlock block} object already exists<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @PostMapping("block")
    public ResponseEntity<VolunteerBlock> createBlock(@RequestBody VolunteerBlock block) {
        LOG.info("POST /volunteer/block " + block);
        try {
            VolunteerBlock newBlock = volunteerService.createBlock(block);
            if (newBlock != null) {
                return new ResponseEntity<>(newBlock, HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Deletes a signed up volunteer from a {@linkplain VolunteerBlock block}
     * 
     * @param blockTimeKey - The timekey of the {@link VolunteerBlock volunteer
     *                     block} to remove the signed up volunteer from.
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if
     *         {@link VolunteerBlock block} object doesn't exist, the active user
     *         is not signed up for it, or no active user<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @DeleteMapping("block/{blockTimeKey}")
    public ResponseEntity<VolunteerBlock> removeVolunteerSignUp(@PathVariable String blockTimeKey) {
        LOG.info("DELETE /volunteer/block/" + blockTimeKey);
        int timeslot;
        try {
            timeslot = Integer.parseInt(blockTimeKey);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try {
            if (volunteerService.removeVolunteerSignUp(timeslot)) {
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
     * Updates a specific {@linkplain VolunteerBlock Volunteer Block's} information
     * 
     * @param block the volunteer block's new information (with same date/time)
     * @return ResponseEntity with updated {@link VolunteerBlock block} object and
     *         HTTP status of 200 (OK) if successful<br>
     *         ResponseEntity with HTTP status of 404 (NOT FOUND) if
     *         {@link VolunteerBlock block} object does not exist<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @PutMapping("block")
    public ResponseEntity<VolunteerBlock> updateVolunteerBlock(@RequestBody VolunteerBlock block) {
        LOG.info("PUT /volunteer/block " + block);
        try {
            VolunteerBlock updatedBlock = volunteerService.updateVolunteerBlock(block);
            if (updatedBlock != null) {
                return new ResponseEntity<VolunteerBlock>(updatedBlock, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retrieves all {@linkplain VolunteerBlock volunteer blocks}
     * 
     * @return ResponseEntity with array of all volunteer blocks and HTTP status of
     *         200 (OK) if successful (may be empty array) <br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @GetMapping("blocks")
    public ResponseEntity<VolunteerBlock[]> getAllVolunteerBlocks() {
        LOG.info("GET /volunteer/blocks");
        try {
            VolunteerBlock[] blocks = volunteerService.getAllVolunteerBlocks();
            return new ResponseEntity<VolunteerBlock[]>(blocks, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retrieves all volunteers signed up for a {@linkplain VolunteerBlock block}
     * 
     * @param blockTimeKey - The timekey of the {@link VolunteerBlock volunteer
     *                     block} to get volunteers from
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful with String
     *         array of the volunteers usernames <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if the
     *         {@link VolunteerBlock volunteer block} doesn't exist<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @GetMapping("block/{blockTimeKey}")
    public ResponseEntity<String[]> getVolunteersFromBlock(@PathVariable String blockTimeKey) {
        LOG.info("Get /volunteer/block/" + blockTimeKey);
        int timeslot;
        try {
            timeslot = Integer.parseInt(blockTimeKey);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try {
            String[] volunteers = volunteerService.getVolunteersFromBlock(timeslot);
            if (volunteers != null) {
                return new ResponseEntity<String[]>(volunteers, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    /**
     * Signs up a volunteer to a {@linkplain VolunteerBlock block}
     * 
     * @param blockTimeKey - The timekey of the {@link VolunteerBlock volunteer
     *                     block} to sign up to
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if
     *         {@link VolunteerBlock block} object doesn't exist, the active user
     *         is already signed up for it, or no active user<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     */
    @PostMapping("block/{blockTimeKey}")
    public ResponseEntity<VolunteerBlock> volunteerSignUp(@PathVariable String blockTimeKey) {
        LOG.info("POST /volunteer/block/" + blockTimeKey);
        int timeslot;
        try {
            timeslot = Integer.parseInt(blockTimeKey);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try {
            if (volunteerService.volunteerSignUp(timeslot)) {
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
     * Gets volunteer dates for the current logged in user
     * 
     * @return ResponseEntity with HTTP status of 200 (OK) if successful with array
     *         of all blocks that user is signed up for <br>
     *         ResponseEntity with HTTP status of 400 (BAD REQUEST) if
     *         {@link User user} isn't signed in doesn't exist<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR) if
     *         internal data storage error
     * 
     */
    @GetMapping("")
    public ResponseEntity<VolunteerBlock[]> getUserBlocks() {
        LOG.info("GET /volunteer");
        try {
            VolunteerBlock[] blocks = volunteerService.getUserBlocks();
            if (blocks != null) {
                return new ResponseEntity<VolunteerBlock[]>(blocks, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("delete")
    public ResponseEntity<VolunteerBlock> deleteNeed(@PathVariable int date, @PathVariable int time){
        LOG.info("DELETE/volunteer/" + date + time);

        try{
            boolean success = volunteerService.delete(date, time);
            if (success){
                return new ResponseEntity<>(HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e){
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
