package com.ufund.api.ufundapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
<<<<<<< HEAD
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
=======
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
import java.util.logging.Logger;
import java.util.logging.Level;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.ufund.api.ufundapi.model.Donator;
import com.ufund.api.ufundapi.service.DonatorService;

@RestController
@RequestMapping("donator")
public class DonatorController {
    public static final Logger LOG = Logger.getLogger(DonatorController.class.getName());
    private DonatorService donatorService;

    public DonatorController(DonatorService donatorService) {
        this.donatorService = donatorService;
    }

<<<<<<< HEAD
    @PostMapping
    public ResponseEntity<Donator> createDonator(@RequestBody Donator donator) {
        LOG.info("POST /donator");
        try {
            HttpStatus status = donatorService.createDonator(donator);
            return new ResponseEntity<>(status);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<Donator> getDonator(@RequestParam String name) {
        LOG.info("GET /donator?name=" + name);
=======
    /*
     * Get a donator by name
     * 
     * @param name The name of the donator
     * 
     * @return The donator
     * 
     * @throws IOException if an issue with underlying storage
     */
    @GetMapping("{name}")
    public ResponseEntity<Donator> getDonator(@PathVariable String name) {
        LOG.info("GET /donator/" + name);
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
        try {
            Donator donator = donatorService.getDonator(name);
            if (donator == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
<<<<<<< HEAD
            }else{
=======
            } else {
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
                return new ResponseEntity<>(donator, HttpStatus.OK);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

<<<<<<< HEAD
    @PutMapping
    public ResponseEntity<Donator> updateDonator(@RequestBody Donator donator) {
        LOG.info("PUT /donator");
        try {
            HttpStatus status = donatorService.updateDonator(donator);
            return new ResponseEntity<>(status);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping
    public ResponseEntity<Donator> deleteDonator(@RequestBody Donator donator) {
        LOG.info("DELETE /donator");
        try {
            HttpStatus status = donatorService.deleteDonator(donator);
            return new ResponseEntity<>(status);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("all")
    public ResponseEntity<Donator[]> getDonators() {
        LOG.info("GET /donator/all");
=======
    /*
     * Get all donators
     * 
     * @return The donators
     * 
     * @throws IOException if an issue with underlying storage
     */
    @GetMapping("")
    public ResponseEntity<Donator[]> getDonators() {
        LOG.info("GET /donator");
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
        try {
            Donator[] donators = donatorService.getDonators();
            return new ResponseEntity<>(donators, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
<<<<<<< HEAD

    @GetMapping("find")
    public ResponseEntity<Donator[]> findDonators(@RequestParam String containsText) {
        LOG.info("GET /donator/find?containsText=" + containsText);
        try {
            Donator[] donators = donatorService.findDonators(containsText);
            return new ResponseEntity<>(donators, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }




=======
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
}