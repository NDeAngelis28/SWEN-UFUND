package com.ufund.api.ufundapi.model;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a User entity
 * 
 * @author Travis Brown (tmb5932)
 */
public class User {
    // Package private for tests
    static final String STRING_FORMAT = "User [username=%s, basket=%s]";

    @JsonProperty("username")
    private String username;
    @JsonProperty("basket")
    private HashMap<String, Integer> basket;

    /**
     * Create a need with the given username, cost, quantity, type, and description
     * 
     * @param username    The username of the need
     * @param cost        The cost of the need
     * @param quantity    The quantity of the need
     * @param type        The type of the need
     * @param description The description of the need
     * 
     *                    {@literal @}JsonProperty is used in serialization and
     *                    deserialization of the JSON object to the Java object in
     *                    mapping the fields. If a field is not provided in the JSON
     *                    object, the Java field gets the default Java value, i.e. 0
     *                    for int
     */
    public User(@JsonProperty("username") String username, @JsonProperty("basket") Map<String, Integer> basket) {
        this.username = username;
        this.basket = (HashMap<String, Integer>) basket;
    }

    /**
     * Sets the username of the user
     * 
     * @param username The username of the user
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the username of the user
     * 
     * @return The username of the user
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the basket of the user
     * 
     * @param basket The basket hashmap of the user
     */
    public void setBasket(Map<String, Integer> basket) {
        this.basket = (HashMap<String, Integer>) basket;
    }

    /**
     * Retrieves the basket of the user
     * 
     * @return The basket of the user
     */
    public Map<String, Integer> getBasket() {
        return basket;
    }

    /**
     * Adds a need and an amount to the users funding basket
     * 
     * @param need   The need being added to the funding basket
     * @param amount The amount of the need being added
     * @return True if successfully added, false if it already is in the basket
     */
    public boolean addToBasket(Need need, int amount) {
        if (basket.containsKey(need.getName()))
            return false;
        else {
            basket.put(need.getName(), amount);
            return true;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, username, basket.toString());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof User) {
            User nObj = (User) obj;
            return nObj.username.equals(this.username) && nObj.basket.equals(this.basket);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        // Minimizing collisions using prime numbers
        int result = 17;
        result = 31 * result + (username == null ? 0 : username.hashCode());
        result = 31 * result + (basket == null ? 0 : basket.hashCode());
        return result;
    }
}
