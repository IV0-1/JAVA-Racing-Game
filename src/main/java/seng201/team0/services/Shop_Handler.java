package seng201.team0.services;

import javafx.scene.paint.Color;
import seng201.team0.models.*;
import java.util.ArrayList;
/**
 * The {@code Shop_Handler} class manages the shop system of the game.
 * It handles the cars and parts available for purchase, and facilitates buying
 * and selling operations involving a {@link Player}'s resources and inventory.
 */
public class Shop_Handler {

    private ArrayList<Car> carsForSale;
    private ArrayList<Part> partsForSale;


    /**
     * Constructs a default {@code Shop_Handler} with pre-defined cars and parts for sale.
     * <p>Populates the shop with sample cars and parts including their stats and image paths.</p>
     */
    public Shop_Handler(){
        // List of cars currently available for sale in the shop.
        this.carsForSale = new ArrayList<>();

        // List of parts currently available for sale in the shop.
        this.partsForSale = new ArrayList<>();

        Color vintage_color = Color.rgb(128, 0, 0);
        Color sports_color =  Color.rgb(255, 20, 20);
        Color rally_color =  Color.rgb(255, 255, 0);
        Color formula_color = Color.rgb(255,153,51);
        carsForSale.add(new Car("Vintage", 120, 40, 40, 50, 30000, getClass().getResourceAsStream("/images/vintage_car.png"), vintage_color));
        carsForSale.add(new Car("Sports Car", 150, 50, 50, 60, 60000, getClass().getResourceAsStream("/images/sports_car.png"), sports_color));
        carsForSale.add(new Car("Rally Car", 180, 70, 60, 70, 100000, getClass().getResourceAsStream("/images/rally_car.png"), rally_color));
        carsForSale.add(new Car("Formula Car", 220, 80, 70, 80, 200000, getClass().getResourceAsStream("/images/formula_car.png"), formula_color));

        partsForSale.add(new Engine("Engine Upgrade", 10000,100)); // Increases speed
        partsForSale.add(new Tank("Extra Fuel Tank", 10000, 100));  // Increases fuel
        partsForSale.add(new Body("Reinforced Body", 10000, 100));   // reliability
        partsForSale.add(new Suspension("Racing Suspension", 1000, 100));   // Increases handling

    }

    /**
     * Constructs a {@code Shop_Handler} with custom lists of cars and parts for sale.
     *
     * @param cars  an {@code ArrayList<Car>} of cars to be available in the shop
     * @param parts an {@code ArrayList<Part>} of parts to be available in the shop
     */
    public Shop_Handler(ArrayList<Car> cars, ArrayList<Part> parts){
        this.carsForSale = cars;
        this.partsForSale = parts;
    };

    /**
     * Returns the list of cars currently available in the shop.
     *
     * @return an {@code ArrayList<Car>} of cars for sale
     */
    public ArrayList<Car> getCarsForSale(){
      return carsForSale;
    };

    /**
     * Returns the list of parts currently available in the shop.
     *
     * @return an {@code ArrayList<Part>} of parts for sale
     */
    public ArrayList<Part> getPartsForSale() {
        return partsForSale;
    }

    /**
     * Allows the specified player to purchase a car if they have enough money
     * and do not already own it.
     *
     * @param player the {@link Player} attempting to purchase the car
     * @param car    the {@link Car} the player wishes to purchase
     * @return {@code true} if the purchase was successful, {@code false} otherwise
     */
    public boolean buyCar(Player player, Car car){
        for (Car ownedCar : player.getCarsOwned()) {
            if (ownedCar.getName().equalsIgnoreCase(car.getName())) {
                System.out.println("Player already owns this car.");
                return false; // Indicate failure due to duplicate
            }
        }
        if(player.getMoney() >= car.getCost()){
            player.deductMoney(car.getCost());
            System.out.println("New car!");
            this.carsForSale.remove(car);
            return true;
        }
        return false;
    }

    /**
     * Allows the specified player to sell a car if it's not their last one.
     *
     * @param player the {@link Player} selling the car
     * @param car    the {@link Car} to be sold
     * @return {@code true} if the car was successfully sold, {@code false} otherwise
     */
    public boolean sellCar(Player player, Car car) {
        if (player.getCarsOwned().size() <= 1) {
            System.out.println("You cannot sell your last car!");
            return false;
        }

        player.addMoney(car.getCost());
        System.out.println("Car Sold!");
        player.removeCar(car);
        return true;
    }

    /**
     * Returns a string representation of the given car.
     *
     * @param car the {@link Car} to be viewed
     * @return a {@code String} describing the car
     */
    public String viewCar(Car car){
        return car.toString();
    }

    /**
     * Allows the specified player to purchase a part if they have enough money.
     *
     * @param player the {@link Player} attempting to buy the part
     * @param part   the {@link Part} the player wishes to purchase
     * @return {@code true} if the purchase was successful, {@code false} otherwise
     */
    public boolean buyPart(Player player, Part part) {
        if (player.getMoney() >= part.getCost()) {
            player.deductMoney(part.getCost());
            // player.addPart(part); // Uncomment if you have this method
            partsForSale.remove(part); // Remove from shop
            System.out.println("Part Purchased!");
            return true;
        }
        return false;
    }

    /**
     * Returns a string representation of the given part.
     *
     * @param part the {@link Part} to be viewed
     * @return a {@code String} describing the part
     */
    public String viewPart(Part part) {
        return part.toString();
    }
}
