package seng201.team0.services;

import seng201.team0.models.Car;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/**
 * Service class for generating randomized vehicle configurations.
 * Provides methods to create cars with random attributes for game content generation.
 */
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

    /**
     * Car Service Constructor
     */
    public CarService() {
        this.random = new Random();
    }

    /**
     * Generates a random car configuration with attributes in following ranges:
     *   Speed: 80-140
     *   Handling: 5-20
     *   Reliability: 5-20
     *   Fuel Economy: 5-20
     *   Cost: $500-$2000
     * Randomly selects from predefined:
     *   Names: 12 humorous options
     *   Images: 4 vehicle types
     * @return New Car instance with randomized attributes
     */
    public Car getRandomCar() {
        Random random = new Random();

        String name = carNames[random.nextInt(carNames.length)];
        int speed = 80 + random.nextInt(60);  // Speed between 80 - 140
        int handling = 5 + random.nextInt(16);  // Handling between 5-20
        int reliability = 5 + random.nextInt(16);  // Reliability between 5-20
        int fuelEconomy = 5 + random.nextInt(16);  // Fuel economy between 5-20
        int cost = 500 + random.nextInt(1500);  // Cost between 500-2000
        String image = carImages[random.nextInt(carImages.length)];

        return new Car(name, speed, handling, reliability, fuelEconomy, cost, image);
    }

    /**
     * Generates multiple random car configurations
     * @param count Number of cars to create (1-∞)
     * @return List of randomized Car objects
     */
    public List<Car> getRandomCars(int count) {
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            cars.add(getRandomCar());
        }
        return cars;
    }
}
