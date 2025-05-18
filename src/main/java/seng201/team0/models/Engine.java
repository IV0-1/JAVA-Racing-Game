package seng201.team0.models;

public class Engine extends Part {
    public Engine(String name, int cost, int value) {
        super(name, "Speed", cost, value);
    }

    @Override
    public void applyEffect(Car car) {
        car.setSpeed(car.getSpeed() * 2);
    }
}