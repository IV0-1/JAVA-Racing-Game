package seng201.team0.services;

import java.util.Random;

import seng201.team0.models.*;

public class StrangerService {

    private Random random;
    private static final int SEED = 201;

    public StrangerService(){
        this.random = new Random();
    }

    public boolean pickedUpStranger(){
        double strangerChance = Math.abs(50);
        double randomValue = random.nextDouble() * 100;
        boolean stranger = randomValue < strangerChance;

        if (stranger) {
            System.out.println("Picked up a stranger");
        }
        return  stranger;
    }
}
