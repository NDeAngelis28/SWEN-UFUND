package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Test the Need Model class
 * 
 * @author Colin Cannell
 * @author Travis Brown (tmb5932)
 */
@Tag("Model-tier")
public class NeedTest {
    // test creatation
    @Test
    public void testCreate() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        assertEquals(name, newNeed.getName());
        assertEquals(cost, newNeed.getCost());
        assertEquals(quantity, newNeed.getQuantity());
        assertEquals(type, newNeed.getType());
    }

    // test set name
    @Test
    public void testName() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        String newName = "Blue Doritos";
        newNeed.setName(newName);

        assertEquals(newName, newNeed.getName());
    }

    // test set cost
    @Test
    public void testCost() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        double newCost = 4.99;

        newNeed.setCost(newCost);

        assertEquals(newCost, newNeed.getCost());
    }

    // test quantity
    @Test
    public void testQuantity() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        int newQuantity = 2;

        newNeed.setQuantity(newQuantity);

        assertEquals(newQuantity, newNeed.getQuantity());
    }

    // test get type
    @Test
    public void testType() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        String newType = "bedding";

        newNeed.setType(newType);

        assertEquals(newType, newNeed.getType());
    }

    @Test
    public void testDescription() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");

        String newDesc = "This is new";
        newNeed.setDescription(newDesc);

        assertEquals(newDesc, newNeed.getDescription());
    }

    // test to string
    @Test
    public void testToString() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";

        Need newNeed = new Need(name, cost, quantity, type, "Description");
        String expected = String.format(Need.STRING_FORMAT, name, cost, quantity, type, "Description");

        assertEquals(expected, newNeed.toString());
    }

    @Test
    public void testEquals() {
        String name = "Doritos";
        double cost = 3.99;
        int quantity = 1;
        String type = "food";
        String description = "Description";

        Need need1 = new Need(name, cost, quantity, type, description);
        Need need2 = new Need(name, cost, quantity, type, description);
        Need needName = new Need("Lays Chips", cost, quantity, type, description);
        Need needCost = new Need(name, -1, quantity, type, description);
        Need needQuan = new Need(name, cost, -1, type, description);
        Need needType = new Need(name, cost, quantity, "different", description);
        Need needDesc = new Need(name, cost, quantity, type, "different");

        assertFalse(need1.equals(null));
        assertFalse(need1.equals(Integer.valueOf(0)));
        assertTrue(need1.equals(need2));
        assertFalse(need1.equals(needName));
        assertFalse(need1.equals(needCost));
        assertFalse(need1.equals(needQuan));
        assertFalse(need1.equals(needType));
        assertFalse(need1.equals(needDesc));
    }
}
