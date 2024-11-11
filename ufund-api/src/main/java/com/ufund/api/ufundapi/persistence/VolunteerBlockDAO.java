package com.ufund.api.ufundapi.persistence;

import java.io.IOException;

import com.ufund.api.ufundapi.model.VolunteerBlock;

/**
 * Interface for VolunteerBlock object persistence
 * 
 * @author Nick DeAngelis ndd7026
 * @author Travis Brown tmb5932
 */
public interface VolunteerBlockDAO {

      /**
       * Creates and saves a {@linkplain VolunteerBlock}
       * 
       * @param volunteerBlock {@linkplain VolunteerBlock volunteerBlock} block to be
       *                       created and saved
       *
       * @return new {@link VolunteerBlock volunteerBlock} if successful, null
       *         otherwise
       * 
       * @throws IOException if an issue with underlying storage
       */
      VolunteerBlock createBlock(VolunteerBlock volunteerBlock) throws IOException;

      /**
       * Removes sign up from a {@linkplain VolunteerBlock volunteer block}
       * 
       * @param blockTimeKey the time and date of volunteer block to update
       * @param username     the username to remove from the sign up
       * @return true if successful, false otherwise
       * @throws IOException if an issue with underlying storage
       */
      boolean removeVolunteerSignUp(int blockTimeKey, String username) throws IOException;

      /**
       * Updates the information in a {@linkplain VolunteerBlock volunteer block}
       *
       * @param block the block's new information
       * @return the updated block if successful, null otherwise
       * @throws IOException if an issue with underlying storage
       */
      public VolunteerBlock updateVolunteerBlock(VolunteerBlock block) throws IOException;

      /**
       * Retrieves all {@linkplain VolunteerBlock volunteer blocks}
       * 
       * @return Array of all volunteer blocks, empty array if no volunteers
       * @throws IOException if an issue with underlying storage
       */
      public VolunteerBlock[] getAllVolunteerBlocks() throws IOException;

      /**
       * Signs up a user for a {@linkplain VolunteerBlock volunteer block}
       * 
       * @param blockTimeKey the time and date of volunteer block to sign up for
       * @param username     the username to sign up with
       * @return true if successful, false otherwise
       * @throws IOException if an issue with underlying storage
       */
      boolean volunteerSignUp(int blockTimeKey, String username) throws IOException;

      /**
       * Get all {@linkplain VolunteerBlock volunteer blocks} a certain user is signed
       * up for
       * 
       * @param username the username of the user to get the volunteer blocks for
       * @return Array of volunteer blocks that the user is signed up for
       * @throws IOException if an issue with underlying storage
       */
      VolunteerBlock[] getUserBlocks(String username) throws IOException;

      /**
       * Retrieves volunteers from given {@linkplain VolunteerBlock volunteer block}
       * timekey
       *
       * @param timekey the timekey to a specific {@linkplain VolunteerBlock volunteer
       *                block}
       * @return the array of usernames who are signed up for the block if it exists,
       *         null otherwise
       */
      String[] getVolunteersFromBlock(int timekey);

      boolean delete(int id) throws IOException;
}
