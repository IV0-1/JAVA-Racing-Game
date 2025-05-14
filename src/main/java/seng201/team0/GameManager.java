package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Car;
import seng201.team0.models.Player;

import java.util.ArrayList;

public class GameManager {

    private final ScreenNavigator navigator;

    private Player player;

    private String Difficulty = "Easy";

    public GameManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchStartScreen(this);
    }

    public void startMenuEnter(){
        navigator.launchStartMenuScreen(this);
    }

    public void garageScreenEnter(){
        navigator.launchGarageScreen(this);
    }

    public void shopScreenEnter(){
        navigator.launchShopScreen(this);
    }

    public void gameScreenEnter(){
        navigator.launchGameScreen(this);
    }

    public void onQuitRequested() {
        System.exit(0);
    }

    public ScreenNavigator getNavigator(){
        return navigator;
    }


    /**
     * GetPlayer
     * @return
     */
    public Player getPlayer(){
        return player;
    }

    /**
     * Set Player's Name
     * @param name
     */
    public void setPlayer(String name){
        player = new Player(name);
        //player.addCar(new Car("Basic 2", 10, 10, 10, 10, 10));
    }

    /**
     * Create a new player with custom settings (fOR USE IN FUTURE)
     * @param name Player's name
     * @param difficulty Game difficulty level
     * @param seasonLength Season length
     * @param startingMoney Starting amount of money
     */
    public void setPlayer(String name, int difficulty, int seasonLength, int startingMoney) {
        player = new Player(name, difficulty, seasonLength, startingMoney);
        // Add a basic starter car to the player
        player.addCar(new Car("Basic", 10, 10, 10, 10, 10));
    }


    /**
     * Set Game difficutly
     * @param difficulty
     */
    public String setDifficulty(String difficulty) {
        difficulty = difficulty;
        return difficulty;
    }
}
