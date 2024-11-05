package com.ufund.api.ufundapi.persistence;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;


public interface DonatorDAO {
    public Donator[] getDonators() throws IOException;
    public Donator[] findDonators(String containsText) throws IOException;
    public Donator getDonator(String name) throws IOException;
    public Donator createDonator(Donator donator) throws IOException;
    public Donator updateDonator(Donator donator) throws IOException;
    public Donator deleteDonator(Donator donator) throws IOException;
    
}
