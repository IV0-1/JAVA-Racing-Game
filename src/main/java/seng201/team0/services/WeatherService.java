package seng201.team0.services;

import java.util.Random;

import seng201.team0.models.*;

public class WeatherService {

    private Random random;
    private static final int SEED = 201;

    public WeatherService() {
        this.random = new Random(SEED); // Using the same seed as other services for consistency
    }

    /**
     * Checks if the weather is too bad. Base chance of 10 percent but is increased/decreased with multipier
     * @param multiplier for weather
     * @return isBadWeather boolean
     */
    public boolean weatherBad(double multiplier) {
        // 30% chance of bad weather
        double badWeatherChance = 10.0 * multiplier;

        // Generate random number between 0-100
        double randomValue = random.nextDouble() * 100;

        // Check if weather is bad
        boolean isBadWeather = randomValue < badWeatherChance;

        if (isBadWeather) {
            System.out.println("Weather conditions are bad!");
        }

        return isBadWeather;
    }
}
