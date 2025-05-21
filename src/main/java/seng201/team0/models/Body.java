package seng201.team0.models;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Represents a Body part that can be equipped to a vehicle to improve reliability.
 * This concrete implementation of {@link Part} provides specific modifications to car statistics.
 *
 * @see Part
 */
public class Body extends Part {
    /**
     * Creates a new Body part with specified attributes
     * @param name The display name of the body part
     * @param cost Purchase cost in currency units
     * @param value Performance value of the part
     */
    public Body(String name, int cost, int value) {
        super(name, "Body", cost, value);
    }
    /**
     * Applies this body part's effect to a car, improving its reliability.
     * Increases the car's reliability by 25 points as a base modification.
     *
     * @param car The car to modify
     */
    @Override
    public void applyEffect(Car car) {
        car.setReliability((int) (car.getReliability() + 25)); // Example effect
    }
}
