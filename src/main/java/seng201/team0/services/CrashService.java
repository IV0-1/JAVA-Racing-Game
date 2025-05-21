package seng201.team0.services;

import java.util.Random;

import seng201.team0.models.*;

public class CrashService {

    private boolean hasCrashed;
    private Random random;
    private Car car;
    private static final int SEED = 201;

    public CrashService(Car car) {
        this.car = car;
        this.random = new Random(SEED);
        this.hasCrashed = false;
    }

    public boolean checkForCrash(double multiplier) {
        if (hasCrashed) {
            return true; // Car already crashed
        }

        // Simple crash calculation:
        // Base chance (20%) minus reliability factor
        // For reliability 100, crash chance is 0%
        // For reliability 0, crash chance is 20%
        double crashChance = Math.abs(80.00 * multiplier - car.getReliability());

        // Ensure crash chance is always at least 1% (even for very reliable cars)
        crashChance = Math.max(1.0, crashChance);

        // Generate random number between 0-100
        double randomValue = random.nextDouble() * 100;

        // Check if crash occurs
        boolean crashes = randomValue < crashChance;

        if (crashes) {
            this.hasCrashed = true;
            System.out.println(car.getName() + " has crashed!");
        }
        return crashes;
    }
}
