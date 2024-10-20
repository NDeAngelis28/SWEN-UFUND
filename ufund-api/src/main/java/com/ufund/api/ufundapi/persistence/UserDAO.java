package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.Need;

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
    boolean LogIn(String username) throws IOException;

    /**
     * Signs up new User
     * 
     * @param username the username of the new user
     * @return True if User was successfully created and logged in, false otherwise.
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean SignUp(String username) throws IOException;

    /**
     * Logs User out
     * 
     * @return true if user successfully logged out
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean LogOut() throws IOException;

    /**
     * Creates and saves a {@linkplain Need need} to the users basket
     * 
     * @param need {@linkplain Need need} object to be added to basket and saved
     *
     * @return true if successful, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    boolean AddToBasket(Need need) throws IOException;
}
