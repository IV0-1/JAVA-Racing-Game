package seng201.team0.models;

import javafx.scene.paint.Color;
import seng201.team0.models.routes.Aranui;
import seng201.team0.models.routes.Istanbul;
import seng201.team0.models.routes.Route;
import seng201.team0.models.routes.Vegas;

import java.util.ArrayList;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Represents a player in the racing game, managing their inventory, finances, and game progress.
 * Handles car/part ownership, route selection, and financial transactions.
 */
public class Player {

    private ArrayList<Car> carsOwned;
    private ArrayList<Part> partsOwned;

    private ArrayList<Route> routesList = new ArrayList<Route>() {{
        add(new Aranui());
        add(new Vegas());
        add(new Istanbul());
    }};

    private int money;
    private String name;
    private int season_length;
    private Car carEquipped;
    private Route routePicked;
    /**
     * Creates a new player with default starting assets
     * @param name Player's display name
     */
    public Player(String name) {
        this.name = name;
        this.carsOwned = new ArrayList<>();
        this.partsOwned = new ArrayList<>();
        this.money = 40000;
        this.season_length = 20;
        addStarterItems();

        this.routePicked = routesList.get(0);
    }
    /**
     * Creates a new player with custom starting conditions
     * @param name Player's display name
     * @param season_length Number of races in season
     * @param money Starting currency amount
     */
    public Player(String name, int season_length, int money) {
        this.name = name;
        this.season_length = season_length;
        this.money = money;
        this.carsOwned = new ArrayList<>();
        this.partsOwned = new ArrayList<>();
        addStarterItems();
    }
    /**
     * Initializes the player's inventory with a default starter vehicle.
     * Creates and equips a 'Fonda Hit' car with basic stats:
     * - Speed: 120
     * - Handling: 10
     * - Reliability: 10
     * - Fuel Economy: 5 Km/L
     * - Cost: 10
     * - Image: /images/silver_car.png
     */
    private void addStarterItems() {
        Car starterCar = new Car("Fonda Hit", 120, 10, 10, 5, 10, "/images/silver_car.png", Color.rgb(102,102,153));
        carsOwned.add(starterCar);
        this.carEquipped = starterCar;
    }
    /**
     * Populates the available routes list with default race tracks:
     * 1. Aranui
     * 2. Vegas
     * 3. Istanbul
     */
    private void addRoutes() {
        routesList.add(new Aranui());
        routesList.add(new Vegas());
        routesList.add(new Istanbul());
    }

    // Getters
    /**
     * Gets list of owned vehicles
     * @return ArrayList of {@link Car} objects
     */
    public ArrayList<Car> getCarsOwned() {
        return carsOwned;
    }
    /**
     * Gets list of owned parts
     * @return ArrayList of {@link Part} objects
     */
    public ArrayList<Part> getPartsOwned() {
        return partsOwned;
    }
    /**
     * @return List of available race routes
     */
    public ArrayList<Route> getRoutesList() {
        return routesList;
    }
    /**
     * @return Currently selected race route
     */
    public Route getRoutePicked() {
        return routePicked;
    }
    /**
     * @return Current amount of in-game currency
     */
    public int getMoney() {
        return money;
    }
    /**
     * @return Player's display name
     */
    public String getName() {
        return name;
    }
    /**
     * @return Currently equipped vehicle
     */
    public Car getCarEquipped() {
        return carEquipped;
    }
    /**
     * @return Number of races in current season
     */
    public int getSeason() {
        return season_length;
    }

    // Setters and actions
    /**
     * Updates player's display name
     * @param name New name to display
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Sets currently equipped vehicle
     * @param car Car to equip
     * @throws IllegalArgumentException if player doesn't own the car
     */
    public void setCarEquipped(Car car) {
        if (carsOwned.contains(car)) {
            this.carEquipped = car;
        } else {
            throw new IllegalArgumentException("Player does not own this car");
        }
    }
    /**
     * Selects race route by index
     * @param i Route index (0-2)
     * @throws IllegalArgumentException for invalid index
     */
    public void setRoutePicked(int i) {
        if ( i <= 2) {
            this.routePicked = routesList.get(i);
        } else {
            throw new IllegalArgumentException("Index error");
        }
    }
    /**
     * Adds a part to player's inventory
     * @param part Part to acquire
     */
    public void addPart(Part part) {
        partsOwned.add(part);
    }
    /**
     * Sets player's currency to specific amount
     * @param amount New money value
     */

    public void setMoney(int amount) {
        money = amount;
    }
    /**
     * Deducts funds from player's currency
     * @param amount Quantity to subtract
     */
    public void deductMoney(int amount) {
        money -= amount;
    }
    /**
     * Adds funds to player's currency
     * @param amount Quantity to add
     */
    public void addMoney(int amount) {
        money += amount;
    }
    /**
     * Adds vehicle to player's garage
     * @param car Car to acquire
     */
    public void addCar(Car car) {
        carsOwned.add(car);
    }
    /**
     * Removes vehicle from player's garage
     * @param car Car to remove
     * @return True if car was successfully removed
     */
    public boolean removeCar(Car car) {
        return carsOwned.remove(car);
    }
    /**
     * Removes part from player's inventory
     * @param part Part to discard
     * @return True if part was successfully removed
     */
    public boolean removePart(Part part) {
        return partsOwned.remove(part);
    }
    /**
     * Checks financial capacity for a transaction
     * @param cost Required amount
     * @return True if player has sufficient funds
     */
    public boolean canAfford(int cost) {
        return money >= cost;
    }
    /**
     * Checks vehicle ownership
     * @param car Car to verify
     * @return True if player owns the specified car
     */
    public boolean ownsCar(Car car) {
        return carsOwned.contains(car);
    }
    /**
     * Checks parts ownership
     * @param part Car to verify
     * @return True if player owns the specified parts
     */
    public boolean ownsPart(Part part) {
        return partsOwned.contains(part);
    }
    /**
     * Calculates total value of car inventory
     * @return Sum of all owned cars' base costs
     */
    public int getTotalCarValue() {
        int total = 0;
        for (Car car : carsOwned) {
            total += car.getCost();
        }
        return total;
    }

    public int getTotalPartValue() {
        int total = 0;
        for (Part part : partsOwned) {
            total += part.getCost();
        }
        return total;
    }
    /**
     * Generates summary of player's current state
     * @return Formatted string containing:
     * - Name
     * - Currency
     * - Season length
     * - Number of owned cars
     * - Number of owned parts
     */
    @Override
    public String toString() {
        return "Player: " + name +
                "\nMoney: $" + money +
                "\nSeason Length: " + season_length +
                "\nCars Owned: " + carsOwned.size() +
                "\nParts Owned: " + partsOwned.size();
    }
}
