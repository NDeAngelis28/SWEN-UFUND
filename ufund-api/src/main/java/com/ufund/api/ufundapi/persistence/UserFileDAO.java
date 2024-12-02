package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Implements functionality for JSON file-based persistance for Users
 * 
 * {@literal @}Component Spring annotation instantiates a single instance of
 * this class and injects the instance into other classes as needed
 * 
 * @author Travis Brown (tmb5932)
 */
@Component
public class UserFileDAO implements UserDAO {
    // Local cache of Need objects, to avoid reading from file each time
    HashMap<String, User> users;
    HashMap<String, Integer> basket;
    User user;

    // Provides conversion between Need objects and JSON text format
    private ObjectMapper objectMapper;

    // Filename to read from and write to
    private String filename;

    /**
     * Creates a User File Data Access Object
     * 
     * @param filename     Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization
     *                     and deserialization
     * 
     * @throws IOException when file cannot be accessed or read from
     */
    public UserFileDAO(@Value("${users.file}") String filename, ObjectMapper objMapper) throws IOException {
        this.filename = filename;
        this.objectMapper = objMapper;
        loadUsers();
    }

    /**
     * Loads all users from JSON file
     * 
     * @throws IOException if an issue with underlying storage
     */
    private void loadUsers() throws IOException {
        User[] userArray = objectMapper.readValue(new File(filename), User[].class);
        users = new HashMap<>();
        for (User userData : userArray) {
            users.put(userData.getUsername(), userData);
        }
    }

    /**
     * Loads a specific users basket
     * 
     * @return true if user data is loaded successfully
     * @throws IOException if an issue with underlying storage
     */
    private boolean loadUserData() throws IOException {
        basket = new HashMap<>();
        // Deserializes the JSON objects from the file to an array of users
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        User[] userArray = objectMapper.readValue(new File(filename), User[].class);
        for (User user_data : userArray) {
            if (user_data.getUsername().equals(this.user.getUsername())) {
                this.basket = (HashMap<String, Integer>) user_data.getBasket();
                break;
            }
        }

        return true;
    }

    /**
     * Checks if a specified user exists
     * 
     * @param username the username of the user
     * @return true if user exists, false otherwise
     */
    private boolean userExists(String username) {
        return users.containsKey(username);
    }

    /**
     * Gets array of all users
     * 
     * @return array of all users
     */
    private User[] getAllUsers() {
        ArrayList<User> userArrayList = new ArrayList<>();

        for (User userData : users.values()) {
            userArrayList.add(userData);
        }

        User[] userArray = new User[userArrayList.size()];
        userArrayList.toArray(userArray);
        return userArray;
    }

    /**
     * Saves the {@linkplain User user} basket from the hashmap into the file as a
     * JSON Object
     * 
     * @return true if the {@link User user} was successfully written
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        User[] userArray = getAllUsers();

        // Formats the JSON writer, so the data file is organized
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        // Serializes the Need objects to JSON objects
        // readValue will throw an IOException if there is an issue reading or finding
        // the file
        objectMapper.writeValue(new File(filename), userArray);
        return true;
    }

    /**
     * Updates the user basket and saves
     * 
     * @throws IOException when file cannot be accessed or written to
     */
    private void updateUserData() throws IOException {
        user.setBasket(basket);
        users.replace(user.getUsername(), user);
        save();
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean updateBasketNeedAmount(Need need) throws IOException {
        if (!basket.containsKey(need.getName())) {
            return false;
        }
        basket.replace(need.getName(), need.getQuantity());
        updateUserData();
        return true;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean logIn(String username) throws IOException {
        if (user != null) {
            logOut();
        }
        if (userExists(username)) {
            this.user = users.get(username);
            loadUserData();
            return true;
        } else {
            return false;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean logOut() throws IOException {
        if (user == null) {
            return true;
        }
        updateUserData();
        user = null;
        basket = null;
        return true;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean signUp(String username) throws IOException {
        if (user != null) {
            logOut();
        }
        if (!userExists(username)) {
            basket = new HashMap<>();
            this.user = new User(username, basket);
            users.put(username, user);
            updateUserData();
            return true;
        } else {
            return false;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean addToBasket(Need need) throws IOException {
        if (user == null) {
            return false;
        }
        synchronized (basket) {
            if (basket.containsKey(need.getName())) {
                return false;
            } else {
                basket.put(need.getName(), need.getQuantity());
                updateUserData();
                return true;
            }
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public HashMap<String, Integer> getBasket() {
        if (user == null) {
            return null;
        }
        synchronized (basket) {
            return basket;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public User getUser() {
        return user;
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean deleteNeed(String name) throws IOException {
        if (user == null) {
            return false;
        }
        synchronized (basket) {
            if (basket.containsKey(name)) {
                basket.remove(name);
                updateUserData();
                return true;
            } else {
                return false;
            }
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean clearBasket() throws IOException {
        if (user == null) {
            return false;
        }
        synchronized (basket) {
            basket = new HashMap<>();
            updateUserData();
            return true;
        }
    }

    /**
     ** {@inheritDoc}
     */
    @Override
    public boolean editBasketNeed(Need need) throws IOException {
        if (user == null || !basket.containsKey(need.getName())) {
            return false;
        }
        synchronized (basket) {
            basket.replace(need.getName(), need.getQuantity());
            updateUserData();
            return true;
        }
    }
}
