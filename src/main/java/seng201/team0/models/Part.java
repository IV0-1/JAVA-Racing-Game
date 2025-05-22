package seng201.team0.models;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Abstract base class representing a vehicle part that modifies car statistics.
 * Provides common functionality for all concrete part implementations.
 *
 * @see Car
 */
public abstract class Part {
    protected  String name;
    private final String statAffected;
    private final int AffectedValue;
    protected  int cost = 0;
    /**
     * Creates a new Part with specified attributes
     * @param name Display name of the part
     * @param statAffected Car statistic this part modifies (e.g., "Handling")
     * @param cost Purchase cost in currency units
     * @param AffectedValue Magnitude of stat modification
     */
    public Part(String name, String statAffected, int cost, int AffectedValue) {
        this.name = name;
        this.statAffected = statAffected;
        this.AffectedValue = AffectedValue;
        this.cost = cost;
    }
    /**
     * Applies this part's effect to a car's statistics
     * @param car The car to modify
     */
    public abstract void applyEffect(Car car);


    // Getters
    /**
     * Returns name of Part
     * @return name
     */
    public String getName() { return name; }

    /**
     * Returns the stats affected by part
     * @return statAffected
     */
    public String getStatAffected() { return statAffected; }

    /**
     * The numerical value of this part's effect
     * @return AffectedValue
     */
    public int getAffectedValue() { return AffectedValue; }

    /**
     * Purchase cost of the part
     * @return cost
     */
    public int getCost() { return cost; }


}