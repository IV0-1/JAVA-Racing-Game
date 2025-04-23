package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Player;

public class GameManager {

    private final ScreenNavigator navigator;

    private Player player;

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


    public Player getPlayer(){
        return player;
    }

    public void setPlayer(String name){
        player = new Player(name);
    }
}
