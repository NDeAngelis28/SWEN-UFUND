package com.ufund.api.ufundapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
        try {
            Donator donator = donatorService.getDonator(name);
            if (donator == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(donator, HttpStatus.OK);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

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
        try {
            Donator[] donators = donatorService.getDonators();
            return new ResponseEntity<>(donators, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Get total $ amount of donations
     * 
     * @return double; amount of donations
     * 
     * @throws IOException if an error with storage
     */
    @GetMapping("total")
    public ResponseEntity<Double> getTotalDonationAmount(){
        LOG.info("GET /donator/total");
        try {
            Double total = donatorService.getTotalDonationAmount();
            return new ResponseEntity<Double>(total, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}