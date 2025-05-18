package seng201.team0.models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.List;


public class Car {
    private String name;
    private int speed;
    private int handling;
    private int reliability;
    private int fuelEconomy;
    private static int cost = 0;
    private String image;


    private int upgradeLevel;
    private final int maxUpgradgeLevel = 5;
    private int baseUpgradeCost = 500;


    private final ArrayList<Part> upgrades;


    // Movement & Fuel
    private int xPosition;
    private int yPosition;
    private double currentFuel;
    private double maxFuel;

    private boolean hasCrashed;
    private Random random;
    private static final int SEED = 201;

    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost, String image) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.image = image;
        this.cost = cost;
        this.upgrades = new ArrayList<>();
        this.upgradeLevel = 0;

        // Initialize fuel system
        this.maxFuel = fuelEconomy * 10; // you can change this multiplier
        this.currentFuel = maxFuel;
        this.xPosition = 0;
        this.yPosition = 0;

        this.hasCrashed = false;
        this.random = new Random(SEED);
    }

    private boolean move(int dx, int dy) {
        int fuelNeeded = 10; // Customize if different moves cost different fuel
        if (currentFuel < fuelNeeded) {
            System.out.println("Not enough fuel to move!");
            return false;
        }
        xPosition += dx;
        yPosition += dy;
        currentFuel -= fuelNeeded;
        System.out.println("Moved to (" + xPosition + ", " + yPosition + ")");
        System.out.println("Remaining Fuel: " + currentFuel);
        return true;
    }


    // Movement Methods and its a working progress, not UI yet to test
    public boolean moveForward() { return move(0, 1); }
    public boolean moveBackward() { return move(0, -1); }
    public boolean moveLeft() { return move(-1, 0); }
    public boolean moveRight() { return move(1, 0); }

    public List<Part> getEquippedParts() {
        return equippedParts;
    }




    // Getters
    public String getName() { return name; }
    public int getSpeed() { return speed; }
    public int getHandling() { return handling; }
    public int getReliability() { return reliability; }
    public int getFuelEconomy() { return fuelEconomy; }
    public int getCost() { return cost; }
    public ArrayList<Part> getUpgrades() { return upgrades; }
    public double getCurrentFuel(){return currentFuel;}
    public void deductFuel(double amount){this.currentFuel -= amount;}
    public void addFuel(double amount){this.currentFuel += amount;}
    public String getImage(){
        return image;
    }
    public double getMaxFuel(){return maxFuel;}





    //Upgrade system
    public int getUpgradeLevel(){return upgradeLevel;}
    public int getUpgradeCost() {return baseUpgradeCost * (upgradeLevel + 1);}
    public boolean canUpgrade(){return upgradeLevel < maxUpgradgeLevel;}




    public void upgrade(){
        if (canUpgrade()){
            upgradeLevel++;
        }
    }
    public void downgrade(){
        if(upgradeLevel > 0){
            upgradeLevel --;
        }
    }

    // Setters
    // So we can allow for control changes/modification for a car's properties from outside le car
    public void setName(String name) { this.name = name; }
    public void setSpeed(int speed) { this.speed = speed; }
    public void setHandling(int handling) { this.handling = handling; }
    public void setReliability(int reliability) { this.reliability = reliability; }
    public void setFuelEconomy(int fuelEconomy) { this.fuelEconomy = fuelEconomy; }
    public void setCurrentFuel(float fuel) {this.currentFuel = fuel;}

    public void addUpgrade(Part part) {
        upgrades.add(part);
    }




    public boolean checkForCrash() {
        if (hasCrashed) {
            return true; // Car already crashed
        }

        // Simple crash calculation:
        // Base chance (20%) minus reliability factor
        // For reliability 100, crash chance is 0%
        // For reliability 0, crash chance is 20%
        double crashChance = 20.0 - (reliability / 5.0);

        // Ensure crash chance is always at least 1% (even for very reliable cars)
        crashChance = Math.max(1.0, crashChance);

        // Generate random number between 0-100
        double randomValue = random.nextDouble() * 100;

        // Check if crash occurs
        boolean crashes = randomValue < crashChance;

        if (crashes) {
            this.hasCrashed = true;
            System.out.println(name + " has crashed!");
        }
        return crashes;
    }

    private List<Part> equippedParts = new ArrayList<>();

    public void equipPart(Part part) {
        equippedParts.add(part);
    }

    public boolean hasEquippedPartType(Class<?> partType) {
        for (Part part : equippedParts) {
            if (part.getClass().equals(partType)) {
                return true;
            }
        }
        return false;
    }


}
