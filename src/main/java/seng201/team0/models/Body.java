package seng201.team0.models;

public class Body extends Part {
    public Body(String name, int cost, int value) {
        super(name, "Body", cost, value);
    }

    @Override
    public void applyEffect(Car car) {
        car.setReliability((int) (car.getReliability() + 25)); // Example effect
    }
}
