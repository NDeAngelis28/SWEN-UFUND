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

    public HttpStatus updateDonator(Donator donator) throws IOException {
        if (donatorDao.updateDonator(donator) != null) {
            return HttpStatus.OK;
        } else {
            return HttpStatus.CONFLICT;
        }
        
    }

    public Donator getDonator(String name) throws IOException {
        return donatorDao.getDonator(name);
    }

    public Donator[] getDonators() throws IOException {
        return donatorDao.getDonators();
    }

    public HttpStatus createDonator(Donator donator) throws IOException {
        if (donatorDao.createDonator(donator) != null) {
            return HttpStatus.OK;
        } else {
            return HttpStatus.CONFLICT;
        }
    }

    public HttpStatus deleteDonator(Donator donator) throws IOException {
        if (donatorDao.deleteDonator(donator) != null) {
            return HttpStatus.OK;
        } else {
            return HttpStatus.CONFLICT;
        }
    }

    public Donator[] findDonators(String containsText) throws IOException {
        return donatorDao.findDonators(containsText);
    }
}
