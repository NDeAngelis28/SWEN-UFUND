package com.ufund.api.ufundapi.persistence;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;


public interface DonatorDAO {
    public Donator[] getDonators() throws IOException;
    public Donator getDonator(String name) throws IOException;
    public void updateDonator(String name, Double donations) throws IOException;
}
