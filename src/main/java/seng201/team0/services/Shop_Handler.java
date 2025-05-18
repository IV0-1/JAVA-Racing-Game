package seng201.team0.services;

import seng201.team0.models.Player;
import seng201.team0.models.Car;
import seng201.team0.models.Part;




import java.util.ArrayList;

public class Shop_Handler {
    private ArrayList<Car> carsForSale;
    private ArrayList<Part> partsForSale;

    public Shop_Handler(){
        this.carsForSale = new ArrayList<>();
        this.partsForSale = new ArrayList<>();
        carsForSale.add(new Car("Formula Car", 20, 20, 20, 20, 20, "/images/formula_car.png"));
        carsForSale.add(new Car("Rally Car", 20, 20, 20, 20, 20, "/images/rally_car.png"));
        carsForSale.add(new Car("Sports Car", 20, 20, 20, 20, 20, "/images/sports_car.png"));
        carsForSale.add(new Car("Vintage", 20, 20, 20, 20, 20, "/images/vintage_car.png"));

        partsForSale.add(new Part.Engine("Engine Upgrade", 1000,100)); // Increases speed
        partsForSale.add(new Part.Tank("Extra Fuel Tank", 1000, 100));  // Increases fuel
        partsForSale.add(new Part.Body("Reinforced Body", 1000, 100));   // reliability
        partsForSale.add(new Part.Suspension("Racing Suspension", 1000, 100));   // Increases handling

    }

    public Shop_Handler(ArrayList<Car> cars, ArrayList<Part> parts){
        this.carsForSale = cars;
        this.partsForSale = parts;
    };

    public ArrayList<Car> getCarsForSale(){
      return carsForSale;
    };

    public ArrayList<Part> getPartsForSale() {
        return partsForSale;
    }

    public boolean buyCar(Player player, Car car){
        for (Car ownedCar : player.getCarsOwned()) {
            if (ownedCar.getName().equalsIgnoreCase(car.getName())) {
                System.out.println("Player already owns this car.");
                return false; // Indicate failure due to duplicate
            }
        }
        if(player.getMoney() >= car.getCost()){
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

    public boolean buyPart(Player player, Part part) {
        if (player.getMoney() >= part.getCost()) {
            player.deductMoney(part.getCost());
            // player.addPart(part); // Uncomment if you have this method
            partsForSale.remove(part); // Remove from shop
            System.out.println("Part Purchased!");
            return true;
        }
        return false;
    }


    public String viewPart(Part part) {
        return part.toString();
    }
}
