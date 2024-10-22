package com.ufund.api.ufundapi.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.UserDAO;

/**
 * Handles the UserController requests for the User resources
 * 
 * @author Travis Brown (tmb5932)
 * @author Nick DeAngelis ndd7026
 */
@Component
public class UserService {
    private UserDAO userDAO;
    private CupboardService cupboardService;

    /**
     * Constructor for the User Service Object. It is the intermediate between
     * the Controller and the FileDAO.
     * 
     * @param userDAO The {@link userDAO User Data Access Object} to
     *                perform CRUD operations <br>
     *                This dependency is injected by the Spring Framework
     */
    public UserService(UserDAO userDAO, CupboardService cupboardService) {
        this.userDAO = userDAO;
        this.cupboardService = cupboardService;
    }

    /**
     * Calls userDAO to create and save a {@linkplain Need need}
     * 
     * @param need {@linkplain Need need} object to be created and saved
     *
     * @return new {@link Need need} if successful, null otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public HttpStatus addToBasket(Need need) throws IOException {
        Need cupboardNeed = cupboardService.getNeed(need.getName());
        if (cupboardNeed != null) {
            if (need.getQuantity() > cupboardNeed.getQuantity()) {
                return HttpStatus.BAD_REQUEST;
            }
            if (userDAO.addToBasket(need)) {
                return HttpStatus.OK;
            } else {
                return HttpStatus.CONFLICT;
            }
        } else {
            return HttpStatus.NOT_FOUND;
        }
    }

    /**
     * Logs existing {@linkplain User user} in
     * 
     * @param username the username of the user to log in
     * @return true if log in successful, false otherwise
     * @throws IOException if an issue with underlying storage
     */
    public boolean logIn(String username) throws IOException {
        return userDAO.logIn(username);
    }

    /**
     * Signs not currently existing {@linkplain User user} up and logs them in
     * 
     * @param username the username of the user to sign up
     * @return true if sign up successful, false otherwise
     * @throws IOException if an issue with underlying storage
     */
    public boolean signUp(String username) throws IOException {
        return userDAO.signUp(username);
    }

    /**
     * Logs out currently logged in {@linkplain User user}
     * 
     * @return true if sign up successful, false otherwise
     * @throws IOException if an issue with underlying storage
     */
    public boolean logOut() throws IOException {
        return userDAO.logOut();
    }

    /**
     * Gets the currently logged in {@linkplain User user}
     * 
     * @return User who is signed in, null if no user is currently signed in
     * @throws IOException if an issue with underlying storage
     */
    public User getUser() throws IOException {
        return userDAO.getUser();
    }

    /**
     * Calls cupboardDAO to retrieve all {@linkplain Need needs}
     * 
     * @return An array of {@link Need need} objects, may be empty
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need[] getBasket() throws IOException {
        ArrayList<Need> basketNeedList = new ArrayList<>();

        HashMap<String, Integer> basket = userDAO.getBasket();
        if (basket == null) {
            return null;
        }

        for (String needName : basket.keySet()) {
            int wantedQuantity = basket.get(needName);
            try {
                Need need = cupboardService.getNeed(needName);
                if (need != null) {
                    need.setQuantity(wantedQuantity);
                    basketNeedList.add(need);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        Need[] basketArray = new Need[basketNeedList.size()];
        basketNeedList.toArray(basketArray);
        return basketArray;
    }

    /**
     * Deletes a {@link Need need} from the user's basket
     * 
     * @param name The name of the need to be deleted
     * @return true if the need was successfully deleted, false otherwise
     * @throws IOException if an issue with underlying storage
     */
    public boolean deleteNeed(String name) throws IOException {
        return userDAO.deleteNeed(name);
    }
}
