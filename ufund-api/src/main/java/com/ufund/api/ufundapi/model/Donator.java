package com.ufund.api.ufundapi.model;
// Colin Cannell


/*
 * Donator class
 */
public class Donator {
    String name;
    Double donations;
    static final String STRING_FORMAT = "Need [name=%s, dontions=%d]";

    /*
     * Constructor for Donator
     * @param name The name of the donator
     * @param donations The amount of donations
     */
    public Donator(String name, Double donations) {
        this.name = name;
        this.donations = donations;
    }

    /*
     * Get the name of the donator
     * @return The name of the donator
     */
    public String getName() {
        return name;
    }

    /*
     * Get the amount of donations
     * @return The amount of donations
     */
    public Double getDonations() {
        return donations;
    }

    /*
     * Set the amount of donations
     * @param donations The amount of donations
     */
    public void setDonations(Double donations) {
        this.donations = donations;
    }

    /*
     * Set the name of the donator
     * @param name The name of the donator
     */
    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return String.format(STRING_FORMAT, name, donations);
    }


    public void updateDonator(String name, Double donations) {
    }

}
