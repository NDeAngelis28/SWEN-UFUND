<<<<<<< HEAD
package com.ufund.api.ufundapi.service;

import org.springframework.http.HttpStatus;
=======

package com.ufund.api.ufundapi.service;

>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
import org.springframework.stereotype.Component;
import com.ufund.api.ufundapi.persistence.DonatorDAO;
import com.ufund.api.ufundapi.model.Donator;
import java.io.IOException;

<<<<<<< HEAD


=======
// @Author Colin Cannell

/**
 * Service class for Donator
 */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
@Component
public class DonatorService {
    public DonatorDAO donatorDao;

<<<<<<< HEAD
=======
    /**
     * Constructor for DonatorService
     * 
     * @param donatorDao The {@link DonatorDAO Donator Data Access Object}
     */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    public DonatorService(DonatorDAO donatorDao) {
        this.donatorDao = donatorDao;
    }

<<<<<<< HEAD
    public HttpStatus updateDonator(Donator donator) throws IOException {
        if (donatorDao.updateDonator(donator) != null) {
            return HttpStatus.OK;
        } else {
            return HttpStatus.CONFLICT;
        }
        
    }

=======
    /**
     * Calls donatorDao to get the donator of name ___ {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     *
     * @return new {@link Donator donator} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    public Donator getDonator(String name) throws IOException {
        return donatorDao.getDonator(name);
    }

<<<<<<< HEAD
=======
    /**
     * Calls donatorDao to create and save a {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     *
     * @return new {@link Donator donator} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    public Donator[] getDonators() throws IOException {
        return donatorDao.getDonators();
    }

<<<<<<< HEAD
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
=======
    /**
     * Calls donatorDao to create and save a {@linkplain Donator donator}
     * 
     * @param donator {@linkplain Donator donator} object to be created and saved
     *
     * @return new {@link Donator donator} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public void updateDonator(String name, Double donations) throws IOException {
        donatorDao.updateDonator(name, donations);
>>>>>>> 1d7fd9b7d07ab3e11a22fdf4d7dfe55f758f533d
    }
}
