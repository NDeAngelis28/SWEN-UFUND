package com.ufund.api.ufundapi.persistence;

import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;

public interface DonatorDAO {

    /**
     * Get the donators
     * 
     * @return The donators
     * @throws IOException if an issue with underlying storage
     */
    public Donator[] getDonators() throws IOException;

    /**
     * Get a donator
     * 
     * @param name The name of the donator
     * @return The donator
     * @throws IOException if an issue with underlying storage
     */
    public Donator getDonator(String name) throws IOException;

    /**
     * Update a donator
     * 
     * @param name     The name of the donator
     * @param donation The donation amount
     * @throws IOException if an issue with underlying storage
     */
    public void updateDonator(String name, Double donations) throws IOException;

    /**
     * Gets the total cost of all the donations made to the non-profit
     * 
     * @return the double; total amount of donated money to the organization
    */
    double getTotalDonationAmount();
}
