package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Player;

import java.util.List;
/**
 * The {@code Garage_Handler} class is responsible for managing the garage functionalities
 * of a {@link Player}, including accessing owned cars and parts, and allowing the player
 * to sell them for in-game currency.
 * This class acts as a bridge between the player data and garage UI or logic,
 * encapsulating operations such as listing owned assets and handling their sales.
 */
public class Garage_Handler {

    /** The player whose garage is being managed. */
    private final Player player;

    /**
     * Constructs a {@code Garage_Handler} for a given player.
     *
     * @param player the {@link Player} whose garage will be handled
     */
    public Garage_Handler(Player player) {
        this.player = player;
    }

    /**
     * Returns the list of cars owned by the player.
     *
     * @return a {@code List<Car>} representing the player's owned cars
     */
    public List<Car> getOwnedCars() {
        return player.getCarsOwned();
    }

    /**
     * Returns the list of parts owned by the player.
     *
     * @return a {@code List<Part>} representing the player's owned parts
     */
    public List<Part> getOwnedParts() {
        return player.getPartsOwned();
    }

    /**
     * Attempts to sell a car owned by the player.
     * If the car exists in the player's collection, it is removed and its cost
     * is added to the player's money.
     *
     * @param car the {@link Car} to be sold
     * @return {@code true} if the car was successfully sold, {@code false} otherwise
     */
    public boolean sellCar(Car car) {
        if (player.getCarsOwned().contains(car)) {
            player.addMoney(car.getCost());
            player.getCarsOwned().remove(car);
            return true;
        }
        return false;
    }

    /**
     * Attempts to sell a part owned by the player.
     * If the part exists in the player's inventory, it is removed and its cost
     * is added to the player's money.
     *
     * @param part the {@link Part} to be sold
     * @return {@code true} if the part was successfully sold, {@code false} otherwise
     */
    public boolean sellPart(Part part) {
        if (player.getPartsOwned().contains(part)) {
            player.addMoney(part.getCost());
            player.getPartsOwned().remove(part);
            return true;
        }
        return false;
    }
}