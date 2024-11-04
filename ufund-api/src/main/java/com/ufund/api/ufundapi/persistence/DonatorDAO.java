package com.ufund.api.ufundapi.persistence;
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