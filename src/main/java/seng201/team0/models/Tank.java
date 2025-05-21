package seng201.team0.models;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Represents a Fuel Tank part that improves fuel efficiency.
 * This {@link Part} implementation doubles the car's fuel economy when equipped.
 *
 * @see Part
 */
public class Tank extends Part {
    /**
     * Creates a new Tank part with specified attributes
     * @param name The display name of the tank
     * @param cost Purchase cost in currency units
     * @param value Efficiency multiplier value
     */

    public Tank(String name, int cost, int value) {
        super(name, "Handle", cost, value);
    }

    /**
     * Doubles the car's fuel economy rating when equipped
     * @param car The car to modify
     */
    @Override
    public void applyEffect(Car car) {
        car.setFuelEconomy((int) (car.getFuelEconomy()*2));}
    }