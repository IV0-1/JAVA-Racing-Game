package seng201.team0.services;

import seng201.team0.models.Car;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CarService {


    private final Random random;

    // Define car image paths
    private final String[] carImages = {
            "/images/formula_car.png",
            "/images/rally_car.png",
            "/images/sports_car.png",
            "/images/vintage_car.png"
    };

    // Define car names
    private final String[] carNames = {
            "MacLarry Machine", "Rally Beast", "Sports Demon", "Bames Jond's Car",
            "Past and Prius", "Mum's Car", "Teth-la Road-thter", "Appord Cruiser",
            "Batmomovile", "Turbo Jet", "Thunder Bolt", "Lightning"
    };

    public CarService() {
        this.random = new Random();
    }

    /**
     * Generate a random car with random attributes
     * @return a randomly generated Car
     */
    public Car getRandomCar() {
        Random random = new Random();

        String name = carNames[random.nextInt(carNames.length)];
        int speed = 5 + random.nextInt(16);  // Speed between 5-20
        int handling = 5 + random.nextInt(16);  // Handling between 5-20
        int reliability = 5 + random.nextInt(16);  // Reliability between 5-20
        int fuelEconomy = 5 + random.nextInt(16);  // Fuel economy between 5-20
        int cost = 500 + random.nextInt(1500);  // Cost between 500-2000
        String image = carImages[random.nextInt(carImages.length)];

        return new Car(name, speed, handling, reliability, fuelEconomy, cost, image);
    }

    /**
     * Generate a list of random cars
     * @param count the number of cars to generate
     * @return a list of randomly generated cars
     */
    public List<Car> getRandomCars(int count) {
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            cars.add(getRandomCar());
        }
        return cars;
    }
}
