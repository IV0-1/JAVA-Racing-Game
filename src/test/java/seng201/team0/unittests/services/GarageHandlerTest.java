package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.services.Garage_Handler;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GarageHandlerTest {

    private Player player;
    private Garage_Handler garageHandler;
    private Car testCar;
    private Part testExpensiveEngine;
    private Part testCheapBody;

    @BeforeEach
    void setUp() {
        // Create test player with initial money
        player = new Player("TestPlayer");
        player.setMoney(1000); // Assuming Player has setMoney method

        // Create garage handler
        garageHandler = new Garage_Handler(player);

        // Create test car and part (assuming constructors exist)
        testCar = new Car("Test Car", 500, 500, 500, 500, 500, "/images/sports_car.png"); // name, cost
        testExpensiveEngine = new Engine("Test engine", 20000, 100);
        testCheapBody = new Body("Test Body", 1, 100);
    }

    @Test
    void testGetOwnedPartsWhenEmpty() {
        List<Part> ownedParts = garageHandler.getOwnedParts();
        assertNotNull(ownedParts);
        assertTrue(ownedParts.isEmpty());
    }

    @Test
    void testGetOwnedPartsWhenAdding() {
        List<Part> ownedParts = garageHandler.getOwnedParts();
        player.getPartsOwned().add(testExpensiveEngine);
        assertNotNull(ownedParts);
        assertFalse(ownedParts.isEmpty());
    }

    @Test
    void testSellCarSuccessfully() {
        // Add car to player's collection
        player.getCarsOwned().add(testCar);
        int initialMoney = player.getMoney();

        // Sell the car
        boolean result = garageHandler.sellCar(testCar);

        assertTrue(result);
        assertFalse(player.getCarsOwned().contains(testCar));
        assertEquals(initialMoney + testCar.getCost(), player.getMoney());
    }

    @Test
    void testSellPartSuccessfully() {
        // Add part to player's collection
        player.getPartsOwned().add(testExpensiveEngine);
        player.getPartsOwned().add(testCheapBody);
        int initialMoney = player.getMoney();

        // Sell the part
        boolean result = garageHandler.sellPart(testExpensiveEngine);
        boolean result2 = garageHandler.sellPart(testCheapBody);

        assertTrue(result);
        assertTrue(result2);

        assertFalse(player.getPartsOwned().contains(testExpensiveEngine));
        assertEquals(initialMoney + testExpensiveEngine.getCost() + testCheapBody.getCost(), player.getMoney());
    }


}
