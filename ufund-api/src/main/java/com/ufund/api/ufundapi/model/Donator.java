package com.ufund.api.ufundapi.model;
<<<<<<< HEAD

public class Donator {
    String name;
    Double donation;

    public Donator(String name, Double donation) {
        this.name = name;
        this.donation = donation;
    }

=======
// @Author Colin Cannell

import java.math.BigDecimal;
import java.math.RoundingMode;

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

        BigDecimal roundedDono = new BigDecimal(donations).setScale(2, RoundingMode.HALF_UP);
        this.donations = roundedDono.doubleValue();
    }

    /*
     * Get the name of the donator
     * 
     * @return The name of the donator
     */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    public String getName() {
        return name;
    }

<<<<<<< HEAD
    public Double getDonation() {
        return donation;
    }

=======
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
        BigDecimal roundedDono = new BigDecimal(donations).setScale(2, RoundingMode.HALF_UP);
        this.donations = roundedDono.doubleValue();
    }

    /*
     * Set the name of the donator
     * 
     * @param name The name of the donator
     */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    public void setName(String name) {
        this.name = name;
    }

<<<<<<< HEAD
    public void setDonation(Double donation) {
        this.donation = donation;
    }

    @Override
    public String toString() {
        return "Donator{" +
                "name='" + name + '\'' +
                ", donation=" + donation +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Donator donator = (Donator) o;

        if (name != null ? !name.equals(donator.name) : donator.name != null) return false;
        return donation != null ? donation.equals(donator.donation) : donator.donation == null;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    
=======
    @Override
    public String toString() {
        return String.format(STRING_FORMAT, name, donations.doubleValue());
    }
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
}
