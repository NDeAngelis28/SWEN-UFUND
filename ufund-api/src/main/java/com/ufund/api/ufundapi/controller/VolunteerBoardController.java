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
     *         HTTP status
     *         of 201 (CREATED) <br>
     *         ResponseEntity with HTTP status of 409 (CONFLICT) if
     *         {@link VolunteerBlock
     *         block} object already exists<br>
     *         ResponseEntity with HTTP status of 500 (INTERNAL_SERVER_ERROR)
     *         otherwise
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
}