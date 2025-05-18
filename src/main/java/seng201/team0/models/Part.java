package seng201.team0.models;

public abstract class Part {
    protected  String name;
    //
    private final String statAffected;
    private final int modifierValue;
    protected  int cost = 0;

    public Part(String name, String statAffected, int modifierValue, int cost) {
        this.name = name;
        this.statAffected = statAffected;
        this.modifierValue = modifierValue;
        this.cost = cost;
    }

    public abstract void applyEffect(Car car);


    // Getters
    public String getName() { return name; }
    public String getStatAffected() { return statAffected; }
    public int getModifierValue() { return modifierValue; }
    public int getCost() { return cost; }


//    public static class Engine extends Part {
//        public Engine(String name, int cost, int value) {
//            super(name, "Speed", cost, value);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setSpeed(car.getSpeed() * 2);
//        }
//    }
//
//    public static class Tank extends Part {
//        public Tank(String name, int cost, int value) {
//            super(name, "Handle", cost, value);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setFuelEconomy(50);}
//
//    }
//
//    public static class Body extends Part {
//        public Body(String name, int cost, int value) {
//            super(name, "Body", cost, value);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setReliability(car.getReliability() + 25); // Example effect
//        }
//    }



}