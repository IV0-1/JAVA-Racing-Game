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

    private int season_length;

    private int racesCompleted;

    private int previous_race_placement;

    private int lastRaceAward;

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

    public void placementScreenEnter(){navigator.launchPlacementScreen(this);}

    public void endScreenEnter(){
        navigator.launchEndGameScreen(this);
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

    public int getSeasonLength(){
        return season_length;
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
    }

    public void setSeasonLength(int season_length){
        this.season_length = season_length;
    }

    public Difficulty getMyDifficulty(){
        return myDifficulty;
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


    public void setPrevious_race_placement(int previous_race_placement){
        this.previous_race_placement = previous_race_placement;
    }

    public int getPrevious_race_placement(){
        return previous_race_placement;
    }

    public void setLastRaceAward(int lastRaceAward) {
        this.lastRaceAward = lastRaceAward;
    }

    public int getLastRaceAward(){
        return lastRaceAward;
    }

    public void incrementRacesCompleted(){
        racesCompleted++;
    }

    public int getRacesCompleted(){
        return  racesCompleted;
    }
}
