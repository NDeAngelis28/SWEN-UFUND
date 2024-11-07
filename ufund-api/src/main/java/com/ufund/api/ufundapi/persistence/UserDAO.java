package com.ufund.api.ufundapi.persistence;

import java.util.HashMap;

import java.io.IOException;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;

/**
 * Interface for User object persistence
 * 
 * @author Travis Brown (tmb5932)
 */
public interface UserDAO {

    /**
     * Logs in the User
     * 
     * @param username the username of the user
     * @return True if User was successfully logged in, false otherwise.
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean logIn(String username) throws IOException;

    /**
     * Signs up new User, and logs them in
     * 
     * @param username the username of the new user
     * @return True if User was successfully created and logged in, false otherwise.
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean signUp(String username) throws IOException;

    /**
     * Logs currently logged in User out
     * 
     * @return true if user successfully logged out
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean logOut() throws IOException;

    /**
     * Creates and saves a {@linkplain Need need} to the users basket
     * 
     * @param need {@linkplain Need need} object to be added to basket and saved
     *
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean addToBasket(Need need) throws IOException;

    /**
     * Gets the currently signed in {@linkplain User user}
     * 
     * @return the user signed in currently, null if no user signed in
     */
    User getUser();

    /**
     * Retrieves all {@linkplain Need needs in basket}
     * 
     * @return An array of {@link Need need} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    HashMap<String, Integer> getBasket() throws IOException;

    /**
     * Deletes a {@linkplain Need need} from the users basket
     * 
     * @param name The name of the {@link Need need} to delete
     * 
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean deleteNeed(String name) throws IOException;

    /**
     * Updates a {@linkplain Need needs} amount to buy in the users basket
     * 
     * @param need The need in the user's basket to update
     * 
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean updateBasketNeedAmount(Need need) throws IOException;

    /**
     * Clears all {@linkplain Need needs} from the users basket
     * 
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean clearBasket() throws IOException;

    /**
     * Updates the quantity of a {@linkplain Need need} in the basket
     * 
     * @param need The Need being updated
     * 
     * @return true if the update is successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean editBasketNeed(Need need) throws IOException;
}
