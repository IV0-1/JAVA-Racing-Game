package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Player;

import java.util.List;

public class Garage_Handler {

    private final Player player;

    public Garage_Handler(Player player) {
        this.player = player;
    }

    public List<Car> getOwnedCars() {
        return player.getCarsOwned();
    }

    public List<Part> getOwnedParts() {
        return player.getPartsOwned();
    }

    public boolean sellCar(Car car) {
        if (player.getCarsOwned().contains(car)) {
            player.addMoney(car.getCost());
            player.getCarsOwned().remove(car);
            return true;
        }
        return false;
    }

    public boolean sellPart(Part part) {
        if (player.getPartsOwned().contains(part)) {
            player.addMoney(part.getCost());
            player.getPartsOwned().remove(part);
            return true;
        }
        return false;
    }
}