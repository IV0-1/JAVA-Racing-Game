package seng201.team0.models;

import javafx.scene.paint.Color;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;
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
    private Image image;

    private List<Part> equippedParts = new ArrayList<>();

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
     * @param imageStream Path to visual representation asset
     */
    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost, InputStream imageStream) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.image = new Image(imageStream);
        this.cost = cost;
        this.upgrades = new ArrayList<>();

        double targetRange = 1000.0;
        this.maxFuel = targetRange / fuelEconomy;
        this.maxFuel = Math.round(this.maxFuel);
        this.currentFuel = maxFuel;
    }

    /**
     *
     * This constructor is used for service classes that don't need car image
     *
     * @param name of car
     * @param speed of car
     * @param handling of car
     * @param reliability of car
     * @param fuelEconomy of car
     * @param cost of car
     */
    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.cost = cost;
        this.upgrades = new ArrayList<>();

        double targetRange = 1000.0;
        this.maxFuel = targetRange / fuelEconomy;
        this.maxFuel = Math.round(this.maxFuel);
        this.currentFuel = maxFuel;
    }

    /**
     * Same constructor as before but includes bodyColor variable. Used for Player car.
     * @param name of Car
     * @param speed of Car
     * @param handling of Car
     * @param reliability of Car
     * @param fuelEconomy of Car
     * @param cost of Car
     * @param imageStream of Car
     * @param body_color of Car
     */
    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost, InputStream imageStream, Color body_color) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.image = new Image(imageStream);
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
    /**
     * Get Vehicle's display name
     * @return name
     * */
    public String getName() { return name; }


    /**
     * Return Current speed rating of Car
     * @return speed
     * */
    public int getSpeed() { return speed; }

    /**
     * Current handling capability (0-100)
     * @return handling
     **/
    public double getHandling() { return handling; }

    /**
     * Current reliability percentage (0-100)
     * @return reliability
     **/
    public double getReliability() { return reliability; }

    /**
     * Fuel efficiency in miles per gallon
     * @return fuelEconomy
     *
     **/
    public double getFuelEconomy() { return fuelEconomy; }

    /**
     * Get Base purchase Price
     * @return cost
     * */
    public int getCost() { return cost; }

    /**
     * Get the car's current fuel
     * @return currentFuel
     */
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

    /**
     * Gets the image of the car
     * @return image
     */
    public Image getImage(){
        return image;
    }

    /**
     * Gets the max fuel of the car
     * @return maxFuel
     */
    public float getMaxFuel(){return (float) maxFuel;}


    // Setters

    /**
     * New display name
     * @param name
     * */
    public void setName(String name) { this.name = name; }

    /**
     * New speed value (0-100)
     *  @param speed
     * */
    public void setSpeed(int speed) { this.speed = speed; }

    /**
     * New handling value (0-100)
     * @param handling */
    public void setHandling(int handling) { this.handling = handling; }

    /**
     * New reliability percentage (0-100)
     * @param reliability*/
    public void setReliability(int reliability) { this.reliability = reliability; }

    /**
     * New fuel efficiency rating
     *  @param fuelEconomy
     * */
    public void setFuelEconomy(int fuelEconomy) { this.fuelEconomy = fuelEconomy; }

    /**
     *  Change access modifier
     * @param maxFuel
     *
     * */
    public void setMaxFuel(int maxFuel) {this.maxFuel = maxFuel;}

    /**
     * Adds the max fuel to the current fuel.
     */
    public void resetCurrentFuel(){
        double fuel = this.getMaxFuel();
        this.setCurrentFuel(fuel);
    }

    /**
     * Set tthe current fuel
     * @param fuel
     */
    public void setCurrentFuel(double fuel) {
        this.currentFuel = fuel;
    }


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
