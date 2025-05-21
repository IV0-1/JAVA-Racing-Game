package seng201.team0.models;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Represents an Engine part that significantly increases vehicle speed.
 * This {@link Part} implementation doubles the car's speed when equipped.
 *
 * @see Part
 */
public class Engine extends Part {
    /**
     * Creates a new Engine part with specified attributes
     * @param name The display name of the engine
     * @param cost Purchase cost in currency units
     * @param value Performance value multiplier
     */
    public Engine(String name, int cost, int value) {
        super(name, "Speed", cost, value);
    }
    /**
     * Doubles the car's current speed when equipped
     * @param car The car to modify
     */

    @Override
    public void applyEffect(Car car) {
        car.setSpeed(car.getSpeed() * 2);
    }
}