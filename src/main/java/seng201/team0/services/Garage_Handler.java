package seng201.team0.services;
import seng201.team0.models.Player;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

import java.util.ArrayList;

class Garage_Handler{
    // view car
    // view parts
    // sell car?
    // sell parts?
    // see upgrades avaible and can let players upgrade
    // redo an upgrade?
    private ArrayList<Part> parts;

    public Garage_Handler(){this.parts = new ArrayList<>();}

    public Garage_Handler(ArrayList<Part> parts){
        this.parts = parts;
    }

    public boolean sellCar(Player player, Car car) {
        if (player.getCarsOwned().size() <= 1) {
            System.out.println("You cannot sell your last car!");
            return false;
        }

        player.addMoney(car.getCost());
        System.out.println("Car Sold!");
        player.removeCar(car);
        return true;
    }

    public boolean sellPart(Player player, Part part){
        if(player.getPartsOwned().size() <= 1){
            System.out.println("You cannot sell your last part!");
            return false;
        }
        player.addMoney(part.getCost());
        System.out.print("Part Sold!");
        player.removePart(part);
        return true;
    }

    public String viewCar(Car car){
        return car.toString();
    }

//    public boolean buyPart(Player player, Part part){
//        if(Player.getMoney() >= Part.getCost()){
//            Player.deductMoney(part.getCost());
////            Player.addPart(part);
//            return true;
//
//        }
//        return false;

    }

//    public String viewPart(Part part) {
//        return part.toString();
//    }
//    public void viewAvailableUpgrades(Car car) {
//        System.out.println("Current Upgrade Level: " + car.getUpgradeLevel());
//        if (car.canUpgrade()) {
//            System.out.println("Next Upgrade Cost: $" + car.getUpgradeCost());
//        } else {
//            System.out.println("This car is fully upgraded.");
//        }
//    }

//    public boolean upgradeCar(Player player, Car car) {
//        if (!car.canUpgrade()) {
//            System.out.println("Max upgrade level reached.");
//            return false;
//        }

//        int cost = car.getUpgradeCost();
//        if (player.getMoney() < cost) {
//            System.out.println("Not enough money to upgrade.");
//            return false;
//        }
//
//        player.deductMoney(cost);
//        car.upgrade();
//        System.out.println("Car upgraded to level " + car.getUpgradeLevel());
//        return true;
//    }
//
//    // Reset (undo) the last upgrade
//    public boolean resetLastUpgrade(Player player, Car car) {
//        if (car.getUpgradeLevel() <= 0) {
//            System.out.println("No upgrades to reset.");
//            return false;
//        }
//        car.downgrade();
//        int refundAmount = car.getUpgradeCost();
//        player.addMoney(refundAmount);
//        System.out.println("Upgrade reverted. Refunded $" + refundAmount);
//        return true;
//    }
//
//
//}