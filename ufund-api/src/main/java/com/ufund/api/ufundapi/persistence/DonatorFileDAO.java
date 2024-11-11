package com.ufund.api.ufundapi.persistence;
<<<<<<< HEAD
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

@Component
public class DonatorFileDAO implements DonatorDAO{
=======

import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.HashMap;

// Colin Cannell

/**
 * Donator Data Access Object
 */
@Component
public class DonatorFileDAO implements DonatorDAO {
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    HashMap<String, Donator> donators;
    private ObjectMapper objectMapper;
    private String filename;

<<<<<<< HEAD

    public DonatorFileDAO(@Value("${donator.file}") String filename, ObjectMapper objMapper) throws IOException {
=======
    /**
     * Constructor for DonatorFileDAO
     * 
     * @param filename  The name of the file
     * @param objMapper The {@link ObjectMapper object mapper}
     */
    public DonatorFileDAO(@Value("${donations.file}") String filename, ObjectMapper objMapper) throws IOException {
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
        this.filename = filename;
        this.objectMapper = objMapper;
        load();
    }

<<<<<<< HEAD
    private void load() throws IOException {
        File file = new File(filename
        );
        if (file.exists()) {
            donators = objectMapper.readValue(file, objectMapper.getTypeFactory().constructMapType(HashMap.class, String.class, Donator.class));
        } else {
            donators = new HashMap<>();
        }
    }

    private void save() throws IOException {
        objectMapper.writeValue(new File(filename), donators);
    }

    @Override
    public Donator[] getDonators() throws IOException {
        return donators.values().toArray(new Donator[donators.size()]);
    }

    @Override
    public Donator[] findDonators(String containsText) throws IOException {
        ArrayList<Donator> matches = new ArrayList<>();
        for (Donator donator : donators.values()) {
            if (donator.getName().contains(containsText)) {
                matches.add(donator);
            }
        }
        return matches.toArray(new Donator[matches.size()]);
    }

    @Override
    public Donator getDonator(String name) throws IOException {
        return donators.get(name);
    }

    @Override
    public Donator createDonator(Donator donator) throws IOException {
        if (donators.containsKey(donator.getName())) {
            return null;
        }
        donators.put(donator.getName(), donator);
        save();
        return donator;
    }

    @Override
    public Donator updateDonator(Donator donator) throws IOException {
        if (!donators.containsKey(donator.getName())) {
            return null;
        }
        donators.put(donator.getName(), donator);
        save();
        return donator;
    }

    @Override
    public Donator deleteDonator(Donator donator) throws IOException {
        if (!donators.containsKey(donator.getName())) {
            return null;
        }
        donators.remove(donator.getName());
        save();
        return donator;
    }

=======
    /*
     * Load the donators from the file
     * 
     * @throws IOException if an issue with underlying storage
     */
    public void load() throws IOException {
        donators = new HashMap<>();

        Donator[] donators = objectMapper.readValue(new File(filename), Donator[].class);

        for (Donator donator : donators) {
            this.donators.put(donator.getName(), donator);
        }
    }

    /*
     * Save the donators to the file
     * 
     * @throws IOException if an issue with underlying storage
     */
    private boolean save() throws IOException {
        Donator[] donators = getDonators();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.writeValue(new File(filename), donators);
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
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
}