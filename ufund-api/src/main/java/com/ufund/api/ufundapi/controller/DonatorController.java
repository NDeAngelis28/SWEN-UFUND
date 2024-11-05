package com.ufund.api.ufundapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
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
        try {
            Donator donator = donatorService.getDonator(name);
            if (donator == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }else{
                return new ResponseEntity<>(donator, HttpStatus.OK);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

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
        try {
            Donator[] donators = donatorService.getDonators();
            return new ResponseEntity<>(donators, HttpStatus.OK);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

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




}