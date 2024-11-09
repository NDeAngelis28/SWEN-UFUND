package com.ufund.api.ufundapi.service;

import java.io.IOException;

import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.CupboardDAO;

/**
 * Handles the CupboardController requests for the Cupboard resources
 * 
 * @author Travis Brown (tmb5932)
 */
@Component
public class CupboardService {
    private CupboardDAO cupboardDAO;

    /**
     * Constructor for the Cupboard Service Object. It is the intermediate between
     * the Controller and the FileDAO.
     * 
     * @param cupboardDAO The {@link CupboardDAO Cupboard Data Access Object} to
     *                    perform CRUD operations <br>
     *                    This dependency is injected by the Spring Framework
     */
    public CupboardService(CupboardDAO cupboardDAO) {
        this.cupboardDAO = cupboardDAO;
    }

    /**
     * Calls cupboardDAO to create and save a {@linkplain Need need}
     * 
     * @param need {@linkplain Need need} object to be created and saved
     *
     * @return new {@link Need need} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need createNeed(Need need) throws IOException {
        return cupboardDAO.createNeed(need);
    }

    /**
     * Calls cupboardDAO to update and save a {@linkplain Need need}
     * 
     * @param {@link Need need} object to be updated and saved
     * 
     * @return updated {@link Need need} if successful, null if
     *         {@link Need need} could not be found
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    public Need updateNeed(Need need) throws IOException {
        return cupboardDAO.updateNeed(need);
    }

    /**
     * Calls the cupboardDAO to find all needs containing a certain text
     * 
     * @param containsText The text to match against
     * 
     * @return An array of {@link Need needs} whose names contains the given text,
     *         may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need[] findNeeds(String containsText) throws IOException {
        return cupboardDAO.findNeeds(containsText);
    }

    /**
     * Calls cupboardDAO to delete a {@linkplain Need need} with the given name
     * 
     * @param name The name of the {@link Need need}
     * 
     * @return true if the {@link Need need} was deleted
     *         <br>
     *         false if need with the given name does not exist
     * 
     * @throws IOException if underlying storage cannot be accessed
     */
    public boolean deleteNeed(String name) throws IOException {
        return cupboardDAO.deleteNeed(name);
    }

    /**
     * Calls cupbaordDAO to retrieve a {@linkplain Need need} with the given name
     * 
     * @param name The name of the {@link Need need} to get
     * 
     * @return a {@link Need need} object with the matching name
     *         <br>
     *         null if no {@link Need need} with a matching name is found
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need getNeed(String name) throws IOException {
        return cupboardDAO.getNeed(name);
    }

    /**
     * Calls cupboardDAO to retrieve all {@linkplain Need needs}
     * 
     * @return An array of {@link Need need} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need[] getNeeds() throws IOException {
        return cupboardDAO.getNeeds();
    }

    /**
     * Calls the cupboardDAO to find all needs with type containing a certain text
     * 
     * @param containsText The text to match type against
     * 
     * @return An array of {@link Need needs} whose type contains the given text,
     *         may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need[] findNeedsType(String containsText) throws IOException {
        return cupboardDAO.findNeedsType(containsText);
    }
   

}
