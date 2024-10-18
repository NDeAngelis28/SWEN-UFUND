package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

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
}
