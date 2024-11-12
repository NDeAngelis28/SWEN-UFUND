

package com.ufund.api.ufundapi.service;

import org.springframework.stereotype.Component;
import com.ufund.api.ufundapi.persistence.DonatorDAO;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;
import org.springframework.http.HttpStatus;


// @Author Colin Cannell

/**
 * Service class for Donator
 */
@Component
public class DonatorService {
    public DonatorDAO donatorDao;

    /**
     * Constructor for DonatorService
     * 
     * @param donatorDao The {@link DonatorDAO Donator Data Access Object}
     */
    public DonatorService(DonatorDAO donatorDao) {
        this.donatorDao = donatorDao;
    }


    /**
     * Calls donatorDao to get the donator of name ___ {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     *
     * @return new {@link Donator donator} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Donator getDonator(String name) throws IOException {
        return donatorDao.getDonator(name);
    }

    /**
     * Calls donatorDao to create and save a {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     *
     * @return new {@link Donator donator} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Donator[] getDonators() throws IOException {
        return donatorDao.getDonators();
    }

    /**
     * Calls donatorDao to create and save a {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     * 
     * @throws IOException if an issue with underlying storage
     */
    public void updateDonator(String name, Double donations) throws IOException {
        donatorDao.updateDonator(name, donations);
    }

    /**
     * Calls donatorDAO to get total dollar amount of donations
     * 
     * @return double of total dollar amount
     * 
     * @throws IOException if an issue with underlying storage
     */
    public double getTotalDonationAmount(){
        return donatorDao.getTotalDonationAmount();
    }
}
