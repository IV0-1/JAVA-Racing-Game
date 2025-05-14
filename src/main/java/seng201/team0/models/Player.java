package seng201.team0.models;
import java.util.Random;
import java.util.ArrayList;

public class Player {

    private ArrayList<Car> carsOwned;
    private ArrayList<Part> partsOwned;
    private int money;
    private String name;
    private int season_length;
    private Car carEquipped;

    // ?? I could not use the partsOwned therefore intelij suggested to create this
    public boolean getPartsOwned;

    public Player(String name){
        this.name = name;
        this.carsOwned = new ArrayList<Car>();
        this.partsOwned = new ArrayList<Part>();
        this.money = 40000;
        this.season_length = 20;

        Car starterCar = new Car("Fonda Hit", 10, 10, 10, 10, 10, "/images/silver_car.png");
        carsOwned.add(starterCar);
        this.carEquipped = starterCar;
        addStarterItems();
        //carsOwned.add(new Car("Basic", 10, 10, 10, 10, 10));
    };

    public Player(String name, int season_length, int money) {
        this.name = name;
        this.season_length = season_length;
        this.money = money;
        this.carsOwned = new ArrayList<Car>();
        this.partsOwned = new ArrayList<Part>();
        addStarterItems();

    }

    private void addStarterItems() {
        carsOwned.add(new Car("Starter Car", 10, 10, 10, 10, 10));
        partsOwned.add(new Part("Starter Engine", "Speed", 5, 1000));
    }

    // Getters
    public ArrayList<Car> getCarsOwned() {
        return carsOwned;
    }

    public ArrayList<Part> getPartsOwned() {
        return partsOwned;
    }

    public int getMoney() {
        return money;
    }

    public String getName() {
        return name;
    }

    public Car getCarEquipped(){
        return carEquipped;
    }

    public int getSeason() {
        return season_length;
    }


    public void setName(String name){name = name;}

    public void setCarEquipped(Car car) {
        if (carsOwned.contains(car)) {
            this.carEquipped = car;
        } else {
            throw new IllegalArgumentException("Player does not own this car");
        }
    }

    public void addPart(Part part) {
        partsOwned.add(part);
    }

    // remove later, setMoney not needed
    public void setMoney(int amount) {
        money = amount;
    }

    public void deductMoney(int amount) {
        money -= amount;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public void addCar(Car car) {
        carsOwned.add(car);
    }

    public boolean removeCar(Car car) {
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
                "\nSeason Length: " + season_length +
                "\nCars Owned: " + carsOwned.size() +
                "\nParts Owned: " + partsOwned.size();
    }
}
