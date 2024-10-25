package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.ufund.api.ufundapi.model.Need;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Implements functionality for JSON file-based persistance for Needs
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of
 * this class and injects the instance into other classes as needed
 * 
 * @author Travis Brown (tmb5932)
 * @author Nick DeAngelis ndd7026@rit.edu
 * @author Alexander Ruffini (aar4896)
 */
@Component
public class CupboardFileDAO implements CupboardDAO {
    // Local cache of Need objects, to avoid reading from file each time
    HashMap<String, Need> needs;

    // Provides conversion between Need objects and JSON text format
    private ObjectMapper objectMapper;

    // Filename to read from and write to
    private String filename;

    /**
     * Creates a Cupboard File Data Access Object
     * 
     * @param filename     Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization
     *                     and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public CupboardFileDAO(@Value("${cupboard.file}") String filename, ObjectMapper objMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        load(); // loads needs from file
    }

    /**
     * Loads {@linkplain Need needs} from the JSON file into the hashmap
     *
     * @return true if the file was successfully read
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        needs = new HashMap<>();

        // Deserializes the JSON objects from the file to an array of needs
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        Need[] needArray = objectMapper.readValue(new File(filename), Need[].class);

        for (Need need : needArray) {
            needs.put(need.getName(), need);
        }
        return true;
    }

    /**
     * Creates array of all {@linkplain Need needs} from the hashmap
     * 
     * @return The array of {@link Need needs}. May be empty
     */
    private Need[] getNeedsArray() {
        return getNeedsArray(null);
    }

    /**
     * Creates array of {@linkplain Need needs} from the hashmap for any
     * {@linkplain Need needs} names that contain passed in string
     * 
     * @param containsText the text to check each name with. If null, return all
     *                     {@linkplain Need needs} in the hashmap
     * @return The array of {@link Need needs}. May be empty
     */
    private Need[] getNeedsArray(String containsText) {
        ArrayList<Need> needArrayList = new ArrayList<>();

        for (Need need : needs.values()) {
            if (containsText == null || containsText.equals("") || need.getName().contains(containsText)) {
                needArrayList.add(need);
            }
        }

        Need[] needArray = new Need[needArrayList.size()];
        needArrayList.toArray(needArray);
        return needArray;
    }

    /**
     * Creates array of {@linkplain Need needs} from the hashmap for any
     * {@linkplain Need needs} types that contain passed in string
     * 
     * @param containsText the text to check each name with. If null, return all
     *                     {@linkplain Need needs} in the hashmap
     * @return The array of {@link Need needs}. May be empty
     */
    private Need[] getNeedsTypeArray(String containsText) {
        ArrayList<Need> needArrayList = new ArrayList<>();

        for (Need need : needs.values()) {
            if (containsText.equals("") || need.getType().contains(containsText)) {
                needArrayList.add(need);
            }
        }

        Need[] needArray = new Need[needArrayList.size()];
        needArrayList.toArray(needArray);
        return needArray;
    }

    /**
     * Saves the {@linkplain Need needs} from the hashmap into the file as an array
     * of JSON objects
     * 
     * @return true if the {@link Need needs} were successfully written
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Need[] needArray = getNeedsArray();

        // Formats the JSON writer, so the data file is organized
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        // Serializes the Need objects to JSON objects
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        objectMapper.writeValue(new File(filename), needArray);
        return true;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need[] getNeeds() {
        synchronized (needs) {
            return getNeedsArray();

        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need[] findNeeds(String containsText) {
        synchronized (needs) {
            return getNeedsArray(containsText);
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need[] findNeedsType(String containsText) {
        synchronized (needs) {
            return getNeedsTypeArray(containsText);
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need getNeed(String name) {
        synchronized (needs) {
            return needs.get(name);
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need createNeed(Need need) throws IOException {
        synchronized (needs) {
            if (needs.containsKey(need.getName())) {
                return null;
            }
            needs.put(need.getName(), need);
            save(); // May throw IOException
            return need;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public Need updateNeed(Need need) throws IOException {
        synchronized (needs) {
            if (needs.containsKey(need.getName())) {
                if (need.getQuantity() == 0) {
                    needs.remove(need.getName());
                } else {
                    needs.put(need.getName(), need);
                }
                save();
                return need;
            } else {
                return null;
            }
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean deleteNeed(String name) throws IOException {
        synchronized (needs) {
            if (needs.containsKey(name)) {
                needs.remove(name);
                return save();
            } else {
                return false;
            }
        }
    }
}
