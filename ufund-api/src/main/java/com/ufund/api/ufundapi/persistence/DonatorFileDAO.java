package com.ufund.api.ufundapi.persistence;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

// Colin Cannell


/**
 * Donator Data Access Object
 */
@Component
public class DonatorFileDAO implements DonatorDAO{
    HashMap<String, Donator> donators;
    private ObjectMapper objectMapper;
    private String filename;

    /**
     * Constructor for DonatorFileDAO
     * @param filename The name of the file
     * @param objMapper The {@link ObjectMapper object mapper}
     */
    public DonatorFileDAO(@Value("${donator.file}") String filename, ObjectMapper objMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        load();
    }

    /*
     * Load the donators from the file
     * @throws IOException if an issue with underlying storage
     */
    private void load() throws IOException {
        File file = new File(filename
        );
        if (file.exists()) {
            donators = objectMapper.readValue(file, objectMapper.getTypeFactory().constructMapType(HashMap.class, String.class, Donator.class));
        } else {
            donators = new HashMap<>();
        }
    }

    /*
     * Save the donators to the file
     * @throws IOException if an issue with underlying storage
     */
    private void save() throws IOException {
        objectMapper.writeValue(new File(filename), donators);
    }

    /**
     * Get the donators
     * @return The donators
     * @throws IOException if an issue with underlying storage
     */
    @Override
    public Donator[] getDonators() throws IOException {
        return donators.values().toArray(new Donator[donators.size()]);
    }

    /**
     * Get a donator
     * @param name The name of the donator
     * @return The donator
     * @throws IOException if an issue with underlying storage
     */
    @Override
    public Donator getDonator(String name) throws IOException {
        return donators.get(name);
    }
    
    /**
     * Update a donator
     * @param name The name of the donator
     * @param donation The donation amount
     * @throws IOException if an issue with underlying storage
     */
    @Override
    public void updateDonator(String name, Double donation) throws IOException {
        Donator donator = donators.get(name);
        if (donator == null) {
            donator = new Donator(name, donation);
        } else {
            donator.setDonations(donator.getDonations() + donation);
        }
        donators.put(name, donator);
        save();

        synchronized (donators) {
            donators = new HashMap<>();
            updateDonator(name, donation);
        }
    }
}