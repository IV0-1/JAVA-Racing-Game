package seng201.team0.services;

import seng201.team0.models.Player;
import seng201.team0.models.Car;
import seng201.team0.models.Part;


import java.util.ArrayList;

public class Shop_Handler {
    private ArrayList<Car> carsForSale;

    public Shop_Handler(){
        this.carsForSale = new ArrayList<>();
        carsForSale.add(new Car("Car 2", 20, 20, 20, 20, 20));
        carsForSale.add(new Car("Car 3", 20, 20, 20, 20, 20));
        carsForSale.add(new Car("Car 4", 20, 20, 20, 20, 20));
        carsForSale.add(new Car("Car 5", 20, 20, 20, 20, 20));
    }

    public Shop_Handler(ArrayList<Car> cars){
        this.carsForSale = cars;
    }

    public ArrayList<Car> getCarsForSale(){
      return carsForSale;
    };

    public boolean buyCar(Player player, Car car){
        if(car.getCost() >= player.getMoney()){
            player.deductMoney(car.getCost());
            System.out.println("New car!");
//            player.addCar(car);
            this.carsForSale.remove(car);
            return true;
        }
        return false;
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

    public String viewCar(Car car){
        return car.toString();
    }

    public boolean buyPart(Player player, Part part){
        if(player.getMoney() >= part.getCost()){
            player.deductMoney(part.getCost());
//            player.addPart(part);
            return true;

        }
        return false;

    }

    public String viewPart(Part part) {
        return part.toString();
    }
}
