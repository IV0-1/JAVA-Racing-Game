package seng201.team0.models;

public class Part {
    private final String name;
    //
    private final String statAffected;
    private final int modifierValue;
    private static int cost = 0;

    public Part(String name, String statAffected, int modifierValue, int cost) {
        this.name = name;
        this.statAffected = statAffected;
        this.modifierValue = modifierValue;
        this.cost = cost;
    }

    // Getters
    public String getName() { return name; }
    public String getStatAffected() { return statAffected; }
    public int getModifierValue() { return modifierValue; }
    public static int getCost() { return cost; }
}