package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Engine;
import seng201.team0.models.Part;
import seng201.team0.models.Player;
import seng201.team0.services.Shop_Handler;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ShopHandlerTest {

    private Shop_Handler shopHandler;
    private Player player;
    private Car testCar;
    private Part testPart;

    @BeforeEach
    void setUp() {
        // Create shop handler with default inventory
        shopHandler = new Shop_Handler();

        // Create test player with money
        player = new Player("TestPlayer");
        player.setMoney(250000);

        // Add a starter car so player can sell cars later
        Car starterCar = new Car("Starter Car", 100, 30, 30, 40, 10000, "/images/starter.png");
        player.getCarsOwned().add(starterCar);

        // Create test objects
        testCar = new Car("Test Car", 120, 40, 40, 50, 50000, "/images/test.png");
        testPart = new Engine("Test Engine", 5000, 50);
    }


    /**
     * This function tests if shop contains the purchasable cars:
     *      Vintage
     *      Sports Car
     *      Rally Car
     *      Formula Car
     */
    @Test
    void testGetCarsForSale() {
        ArrayList<Car> carsForSale = shopHandler.getCarsForSale();

        assertNotNull(carsForSale);
        assertEquals(4, carsForSale.size());

        boolean hasVintage = false;
        boolean hasSportsCar = false;
        boolean hasRallyCar = false;
        boolean hasFormulaCar = false;

        for (Car car : carsForSale){
            switch (car.getName()){
                case "Vintage" -> hasVintage = true;
                case "Sports Car" -> hasSportsCar = true;
                case "Rally Car" -> hasRallyCar = true;
                case "Formula Car" -> hasFormulaCar = true;
            }
        }

        assertTrue(hasVintage);
        assertTrue(hasSportsCar);
        assertTrue(hasRallyCar);
        assertTrue(hasFormulaCar);
    }

    @Test
    void testBuyCarSuccessfully() {
        Car carToBuy = shopHandler.getCarsForSale().get(0);
        int initialMoney = player.getMoney();
        int shopSizeBefore = shopHandler.getCarsForSale().size();

        boolean result = shopHandler.buyCar(player, carToBuy);

        assertTrue(result);
        assertEquals(initialMoney - carToBuy.getCost(), player.getMoney());
        assertEquals(shopSizeBefore - 1, shopHandler.getCarsForSale().size());
        assertFalse(shopHandler.getCarsForSale().contains(carToBuy));
    }

    @Test
    void testNotEnoughMoney() {
        player.setMoney(1000); // Not enough for any car
        Car carToBuy = shopHandler.getCarsForSale().get(0);
        int shopSizeBefore = shopHandler.getCarsForSale().size();

        boolean result = shopHandler.buyCar(player, carToBuy);

        assertFalse(result);
        assertEquals(1000, player.getMoney());
        assertEquals(shopSizeBefore, shopHandler.getCarsForSale().size());
    }

    @Test
    void testBuyCarAlreadyOwned() {
        // Add a car with same name to player's collection
        Car ownedCar = new Car("Vintage", 120, 40, 40, 50, 30000, "/images/vintage_car.png");
        player.getCarsOwned().add(ownedCar);

        Car carToBuy = shopHandler.getCarsForSale().get(0); //Vintage car always first in list

        int initialMoney = player.getMoney();

        boolean result = shopHandler.buyCar(player, carToBuy);
        assertFalse(result);
        assertEquals(initialMoney, player.getMoney()); // Money should stay
    }

    @Test
    void testSellLastCar() {
        // Player has only one car (the starter car)
        Player player1 = new Player("player 1");
        assertEquals(1, player1.getCarsOwned().size());

        Car lastCar = player1.getCarsOwned().get(0);
        int initialMoney = player1.getMoney();

        boolean result = shopHandler.sellCar(player1, lastCar);

        assertFalse(result);
        assertEquals(initialMoney, player1.getMoney()); // Money unchanged
        assertEquals(1, player1.getCarsOwned().size()); // Still has the car
    }

}
