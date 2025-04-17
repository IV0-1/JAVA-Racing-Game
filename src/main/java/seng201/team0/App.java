package seng201.team0;

import seng201.team0.gui.MainWindow;

import java.util.ArrayList;

/**
 * Default entry point class
 * @author seng201 teaching team
 */
public class App {

    // Car Class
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

        public Car(String name, int speed, int handling, int reliability,
                   int fuelEconomy, int cost) {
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
    // Part Class
    public class Part {
        private final String name;
        //
        private final String statAffected;
        private final int modifierValue;
        private static int cost = 0;

        public Part(String name, String statAffected, int modifierValue, int cost) {
            this.name = name;
            this.statAffected = statAffected;
            this.modifierValue = modifierValue;
            this.cost = cost;
        }

        // Getters
        public String getName() { return name; }
        public String getStatAffected() { return statAffected; }
        public int getModifierValue() { return modifierValue; }
        public static int getCost() { return cost; }


    }
    //Player Class
    public static class Player {

        private static ArrayList<Car> carsOwned;
        private static ArrayList<Part> partsOwned;
        private static int money;
        private final String name;
        private final int difficulty;
        private final int season_length;
        // ?? I could not use the partsOwned therefore intelij suggested to create this
        public boolean getPartsOwned;

        public Player(String name, int difficulty, int season_length, int money) {
            this.name = name;
            this.difficulty = difficulty;
            this.season_length = season_length;
            this.money = money;
            this.carsOwned = new ArrayList<>();
            this.partsOwned = new ArrayList<>();

        }

        // Getters
        public ArrayList<Car> getCarsOwned() {return carsOwned;}

        public ArrayList<Part> getPartsOwned(){return partsOwned;}

        public static int getMoney() {return money;}

        public String getName() {return name;}

        public int getDifficulty() {return difficulty;}

        public int getSeason() { return season_length;}

        public static void addPart(Part part){partsOwned.add(part);}
        // remove later, setMoney not needed
        public void setMoney(int amount){this.money = amount;}

        public static void deductMoney(int amount){money -= amount;}

        public void addMoney(int amount){this.money += amount;}

        public static void addCar(Car car){carsOwned.add(car);}

        public static boolean removeCar(Car car){
            return carsOwned.remove(car);
        }

        public boolean removePart(Part part) {
            return partsOwned.remove(part);
        }


        public boolean canAfford(int cost) {
            return money >= cost;
        }


        public boolean ownsCar(Car car) {
            return carsOwned.contains(car);
        }


        public boolean ownsPart(Part part) {
            return partsOwned.contains(part);
        }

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

        @Override
        public String toString() {
            return "Player: " + name +
                    "\nMoney: $" + money +
                    "\nDifficulty: " + difficulty +
                    "\nSeason Length: " + season_length +
                    "\nCars Owned: " + carsOwned.size() +
                    "\nParts Owned: " + partsOwned.size();
        }


    }
    //Shop with
    public class Shop_Handler {
        private ArrayList<Car> cars;

        public Shop_Handler(){this.cars = new ArrayList<>();}

        public Shop_Handler(ArrayList<Car> cars){
            this.cars = cars;
        }

        public boolean buyCar(Player player, Car car){
            if(Car.getCost() >= Player.getMoney()){
                Player.deductMoney(Car.getCost());
                System.out.println("New car!");
                Player.addCar(car);
                this.cars.remove(car);
                return true;
            }
            return false;
        }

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

        public String viewCar(Car car){
            return car.toString();
        }

        public boolean buyPart(Player player, Part part){
            if(Player.getMoney() >= Part.getCost()){
                Player.deductMoney(part.getCost());
                Player.addPart(part);
                return true;

            }
            return false;

        }

        public String viewPart(Part part) {
            return part.toString();
        }


    }

    class Garage_Handler{
        // view car
        // view parts
        // sell car?
        // sell parts?
        // see upgrades avaible and can let players upgrade
        // redo an upgrade?
        private ArrayList<Part> parts;

        public Garage_Handler(){this.parts = new ArrayList<>();}

        public Garage_Handler(ArrayList<Part> parts){
            this.parts = parts;
        }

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

        public boolean sellPart(Player player, Part part){
            if(player.getPartsOwned().size() <= 1){
                System.out.println("You cannot sell your last part!");
                return false;
            }
            player.addMoney(part.getCost());
            System.out.print("Part Sold!");
            player.removePart(part);
            return true;
        }

        public String viewCar(Car car){
            return car.toString();
        }

        public boolean buyPart(Player player, Part part){
            if(Player.getMoney() >= Part.getCost()){
                Player.deductMoney(part.getCost());
                Player.addPart(part);
                return true;

            }
            return false;

        }

        public String viewPart(Part part) {
            return part.toString();
        }
        public void viewAvailableUpgrades(Car car) {
            System.out.println("Current Upgrade Level: " + car.getUpgradeLevel());
            if (car.canUpgrade()) {
                System.out.println("Next Upgrade Cost: $" + car.getUpgradeCost());
            } else {
                System.out.println("This car is fully upgraded.");
            }
        }

        public boolean upgradeCar(Player player, Car car) {
            if (!car.canUpgrade()) {
                System.out.println("Max upgrade level reached.");
                return false;
            }

            int cost = car.getUpgradeCost();
            if (player.getMoney() < cost) {
                System.out.println("Not enough money to upgrade.");
                return false;
            }

            player.deductMoney(cost);
            car.upgrade();
            System.out.println("Car upgraded to level " + car.getUpgradeLevel());
            return true;
        }

        // Reset (undo) the last upgrade
        public boolean resetLastUpgrade(Player player, Car car) {
            if (car.getUpgradeLevel() <= 0) {
                System.out.println("No upgrades to reset.");
                return false;
            }
            car.downgrade();
            int refundAmount = car.getUpgradeCost();
            player.addMoney(refundAmount);
            System.out.println("Upgrade reverted. Refunded $" + refundAmount);
            return true;
        }


    }



    /**
     * Entry point which runs the javaFX application
     * Due to how JavaFX works we must call MainWindow.launchWrapper() from here,
     * trying to run MainWindow itself will cause an error
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        System.out.println("Hello");
        MainWindow.launchWrapper(args);
    }
}
