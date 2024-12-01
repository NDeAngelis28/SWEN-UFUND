package com.ufund.api.ufundapi.model;

import java.util.Arrays;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a VolunteerBlock entity
 * 
 * @author Nick DeAngelis ndd7026
 * @author Travis Brown tmb5932
 */
public class VolunteerBlock {
    // Package private for tests
    static final String STRING_FORMAT = "VolunteerBlock [date=%d, startTime=%d, maxVols=%d, signedUp=%s]";

    @JsonProperty("date")
    private int date;
    @JsonProperty("startTime")
    private int startTime;
    @JsonProperty("maxVols")
    private int maxVols;
    @JsonProperty("signedUp")
    private String[] signedUp;

    /**
     * Create a volunteer block with the given parameters
     * 
     * @param date     The date of the block
     * @param time     The time of the block
     * @param maxVols  The max volunteers allowed for the block
     * @param signedUp The users signed up for the block
     * 
     *                 {@literal @}JsonProperty is used in serialization and
     *                 deserialization of the JSON object to the Java object in
     *                 mapping the fields. If a field is not provided in the JSON
     *                 object, the Java field gets the default Java value, i.e. 0
     *                 for int
     */
    public VolunteerBlock(@JsonProperty("date") int date, @JsonProperty("startTime") int startTime,
            @JsonProperty("maxVols") int maxVols, @JsonProperty("signedUp") String[] signedUp) {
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
    public void setDate(int date) {
        this.date = date;
    }

    /**
     * Retrieves the date of the block time
     * 
     * @return The date of the block
     */
    public int getDate() {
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
    public int getStartTime() {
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
    public void setSignedUp(String[] signedUp) {
        this.signedUp = signedUp;
    }

    /**
     * Retrieves users signed up for the block
     * 
     * @return The users signed up for the block
     */
    public String[] getSignedUp() {
        return signedUp;
    }

    /**
     * Checks if a specific user is signed up for this block
     * 
     * @param username the username to check for
     * 
     * @return true if the username is signed up, false otherwise
     */
    public boolean isSignedUp(String username) {
        for (String vol : signedUp) {
            if (vol.equals(username)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a volunteer from the volunteer block
     * 
     * @param username the user to remove from sign up
     */
    public void removeVolunteerSignUp(String username) {
        String[] temp = new String[signedUp.length - 1];

        int i = 0;
        for (String vol : signedUp) {
            if (!vol.equals(username)) {
                temp[i] = vol;
                i++;
            }
        }
        this.signedUp = temp;
    }

    /**
     * Signs up a volunteer to the block
     *
     * @param username the user to sign up
     */
    public void volunteerSignUp(String username) {
        String[] newSignedUp = new String[signedUp.length + 1];

        System.arraycopy(signedUp, 0, newSignedUp, 0, signedUp.length);

        newSignedUp[signedUp.length] = username;
        this.signedUp = newSignedUp;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, date, startTime, maxVols, Arrays.toString(signedUp));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof VolunteerBlock) {
            VolunteerBlock nObj = (VolunteerBlock) obj;
            return nObj.date == this.date && nObj.startTime == this.startTime && nObj.maxVols == this.maxVols
                    && Arrays.equals(nObj.signedUp, this.signedUp);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        // Minimizing collisions using prime numbers
        int result = 17;
        result = 31 * result + date;
        result = 31 * result + startTime;
        result = 31 * result + maxVols;
        result = 31 * result + Arrays.hashCode(signedUp);
        return result;
    }
}
