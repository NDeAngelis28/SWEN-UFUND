package com.ufund.api.ufundapi.persistence;
<<<<<<< HEAD
import java.io.IOException;
import com.ufund.api.ufundapi.model.Donator;

public interface DonatorDAO {
    Donator[] getDonators() throws IOException;
    Donator[] findDonators(String containsText) throws IOException;
    Donator getDonator(String name) throws IOException;
    Donator createDonator(Donator donator) throws IOException;
    Donator updateDonator(Donator donator) throws IOException;
    Donator deleteDonator(Donator name) throws IOException;
}
=======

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
}
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
