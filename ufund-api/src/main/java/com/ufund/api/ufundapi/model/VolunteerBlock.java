package com.ufund.api.ufundapi.model;

import java.sql.Date;
import java.util.Arrays;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a VolunteerBlock entity
 * 
 * @author Nick DeAngelis ndd7026
 */
public class VolunteerBlock {
    // Package private for tests
    static final String STRING_FORMAT = "Need [name=%s, cost=%f, quantity=%d, type=%s, description=%s]";

    @JsonProperty("date")
    private Date date;
    @JsonProperty("startTime")
    private int startTime;
    @JsonProperty("maxVols")
    private int maxVols;
    @JsonProperty("signedUp")
    private User[] signedUp;

    /**
     * Create a volunteer block with the given parameters
     * 
     * @param date        The name of the need
     * @param time        The cost of the need
     * @param maxVols     The quantity of the need
     * @param signedUp    The type of the need
     * 
     *                    {@literal @}JsonProperty is used in serialization and
     *                    deserialization of the JSON object to the Java object in
     *                    mapping the fields. If a field is not provided in the JSON
     *                    object, the Java field gets the default Java value, i.e. 0
     *                    for int
     */
    public VolunteerBlock(@JsonProperty("date") Date date, @JsonProperty("startTime") int startTime,
            @JsonProperty("maxVols") int maxVols, @JsonProperty("signedUp") User[] signedUp){
        this.date = date;
        this.startTime = startTime;
        this.maxVols = maxVols;
        this.signedUp = signedUp;
    }

    /**
     * Sets the date of the volunteer time
     * 
     * @param date The date of the volunteer time
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Retrieves the date of the block time 
     * 
     * @return The date of the block
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the start time of the block
     * 
     * @param startTime the start time of the block
     */
    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    /**
     * Retrieves the start time of the block
     * 
     * @return The start time of the block
     */
    public double getStartTime() {
        return startTime;
    }

    /**
     * Sets the maximum volunteers allowed for a block
     * 
     * @param maxVols Max amount of volunteers
     */
    public void setMaxVols(int maxVols) {
        this.maxVols = maxVols;
    }

    /**
     * Retrieves the maximum volunteers allowed for a block
     * 
     * @return The max volunteers
     */
    public int getMaxVols() {
        return maxVols;
    }

    /**
     * Sets the users signed up for the block 
     * 
     * @param signedUp The users signed up for the block 
     */
    public void setSignedUp(User[] signedUp) {
        this.signedUp = signedUp;
    }

    /**
     * Retrieves users signed up for the block
     * 
     * @return The users signed up for the block
     */
    public User[] getSignedUp() {
        return signedUp;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, date, startTime, maxVols, signedUp);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof VolunteerBlock) {
            VolunteerBlock nObj = (VolunteerBlock) obj;
            return nObj.date.equals(this.date) && nObj.startTime == this.startTime && nObj.maxVols == this.maxVols
                    && Arrays.equals(nObj.signedUp, this.signedUp);
        } else {
            return false;
        }
    }
}
