package com.ufund.api.ufundapi.persistence;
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
    HashMap<String, Donator> donators;
    private ObjectMapper objectMapper;
    private String filename;


    public DonatorFileDAO(@Value("${donator.file}") String filename, ObjectMapper objMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        load();
    }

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
    public Donator getDonator(String name) throws IOException {
        return donators.get(name);
    }
    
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
    }
}