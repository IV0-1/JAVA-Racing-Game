package seng201.team0.services;

import seng201.team0.models.Player;
import seng201.team0.models.Car;
import seng201.team0.models.Part;


//import java.util.ArrayList;
//
//public class Shop_Handler {
//    private ArrayList<Car> cars;
//
//    public Shop_Handler(){this.cars = new ArrayList<>();}
//
//    public Shop_Handler(ArrayList<Car> cars){
//        this.cars = cars;
//    }
//
//    public boolean buyCar(Player player, Car car){
//        if(Car.getCost() >= Player.getMoney()){
//            Player.deductMoney(Car.getCost());
//            System.out.println("New car!");
////            Player.addCar(car);
//            this.cars.remove(car);
//            return true;
//        }
//        return false;
//    }

//    public boolean sellCar(Player player, Car car) {
//        if (player.getCarsOwned().size() <= 1) {
//            System.out.println("You cannot sell your last car!");
//            return false;
//        }
//
//        player.addMoney(car.getCost());
//        System.out.println("Car Sold!");
//        player.removeCar(car);
//        return true;
//    }

//    public String viewCar(Car car){
//        return car.toString();
//    }
//
//    public boolean buyPart(Player player, Part part){
//        if(Player.getMoney() >= Part.getCost()){
//            Player.deductMoney(part.getCost());
////            Player.addPart(part);
//            return true;
//
//        }
//        return false;
//
//    }

//    public String viewPart(Part part) {
//        return part.toString();
//    }
//
//
//}
