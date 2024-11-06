package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.VolunteerBlock;

/**
 * Implements functionality for JSON file-based persistance for Needs
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of
 * this class and injects the instance into other classes as needed
 * 
 * @author Nick DeAngelis ndd7026@rit.edu
 */
@Component
public class VolunteerBlockFileDAO implements VolunteerBlockDAO {
    // Local cache of block objects, to avoid reading from file each time
    ArrayList<VolunteerBlock> blocks;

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
    public VolunteerBlockFileDAO(@Value("${volunteer.file}") String filename, ObjectMapper objMapper)
            throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        load(); // loads blocks from file
    }

    /**
     * Loads {@linkplain VolunteerBlock blocks} from the JSON file into the
     * ArrayList
     *
     * @return true if the file was successfully read
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        blocks = new ArrayList<VolunteerBlock>();

        // Deserializes the JSON objects from the file to an array of blocks
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        VolunteerBlock[] blockArray = objectMapper.readValue(new File(filename), VolunteerBlock[].class);

        for (VolunteerBlock block : blockArray) {
            blocks.add(block);
        }
        return true;
    }

    /**
     * Saves the {@linkplain VolunteerBlock} from the ArrayList into the file as an
     * array
     * of JSON objects
     * 
     * @return true if the {@link VolunteerBlock blocks} were successfully written
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        VolunteerBlock[] blockArray = getBlocksArray();

        // Formats the JSON writer, so the data file is organized
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        // Serializes the Block objects to JSON objects
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        objectMapper.writeValue(new File(filename), blockArray);
        return true;
    }

    /**
     * Creates array of {@linkplain VolunteerBlock blocks} from the ArrayList
     * 
     * @return The array of {@link VolunteerBlock blocks}. May be empty
     */
    private VolunteerBlock[] getBlocksArray() {
        VolunteerBlock[] blockArray = new VolunteerBlock[blocks.size()];

        int counter = 0;
        for (VolunteerBlock block : blocks) {
            blockArray[counter++] = block;
        }

        return blockArray;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public VolunteerBlock createBlock(VolunteerBlock block) throws IOException {
        synchronized (blocks) {
            if (blocks.contains(block)) {
                return null;
            }
            blocks.add(block);
            save(); // May throw IOException
            return block;
        }
    }

    @Override
    public boolean removeVolunteerSignUp(int blockTimeKey, User user) throws IOException {
        synchronized (blocks) {
            if (blocks.containsKey(blockTimeKey)) {
                VolunteerBlock block = blocks.get(blockTimeKey);
                if (!block.isSignedUp(user.getUsername())) {
                    return false;
                }
                block.removeVolunteerSignUp(user.getUsername());
            } else {
                return false;
            }
            return save();
        }
    }
}
