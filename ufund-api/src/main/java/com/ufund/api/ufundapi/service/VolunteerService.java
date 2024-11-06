package com.ufund.api.ufundapi.service;

import java.io.IOException;

import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.VolunteerBlock;
import com.ufund.api.ufundapi.persistence.VolunteerBlockDAO;

/**
 * Handles the VolunteerController requests for the VolunteerBoard resources
 * 
 * @author Nick DeAngelis ndd7026
 */
@Component
public class VolunteerService {
    private VolunteerBlockDAO volunteerBlockDAO;
    private UserService userService;

    /**
     * Constructor for the Volunteer Service Object. It is the intermediate between
     * the Controller and the FileDAO.
     * 
     * @param volunteerBlockDAO The {@link VolunteerBlockDAO Volunteer Board Data
     *                          Access Object} to
     *                          perform CRUD operations <br>
     *                          This dependency is injected by the Spring Framework
     *
     * @param volunteerBlockDAO The {@link UserService UserService} to
     *                          get User information <br>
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
        return volunteerBlockDAO.removeVolunteerSignUp(blocktime, userService.getUser());
    }
}