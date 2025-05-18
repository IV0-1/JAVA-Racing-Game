package seng201.team0.models;

import seng201.team0.models.routes.Aranui;
import seng201.team0.models.routes.Istanbul;
import seng201.team0.models.routes.Route;
import seng201.team0.models.routes.Vegas;

import java.util.ArrayList;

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

    public Player(String name) {
        this.name = name;
        this.carsOwned = new ArrayList<>();
        this.partsOwned = new ArrayList<>();
        this.money = 40000;
        this.season_length = 20;
        addStarterItems();

        this.routePicked = routesList.get(0);
    }

    public Player(String name, int season_length, int money) {
        this.name = name;
        this.season_length = season_length;
        this.money = money;
        this.carsOwned = new ArrayList<>();
        this.partsOwned = new ArrayList<>();
        addStarterItems();
    }

    private void addStarterItems() {
        Car starterCar = new Car("Fonda Hit", 10, 10, 10, 10, 10, "/images/silver_car.png");
        carsOwned.add(starterCar);
        this.carEquipped = starterCar;
    }

    private void addRoutes() {
        routesList.add(new Aranui());
        routesList.add(new Vegas());
        routesList.add(new Istanbul());
    }

    // Getters
    public ArrayList<Car> getCarsOwned() {
        return carsOwned;
    }

    public ArrayList<Part> getPartsOwned() {
        return partsOwned;
    }

    public ArrayList<Route> getRoutesList() {
        return routesList;
    }

    public Route getRoutePicked() {
        return routePicked;
    }

    public int getMoney() {
        return money;
    }

    public String getName() {
        return name;
    }

    public Car getCarEquipped() {
        return carEquipped;
    }

    public int getSeason() {
        return season_length;
    }

    // Setters and actions
    public void setName(String name) {
        this.name = name;
    }

    public void setCarEquipped(Car car) {
        if (carsOwned.contains(car)) {
            this.carEquipped = car;
        } else {
            throw new IllegalArgumentException("Player does not own this car");
        }
    }

    public void setRoutePicked(int i) {
        if ( i <= 2) {
            this.routePicked = routesList.get(i);
        } else {
            throw new IllegalArgumentException("Index error");
        }
    }

    public void addPart(Part part) {
        partsOwned.add(part);
    }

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
