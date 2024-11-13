package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.ufund.api.ufundapi.model.VolunteerBlock;

/**
 * Implements functionality for JSON file-based persistance for VolunteerBoard
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of
 * this class and injects the instance into other classes as needed
 * 
 * @author Nick DeAngelis ndd7026@rit.edu
 * @author Travis Brown tmb5932
 */
@Component
public class VolunteerBlockFileDAO implements VolunteerBlockDAO {
    // Local cache of block objects, to avoid reading from file each time
    HashMap<Integer, VolunteerBlock> blocksMap; // date-time integer for key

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
        blocksMap = new HashMap<>();

        // Deserializes the JSON objects from the file to an array of blocks
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        VolunteerBlock[] blockArray = objectMapper.readValue(new File(filename), VolunteerBlock[].class);

        for (VolunteerBlock block : blockArray) {
            // create an ID format YYYYMMDDTT
            int id = block.getDate() * 100 + block.getStartTime();
            blocksMap.put(id, block); // put it in the hash map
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
        ArrayList<VolunteerBlock> blockArrayList = new ArrayList<>();

        for (VolunteerBlock block : blocksMap.values()) {
            blockArrayList.add(block);
        }

        VolunteerBlock[] blockArray = new VolunteerBlock[blockArrayList.size()];
        blockArrayList.toArray(blockArray);
        return blockArray;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public VolunteerBlock createBlock(VolunteerBlock block) throws IOException {
        synchronized (blocksMap) {
            if (blocksMap.containsKey(block.getDate() * 100 + block.getStartTime())) {
                return null;
            }
            blocksMap.put(block.getDate() * 100 + block.getStartTime(), block);
            save(); // May throw IOException
            return block;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean removeVolunteerSignUp(int blockTimeKey, String username) throws IOException {
        synchronized (blocksMap) {
            if (blocksMap.containsKey(blockTimeKey)) {
                VolunteerBlock block = blocksMap.get(blockTimeKey);
                if (!block.isSignedUp(username)) {
                    return false;
                }
                block.removeVolunteerSignUp(username);
            } else {
                return false;
            }
            return save();
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public VolunteerBlock updateVolunteerBlock(VolunteerBlock block) throws IOException {
        int timekey = block.getDate() * 100 + block.getStartTime();
        synchronized (blocksMap) {
            if (!blocksMap.containsKey(timekey)) {
                return null;
            }
            VolunteerBlock oldBlock = blocksMap.get(timekey);
            if (oldBlock.getSignedUp() == null || block.getMaxVols() >= oldBlock.getSignedUp().length) {
                block.setSignedUp(oldBlock.getSignedUp());
            } else {
                String[] signedUp = oldBlock.getSignedUp();
                int length = oldBlock.getSignedUp().length - 1;
                int i = 0;
                while (block.getMaxVols() < oldBlock.getSignedUp().length) {
                    oldBlock.removeVolunteerSignUp(signedUp[length - (i++)]);
                }
                block.setSignedUp(oldBlock.getSignedUp());
            }
            blocksMap.replace(timekey, block);
            save();
            return block;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public VolunteerBlock[] getAllVolunteerBlocks() {
        synchronized (blocksMap) {
            return getBlocksArray();
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public String[] getVolunteersFromBlock(int timekey) {
        synchronized (blocksMap) {
            if (!blocksMap.containsKey(timekey)) {
                return null;
            }
            String[] volunteers = blocksMap.get(timekey).getSignedUp();
            if (volunteers == null) {
                return new String[0];
            } else {
                return volunteers;
            }
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean volunteerSignUp(int blockTimeKey, String username) throws IOException {
        synchronized (blocksMap) {
            if (blocksMap.containsKey(blockTimeKey)) {
                VolunteerBlock block = blocksMap.get(blockTimeKey);
                if (block.isSignedUp(username) || block.getMaxVols() <= block.getSignedUp().length) {
                    return false;
                }
                block.volunteerSignUp(username);
            } else {
                return false;
            }
            return save();
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public VolunteerBlock[] getUserBlocks(String username) {
        ArrayList<VolunteerBlock> list = new ArrayList<>();
        for (VolunteerBlock block : blocksMap.values()) {
            if (block.isSignedUp(username)) {
                list.add(block);
            }
        }
        return list.toArray(new VolunteerBlock[list.size()]);
    }

    @Override
    public boolean delete(int id) throws IOException{
        synchronized (blocksMap){
            if (blocksMap.containsKey(id)){
                blocksMap.remove(id);
                return save();
            }else{
                return false;
            }
        }
    }
}
