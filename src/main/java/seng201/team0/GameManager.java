package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Car;
import seng201.team0.models.Player;
import seng201.team0.models.routes.Aranui;
import seng201.team0.models.routes.Route;

import java.util.ArrayList;

public class GameManager {

    private final ScreenNavigator navigator;

    private Player player;

    private Route current_route;

    private enum Difficulty {
        Easy,
        Hard
    }

    private Difficulty myDifficulty = Difficulty.Easy;

    public GameManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchStartScreen(this);

        current_route = new Aranui();
    }

    public void startMenuEnter(){
        navigator.launchStartMenuScreen(this);
    }

    public void difficultyScreenEnter(){
        navigator.launchDifficultyScreen(this);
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

    public void testScreenEnter(){
        navigator.launchTestScreen(this);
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
//        player.addCar(new Car("Basic 2", 10, 10, 10, 10, 10));
    }

    /**
     * Create a new player with custom settings (fOR USE IN FUTURE)
     * @param name Player's name
     * @param seasonLength Season length
     * @param startingMoney Starting amount of money
     */
    public void setPlayer(String name, int seasonLength, int startingMoney) {
        player = new Player(name, seasonLength, startingMoney);
        // Add a basic starter car to the player
//        player.addCar(new Car("Basic", 10, 10, 10, 10, 10));
    }



    public void setDifficultyEasy() {
        myDifficulty = Difficulty.Easy;
    }

    public void setDifficultyHard() {
        myDifficulty = Difficulty.Hard;
    }

    public void setGameRoute(Route route) {
        current_route = route;
    }
}
