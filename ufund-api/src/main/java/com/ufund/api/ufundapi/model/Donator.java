package com.ufund.api.ufundapi.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

// @Author Colin Cannell
/*
 * Donator class
 */
public class Donator {
    String name;
    Double donations;
    static final String STRING_FORMAT = "Need [name=%s, donations=%f]";

    /*
     * Constructor for Donator
     * 
     * @param name The name of the donator
     * 
     * @param donations The amount of donations
     */
    public Donator(String name, Double donations) {
        this.name = name;

        BigDecimal roundedDono = BigDecimal.valueOf(donations).setScale(2, RoundingMode.HALF_UP);
        this.donations = roundedDono.doubleValue();
    }

    /*
     * Get the name of the donator
     * 
     * @return The name of the donator
     */
    public String getName() {
        return name;
    }

    /*
     * Get the amount of donations
     * 
     * @return The amount of donations
     */
    public Double getDonations() {
        return donations;
    }

    /*
     * Set the amount of donations
     * 
     * @param donations The amount donated
     */
    public void setDonations(Double donations) {
        BigDecimal roundedDono = BigDecimal.valueOf(donations).setScale(2, RoundingMode.HALF_UP);
        this.donations = roundedDono.doubleValue();
    }

    /*
     * Set the name of the donator
     * 
     * @param name The name of the donator
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Donator other = (Donator) obj;
        return name != null && name.equals(other.name);
    }

    @Override
    public String toString() {
        return String.format(STRING_FORMAT, name, donations.doubleValue());
    }
}
