package com.ufund.api.ufundapi.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
    private DonatorService donatorService;

    /**
     * Constructor for the User Service Object. It is the intermediate between
     * the Controller and the FileDAO.
     * 
     * @param userDAO The {@link userDAO User Data Access Object} to
     *                perform CRUD operations <br>
     *                This dependency is injected by the Spring Framework
     */
    public UserService(UserDAO userDAO, CupboardService cupboardService, DonatorService donatorService) {
        this.userDAO = userDAO;
        this.cupboardService = cupboardService;
        this.donatorService = donatorService;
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
     * Calls userDAO to retrieve all {@linkplain Need needs} in the users basket
     * 
     * @return An array of {@link Need need} objects, may be empty. Returns null if
     *         no {@linkplain User user} is signed in
     * 
     * @throws IOException if an issue with underlying storage
     */
    public Need[] getBasket() throws IOException {
        ArrayList<Need> basketNeedList = new ArrayList<>();

        HashMap<String, Integer> basket = userDAO.getBasket();
        if (basket == null) {
            return null;
        }

        for (Map.Entry<String, Integer> entry : basket.entrySet()) {
            String needName = entry.getKey();
            int wantedQuantity = entry.getValue();

            Need need = cupboardService.getNeed(needName);
            if (need != null) {
                Need copy = new Need(needName, need.getCost(), wantedQuantity, need.getType(),
                        need.getDescription());
                basketNeedList.add(copy);
            } else {
                Need tempNeed = new Need(needName, 0, wantedQuantity, "Removed", "We no longer need " + needName);
                basketNeedList.add(tempNeed);
            }
        }

        Need[] basketArray = new Need[basketNeedList.size()];
        basketNeedList.toArray(basketArray);
        return basketArray;
    }

    /**
     * Calls userDAO to remove a {@linkplain Need need} from the currently logged
     * in {@linkplain User users} basket
     * 
     * @return true if removes need successfully, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean deleteNeed(String name) throws IOException {
        return userDAO.deleteNeed(name);
    }

    /**
     * Calls userDAO to checkout all {@linkplain Need needs} in the currently logged
     * in {@linkplain User users} basket
     * 
     * @return HTTP Status depending on result of checking out.
     *         BAD REQUEST (400) if no user is signed in, or a checkout quantity is
     *         greater than the requested amount in the cupboard.
     *         CONFLICT (409) if one of the needs is no longer in the cupboard.
     *         OK (200) if the checkout is successful.
     * 
     * @throws IOException if an issue with underlying storage
     */
    public HttpStatus checkoutBasket() throws IOException {
        HashMap<String, Integer> basket = userDAO.getBasket();
        if (basket == null) {
            return HttpStatus.BAD_REQUEST;
        }

        // Checks that all the needs in the basket are still available for checking out
        for (Map.Entry<String, Integer> entry : basket.entrySet()) {
            String needName = entry.getKey();

            Need need = cupboardService.getNeed(needName);
            int basketQuantity = basket.get(needName);
            // Check If a need no longer exists in cupboard, if so delete it from the basket
            // and return bad request
            if (need == null) {
                userDAO.deleteNeed(needName);
                return HttpStatus.CONFLICT;
                // Check if if basket quantity is more than cupboard quantity, if so update
                // basket to max and return bad request
            } else if (need.getQuantity() < basketQuantity) {
                userDAO.updateBasketNeedAmount(need);
                return HttpStatus.BAD_REQUEST;
            }
        }
        double total = 0;

        // If all needs still exist then check them out
        for (Map.Entry<String, Integer> entry : basket.entrySet()) {
            String needName = entry.getKey();

            int basketQuantity = basket.get(needName);
            Need need = cupboardService.getNeed(needName);

            need.setQuantity(need.getQuantity() - basketQuantity);
            total += (basketQuantity * need.getCost());
            cupboardService.updateNeed(need);
        }

        donatorService.updateDonator(userDAO.getUser().getUsername(), total);
        userDAO.clearBasket();
        return HttpStatus.OK;
    }

    /**
     * Edits the quantity of a need in the users funding basket
     * 
     * @param need the Need to edit
     * 
     * @return true if updated successfully, false otherwise
     * 
     * @throws IOException if an issue with underlying storage
     */
    public boolean editBasketNeed(Need need) throws IOException {
        Need cupboardNeed = cupboardService.getNeed(need.getName());
        if (cupboardNeed == null && userDAO.getBasket().containsKey(need.getName())) {
            return userDAO.editBasketNeed(need);
        } else if (cupboardNeed == null) {
            return false;
        }
        if (need.getQuantity() > cupboardNeed.getQuantity()) {
            return false;
        } else {
            return userDAO.editBasketNeed(need);
        }
    }
}
