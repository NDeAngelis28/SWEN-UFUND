package com.ufund.api.ufundapi.service;

import java.io.IOException;

import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.VolunteerBlock;
import com.ufund.api.ufundapi.persistence.VolunteerBlockDAO;

/**
 * Handles the VolunteerController requests for the VolunteerBoard resources
 * 
 * @author Nick DeAngelis ndd7026
 * @author Travis Brown tmb5932
 */
@Component
public class VolunteerService {
    private VolunteerBlockDAO volunteerBlockDAO;
    private UserService userService;

    /**
     * Constructor for the Volunteer Service Object. It is the intermediate between
     * the Controller and the FileDAO.
     * 
     * @param volunteerBlockDAO The {@link volunteerBlockDAO Volunteer Board Data
     *                          Access Object} to perform CRUD operations <br>
     *                          This dependency is injected by the Spring Framework
     */
    public VolunteerService(VolunteerBlockDAO volunteerBlockDAO, UserService userService) {
        this.userService = userService;
        this.volunteerBlockDAO = volunteerBlockDAO;
    }

    /**
     * Calls volunteerBlockDAO to create and save a {@linkplain VolunteerBlock
     * block}
     * 
     * @param block {@linkplain VolunteerBlock block} object to be created and saved
     *
     * @return new {@link VolunteerBlock block} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public VolunteerBlock createBlock(VolunteerBlock block) throws IOException {
        // Catch invalid volunteer block details
        if (block.getMaxVols() < 1 || block.getStartTime() < 0 || block.getStartTime() > 23) {
            return null;
        }
        return volunteerBlockDAO.createBlock(block);
    }

    /**
     * Calls volunteerBlockDAO to remove a volunteer from a
     * {@linkplain VolunteerBlock block}
     * 
     * @param block {@linkplain VolunteerBlock block} to remove volunteer from
     *
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean removeVolunteerSignUp(int blocktime) throws IOException {
        User user = userService.getUser();
        if (user == null) {
            return false;
        }
        return volunteerBlockDAO.removeVolunteerSignUp(blocktime, user.getUsername());
    }

    /**
     * Updates the information of a {@linkplain VolunteerBlock volunteer block}
     * 
     * @param block the volunteer blocks new information
     * @return the updated block if successful, null otherwise
     * @throws IOException if an issue with underlying storage
     */
    public VolunteerBlock updateVolunteerBlock(VolunteerBlock block) throws IOException {
        return volunteerBlockDAO.updateVolunteerBlock(block);
    }

    /**
     * Returns all {@linkplain VolunteerBlock volunteer blocks}
     *
     * @return the array of volunteerblock, may be empty array
     * 
     * @throws IOException if an issue with underlying storage
     */
    public VolunteerBlock[] getAllVolunteerBlocks() throws IOException {
        return volunteerBlockDAO.getAllVolunteerBlocks();
    }

    /**
     * Returns all volunteers signed up for a specific {@linkplain VolunteerBlock
     * volunteer block}
     *
     * @return the array of user usernames (may be empty) if successful, null if the
     *         volunteerblock does not exist
     * 
     * @throws IOException if an issue with underlying storage
     */
    public String[] getVolunteersFromBlock(int timekey) throws IOException {
        return volunteerBlockDAO.getVolunteersFromBlock(timekey);
    }

    /**
     * Calls volunteerBlockDAO to sign up a volunteer to a
     * {@linkplain VolunteerBlock block}
     * 
     * @param block {@linkplain VolunteerBlock block} to add volunteer to
     *
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean volunteerSignUp(int blocktime) throws IOException {
        User user = userService.getUser();
        if (user == null) {
            return false;
        }
        return volunteerBlockDAO.volunteerSignUp(blocktime, user.getUsername());
    }

    /**
     * Gets all {@linkplain VolunteerBlock blocks} that have the current logged in
     * user signed up for them
     *
     * @return An array of volunteerblocks if there is a logged in user, null
     *         otherwise (Array may be empty)
     * 
     * @throws IOException if an issue with underlying storage
     */
    public VolunteerBlock[] getUserBlocks() throws IOException {
        User user = userService.getUser();
        if (user == null) {
            return null;
        }
        return volunteerBlockDAO.getUserBlocks(user.getUsername());
    }

    public boolean delete(int date, int time) throws IOException{
        var id = date*100 + time;
        return volunteerBlockDAO.delete(id);

    }
}
