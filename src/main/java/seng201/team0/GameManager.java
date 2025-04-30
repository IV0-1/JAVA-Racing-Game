package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Player;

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
