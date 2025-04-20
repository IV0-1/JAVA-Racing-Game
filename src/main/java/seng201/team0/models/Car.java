package seng201.team0.models;

import seng201.team0.App;

import java.util.ArrayList;

public class Car {
    private String name;
    private int speed;
    private int handling;
    private int reliability;
    private int fuelEconomy;
    private static int cost = 0;
    private int upgradeLevel;
    private final int maxUpgradgeLevel = 5;
    private int baseUpgradeCost = 500;
    private final ArrayList<Part> upgrades;
    // Movement & Fuel
    private int xPosition;
    private int yPosition;
    private int currentFuel;
    private final int maxFuel;

    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, int cost) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.cost = cost;
        this.upgrades = new ArrayList<>();
        this.upgradeLevel = 0;

        // Initialize fuel system
        this.maxFuel = fuelEconomy * 10; // you can change this multiplier
        this.currentFuel = maxFuel;
        this.xPosition = 0;
        this.yPosition = 0;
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



    // Getters
    public String getName() { return name; }
    public int getSpeed() { return speed; }
    public int getHandling() { return handling; }
    public int getReliability() { return reliability; }
    public int getFuelEconomy() { return fuelEconomy; }
    public static int getCost() { return cost; }
    public ArrayList<Part> getUpgrades() { return upgrades; }
    public void deductFuel(int amount){this.fuelEconomy -= amount;}
    public void addFuel(int amount){this.fuelEconomy += amount;}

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

    public void addUpgrade(Part part) {
        upgrades.add(part);
    }
}
