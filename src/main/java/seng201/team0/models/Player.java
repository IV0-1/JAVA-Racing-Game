package seng201.team0.models;
import java.util.Random;
import java.util.ArrayList;

public class Player {

    private static ArrayList<Car> carsOwned;
    private static ArrayList<Part> partsOwned;
    private static int money;
    private static String name;
    private int difficulty;
    private int season_length;

    // ?? I could not use the partsOwned therefore intelij suggested to create this
    public boolean getPartsOwned;

    public Player(String name){
        this.name = name;
    };

    public Player(String name, int difficulty, int season_length, int money) {
        this.name = name;
        this.difficulty = difficulty;
        this.season_length = season_length;
        this.money = money;
        this.carsOwned = new ArrayList<Car>();
        this.partsOwned = new ArrayList<Part>();

    }

    // Getters
    public ArrayList<Car> getCarsOwned() {
        return carsOwned;
    }

    public ArrayList<Part> getPartsOwned() {
        return partsOwned;
    }

    public static int getMoney() {
        return money;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){name = name;}

    public int getDifficulty() {
        return difficulty;
    }

    public int getSeason() {
        return season_length;
    }

    public static void addPart(Part part) {
        partsOwned.add(part);
    }

    // remove later, setMoney not needed
    public void setMoney(int amount) {
        money = amount;
    }

    public static void deductMoney(int amount) {
        money -= amount;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public static void addCar(Car car) {
        carsOwned.add(car);
    }

    public static boolean removeCar(Car car) {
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
