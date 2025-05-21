package seng201.team0.models;

import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Represents a vehicle with customizable attributes and upgrade capabilities.
 * Manages car statistics, fuel system, and equipped parts. Provides methods
 * for performance modifications and maintenance operations.
 */
public class Car {

    public Color BODY_COLOR;
    public Color TIRE_COLOR = Color.rgb(10,10,15);
    public Color WINDSHIELD_COLOR = Color.rgb(102,102,153);
    private String name;
    private int speed;
    private double handling;
    private double reliability;
    private double fuelEconomy;
    private int cost = 0;
    private String image;

    private final ArrayList<Part> upgrades;


    // Movement & Fuel
    private double currentFuel;
    private double maxFuel;
    /**
     * Constructs a new Car with specified attributes and initializes fuel system
     * @param name Display name of the car
     * @param speed Base speed value (0-100)
     * @param handling Base handling capability (0-100)
     * @param reliability Base reliability percentage (0-100)
     * @param fuelEconomy Fuel efficiency rating (miles per gallon)
     * @param cost Base purchase price
     * @param image Path to visual representation asset
     */
    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost, String image) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.image = image;
        this.cost = cost;
        this.upgrades = new ArrayList<>();

        double targetRange = 1000.0;
        this.maxFuel = targetRange / fuelEconomy;
        this.maxFuel = Math.round(this.maxFuel);
        this.currentFuel = maxFuel;
    }

    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost, String image, Color body_color) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.image = image;
        this.cost = cost;
        this.upgrades = new ArrayList<>();

        double targetRange = 1000.0;
        this.maxFuel = targetRange / fuelEconomy;
        this.maxFuel = Math.round(this.maxFuel);
        this.currentFuel = maxFuel;
        this.BODY_COLOR = body_color;
    }
    /**
     * Gets list of currently equipped parts
     * @return Unmodifiable list of equipped {@link Part} objects
     */
    public List<Part> getEquippedParts() {
        return equippedParts;
    }




    // Getters
    /** @return Vehicle's display name */
    public String getName() { return name; }
    /** @return Current speed rating (0-100) */
    public int getSpeed() { return speed; }
    /** @return Current handling capability (0-100) */
    public double getHandling() { return handling; }
    /** @return Current reliability percentage (0-100) */
    public double getReliability() { return reliability; }
    /** @return Fuel efficiency in miles per gallon */
    public double getFuelEconomy() { return fuelEconomy; }
    /** @return Base purchase price */
    public int getCost() { return cost; }


    public double getCurrentFuel(){return currentFuel;}
    /**
     * Reduces fuel by specified amount
     * @param amount Gallons to deduct (must be positive)
     */
    public void deductFuel(double amount){this.currentFuel -= amount;}
    /**
     * Adds fuel to tank with overflow protection
     * @param amount Gallons to add (negative values ignored)
     */
    public void addFuel(double amount){
        this.currentFuel += amount;
        if (currentFuel < 0) {
            currentFuel = 0;
        }
    }

    public String getImage(){
        return image;
    }

    public float getMaxFuel(){return (float) maxFuel;}


    // Setters
    /** @param name New display name */
    public void setName(String name) { this.name = name; }
    /** @param speed New speed value (0-100) */
    public void setSpeed(int speed) { this.speed = speed; }
    /** @param handling New handling value (0-100) */
    public void setHandling(int handling) { this.handling = handling; }
    /** @param reliability New reliability percentage (0-100) */
    public void setReliability(int reliability) { this.reliability = reliability; }
    /** @param fuelEconomy New fuel efficiency rating */
    public void setFuelEconomy(int fuelEconomy) { this.fuelEconomy = fuelEconomy; }
    /** @param maxFuel New maximum fuel capacity */
    public void setMaxFuel(int maxFuel) {this.maxFuel = maxFuel;}

    /**
     * Adds the max fuel to the current fuel.
     */
    public void resetCurrentFuel(){
        double fuel = this.getMaxFuel();
        this.setCurrentFuel(fuel);
    }
    //Current fuel of the player
    public void setCurrentFuel(double fuel) {
        this.currentFuel = fuel;
    }


    private List<Part> equippedParts = new ArrayList<>();
    /**
     * Equips a part to the vehicle
     * @param part {@link Part} to equip
     */
    public void equipPart(Part part) {
        equippedParts.add(part);
    }
    /**
     * Checks if specific part type is equipped
     * @param partType Class object of part type to check
     * @return True if matching part type is equipped
     */
    public boolean hasEquippedPartType(Class<?> partType) {
        for (Part part : equippedParts) {
            if (part.getClass().equals(partType)) {
                return true;
            }
        }
        return false;
    }

}
