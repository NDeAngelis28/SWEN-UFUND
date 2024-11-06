package com.ufund.api.ufundapi.persistence;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;


public interface DonatorDAO {
    /**
     * Get the donators from the underlying storage
     * @return
     * @throws IOException
     */
    public Donator[] getDonators() throws IOException;
    /**
     * Get a donator by name
     * @param name The name of the donator
     * @return The donator
     * @throws IOException if an issue with underlying storage
     */
    public Donator getDonator(String name) throws IOException;
    /**
     * Add a donator to the underlying storage
     * @param donator The donator to add
     * @throws IOException if an issue with underlying storage
     */
    public void updateDonator(String name, Double donations) throws IOException;
}
