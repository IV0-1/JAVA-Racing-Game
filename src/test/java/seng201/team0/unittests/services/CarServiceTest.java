package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.services.CarService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarServiceTest {

    private CarService carService;

    @BeforeEach
    void setUpTest(){
        carService = new CarService();
    }

    @Test
    void testGetRandomCar(){
        Car car = carService.getRandomCar();

        assertNotNull(car, "Car should not be null");
        assertNotNull(car.getName(), "Car name should not be null");
        assertNotNull(car.getImage(), "Car image should not be null");
    }

    @Test
    void testGetValidRandomCars() {
        List<Car> cars = carService.getRandomCars(3);

        for (Car car : cars) {
            // Verify ranges for each car
            assertTrue(car.getSpeed() >= 80 && car.getSpeed() < 140);
            assertTrue(car.getHandling() >= 5 && car.getHandling() < 21);
            assertTrue(car.getReliability() >= 5 && car.getReliability() < 21);
            assertTrue(car.getFuelEconomy() >= 5 && car.getFuelEconomy() < 21);
            assertTrue(car.getCost() >= 500 && car.getCost() < 2000);
        }
    }

}
