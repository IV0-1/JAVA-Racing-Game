package seng201.team0.services;

import java.util.Random;

import seng201.team0.models.*;
/**
 * Service class that determines crash probability for vehicles based on reliability.
 * Uses deterministic randomization (fixed seed) for reproducible crash simulations.
 */
public class CrashService {

    private boolean hasCrashed;
    private Random random;
    private Car car;
    /** Fixed randomization seed for consistent crash simulations */
    private static final int SEED = 201;
    /**
     * Creates crash service for a specific vehicle
     * @param car Vehicle to monitor for crash potential
     */
    public CrashService(Car car) {
        this.car = car;
        this.random = new Random(SEED);
        this.hasCrashed = false;
    }
    /**
     * Calculates and executes crash check with following probability formula:
     *   Base crash chance: 20%
     *   Reliability mitigation: 1% reduction per 5 reliability points
     *   Minimum crash chance: 1%
     * Crash state persists after first occurrence (can only crash once per instance)
     *
     * @return true if crash occurs, false otherwise
     * @implNote Prints crash announcement to System.out on first crash
     */
    public boolean checkForCrash() {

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
