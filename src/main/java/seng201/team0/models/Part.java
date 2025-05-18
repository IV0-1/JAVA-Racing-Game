package seng201.team0.models;

public abstract class Part {
    protected  String name;
    private final String statAffected;
    private final int AffectedValue;
    protected  int cost = 0;

    public Part(String name, String statAffected, int cost, int AffectedValue) {
        this.name = name;
        this.statAffected = statAffected;
        this.AffectedValue = AffectedValue;
        this.cost = cost;
    }

    public abstract void applyEffect(Car car);


    // Getters
    public String getName() { return name; }
    public String getStatAffected() { return statAffected; }
    public int getAffectedValue() { return AffectedValue; }
    public int getCost() { return cost; }


//    public static class Engine extends Part {
//        public Engine(String name, int cost, int AffectedValue) {
//            super(name, "Speed", cost, AffectedValue);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setSpeed(car.getSpeed() + this.getAffectedValue());
//        }
//    }
//
//    public static class Tank extends Part {
//        public Tank(String name, int cost, int AffectedValue) {
//            super(name, "Fuel Capacity", cost, AffectedValue);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setFuelEconomy(this.getAffectedValue() + car.getFuelEconomy());}
//
//    }
//
//    public static class Body extends Part {
//        public Body(String name, int cost, int AffectedValue) {
//            super(name, "Reliability", cost, AffectedValue);
//        }
//
//        @Override
//        public void applyEffect(Car car) {
//            car.setReliability(car.getReliability() + this.getAffectedValue()); // Example effect
//        }
//    }

    public static class Suspension extends Part{
        public Suspension(String name, int cost, int AffectedValue){
            super(name,"Handling",cost,AffectedValue);
        }

        @Override
        public void applyEffect(Car car) {
            car.setHandling((int) (car.getHandling() + this.getAffectedValue())); // Example effect
        }
    }


}