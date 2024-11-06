package com.ufund.api.ufundapi.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import com.ufund.api.ufundapi.persistence.DonatorDAO;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;



@Component
public class DonatorService {
    public DonatorDAO donatorDao;

    public DonatorService(DonatorDAO donatorDao) {
        this.donatorDao = donatorDao;
    }

    public Donator getDonator(String name) throws IOException {
        return donatorDao.getDonator(name);
    }

    public Donator[] getDonators() throws IOException {
        return donatorDao.getDonators();
    }

    public void updateDonator(String name, Double donations) throws IOException {
        donatorDao.updateDonator(name, donations);
    }
}
