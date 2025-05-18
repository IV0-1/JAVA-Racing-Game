package seng201.team0.models;

public class Tank extends Part {
    public Tank(String name, int cost, int value) {
        super(name, "Handle", cost, value);
    }

    @Override
    public void applyEffect(Car car) {
        car.setFuelEconomy((int) (car.getFuelEconomy()*2));}
    }