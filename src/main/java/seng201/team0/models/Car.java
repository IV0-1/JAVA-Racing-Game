package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;


public class Car {
    private String name;
    private int speed;
    private double handling;
    private double reliability;
    private double fuelEconomy;
    private static int cost = 0;
    private String image;


    private int upgradeLevel;
    private final int maxUpgradgeLevel = 5;
    private int baseUpgradeCost = 500;


    private final ArrayList<Part> upgrades;


    // Movement & Fuel
    private double currentFuel;
    private double maxFuel;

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

        double targetRange = 1000.0;
        this.maxFuel = targetRange / fuelEconomy;
        this.maxFuel = Math.round(this.maxFuel);
        this.currentFuel = maxFuel;
    }

    public List<Part> getEquippedParts() {
        return equippedParts;
    }




    // Getters
    public String getName() { return name; }

    public int getSpeed() { return speed; }

    public double getHandling() { return handling; }

    public double getReliability() { return reliability; }

    public double getFuelEconomy() { return fuelEconomy; }

    public int getCost() { return cost; }

    public ArrayList<Part> getUpgrades() { return upgrades; }

    public double getCurrentFuel(){return currentFuel;}

    public void deductFuel(double amount){this.currentFuel -= amount;}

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
    public void setMaxFuel(int maxFuel) {this.maxFuel = maxFuel;}


    public void resetCurrentFuel(){
        double fuel = this.getMaxFuel();
        this.setCurrentFuel(fuel);
    }

    public void setCurrentFuel(double fuel) {
        this.currentFuel = fuel;
    }

    public void addUpgrade(Part part) {
        upgrades.add(part);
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
