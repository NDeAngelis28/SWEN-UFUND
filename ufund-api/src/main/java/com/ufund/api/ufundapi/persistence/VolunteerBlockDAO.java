package com.ufund.api.ufundapi.persistence;

import java.util.HashMap;

import java.io.IOException;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.model.VolunteerBlock;

/**
 * Interface for VolunteerBlock object persistence
 * 
 * @author Nick DeAngelis ndd7026
 */
public interface VolunteerBlockDAO {

    /**
     * Creates and saves a {@linkplain VolunteerBlock}
     * 
     * @param volunteerBlock {@linkplain VolunteerBlock volunteerBlock} block to be created and saved
     *
     * @return new {@link VolunteerBlock volunteerBlock} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    VolunteerBlock createBlock(VolunteerBlock volunteerBlock) throws IOException;

}
