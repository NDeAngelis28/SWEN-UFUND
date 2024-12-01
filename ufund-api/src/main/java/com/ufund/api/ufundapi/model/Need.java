package com.ufund.api.ufundapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a Need entity
 * 
 * @author Travis Brown (tmb5932)
 */
public class Need {
    // Package private for tests
    static final String STRING_FORMAT = "Need [name=%s, cost=%f, quantity=%d, type=%s, description=%s]";

    @JsonProperty("name")
    private String name;
    @JsonProperty("cost")
    private double cost;
    @JsonProperty("quantity")
    private int quantity;
    @JsonProperty("type")
    private String type;
    @JsonProperty("description")
    private String description;

    /**
     * Create a need with the given name, cost, quantity, type, and description
     * 
     * @param name        The name of the need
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
    public Need(@JsonProperty("name") String name, @JsonProperty("cost") double cost,
            @JsonProperty("quantity") int quantity, @JsonProperty("type") String type,
            @JsonProperty("description") String description) {
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
        this.type = type;
        this.description = description;
    }

    /**
     * Sets the name of the need
     * 
     * @param name The name of the need
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the name of the need
     * 
     * @return The name of the need
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the cost of the need
     * 
     * @param cost The cost of the need
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Retrieves the cost of the need
     * 
     * @return The cost of the need
     */
    public double getCost() {
        return cost;
    }

    /**
     * Sets the quantity of the need
     * 
     * @param quantity The quantity of the need
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Retrieves the quantity of the need
     * 
     * @return The quantity of the need
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the type of the need
     * 
     * @param type The type of the need
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Retrieves the type of the need
     * 
     * @return The type of the need
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the description of the need
     * 
     * @param description The description of the need
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retrieves the description of the need
     * 
     * @return The description of the need
     */
    public String getDescription() {
        return description;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, name, cost, quantity, type, description);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Need) {
            Need nObj = (Need) obj;
            return nObj.name.equals(this.name) && nObj.cost == this.cost && nObj.quantity == this.quantity
                    && nObj.type.equals(this.type) && nObj.description.equals(this.description);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        // Minimizing collisions using prime numbers
        int result = 17;
        result = 31 * result + (name == null ? 0 : name.hashCode());
        long costBits = Double.doubleToLongBits(cost);
        result = 31 * result + (int) (costBits ^ (costBits >>> 32));
        result = 31 * result + quantity;
        result = 31 * result + (type == null ? 0 : type.hashCode());
        result = 31 * result + (description == null ? 0 : description.hashCode());
        return result;
    }
}
