package seng201.team0.models;

/**
 * Concrete implementation representing a suspension upgrade part.
 * Specifically modifies a car's handling Stats.
 */
public class Suspension extends Part{
    /**
     * Creates a new Suspension part
     * @param name Display name of the suspension
     * @param cost Purchase cost in currency units
     * @param AffectedValue Handling improvement value
     */
    public Suspension(String name, int cost, int AffectedValue){
        super(name,"Handling",cost,AffectedValue);
    }
    /**
     * Improves the car's handling by the part's affected value
     * @param car The car to modify
     */
    @Override
    public void applyEffect(Car car) {
        car.setHandling((int) (car.getHandling() + this.getAffectedValue())); // Example effect
    }
}