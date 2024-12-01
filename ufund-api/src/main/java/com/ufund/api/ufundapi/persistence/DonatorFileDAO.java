package com.ufund.api.ufundapi.persistence;

import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.HashMap;

// Colin Cannell
// Nick DeAngelis

/**
 * Donator Data Access Object
 */
@Component
public class DonatorFileDAO implements DonatorDAO {
    HashMap<String, Donator> donators;
    private ObjectMapper objectMapper;
    private String filename;

    /**
     * Constructor for DonatorFileDAO
     * 
     * @param filename  The name of the file
     * @param objMapper The {@link ObjectMapper object mapper}
     */
    public DonatorFileDAO(@Value("${donations.file}") String filename, ObjectMapper objMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        load();
    }

    /*
     * Load the donators from the file
     * 
     * @throws IOException if an issue with underlying storage
     */
    public void load() throws IOException {
        donators = new HashMap<>();

        Donator[] donatorData = objectMapper.readValue(new File(filename), Donator[].class);

        for (Donator donator : donatorData) {
            this.donators.put(donator.getName(), donator);
        }
    }

    /*
     * Save the donators to the file
     * 
     * @throws IOException if an issue with underlying storage
     */
    private boolean save() throws IOException {
        Donator[] donatorData = getDonators();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.writeValue(new File(filename), donatorData);
        return true;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Donator[] getDonators() throws IOException {
        synchronized (donators) {
            return donators.values().toArray(new Donator[donators.size()]);
        }

    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Donator getDonator(String name) throws IOException {
        synchronized (donators) {
            return donators.get(name);
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public void updateDonator(String name, Double donation) throws IOException {
        synchronized (donators) {
            Donator donator = donators.get(name);
            if (donator == null) {
                donator = new Donator(name, donation);
                donators.put(name, donator);
            } else {
                donator.setDonations(donator.getDonations() + donation);
                donators.replace(name, donator);
            }
            save();
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public double getTotalDonationAmount() {
        double total = 0;
        synchronized (donators) {
            for (Donator donator : donators.values()) {
                total += donator.getDonations();
            }
        }
        return total;
    }
}