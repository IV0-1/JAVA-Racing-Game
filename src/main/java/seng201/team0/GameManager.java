package seng201.team0;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Car;
import seng201.team0.models.Player;
import seng201.team0.models.routes.Aranui;
import seng201.team0.models.routes.Route;

import java.util.ArrayList;
/**
 * The {@code GameManager} class is responsible for managing the core logic and state
 * of the racing game. It handles screen navigation, player initialization,
 * game settings such as difficulty and season length, and race progress tracking.
 */
public class GameManager {
    /** Manages transitions between different game screens. */
    private final ScreenNavigator navigator;

    /** The current player of the game. */
    private Player player;

    /** The route or track configuration for the current season. */
    private Route current_route;

    /** The number of races in the current season. */
    private int season_length;

    /** The number of races the player has completed so far. */
    private int racesCompleted;

    /** Placement (e.g. 1st, 2nd, etc.) in the most recent race. */
    private int previous_race_placement;

    /** The monetary award earned in the last race. */
    private int lastRaceAward;

    /**
     * Difficulty levels for the game.
     *   Easy - more forgiving gameplay
     *   Hard - more challenging gameplay
     */
    private enum Difficulty {
        Easy,
        Hard
    }

    /** The current difficulty setting (defaults to Easy). */
    private Difficulty myDifficulty = Difficulty.Easy;

    /**
     * Constructs a {@code GameManager} and launches the start screen.
     *
     * @param navigator the {@link ScreenNavigator} used to switch game screens
     */
    public GameManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchStartScreen(this);

        current_route = new Aranui();
    }

    /** Navigates to the start menu screen. */
    public void startMenuEnter(){
        navigator.launchStartMenuScreen(this);
    }

    /** Navigates to the difficulty selection screen. */
    public void difficultyScreenEnter(){
        navigator.launchDifficultyScreen(this);
    }

    /** Navigates to the garage screen. */
    public void garageScreenEnter(){
        navigator.launchGarageScreen(this);
    }

    /** Navigates to the shop screen. */
    public void shopScreenEnter(){
        navigator.launchShopScreen(this);
    }

    /** Navigates to the main game/race screen. */
    public void gameScreenEnter(){
        navigator.launchGameScreen(this);
    }

    /** Navigates to the test screen (possibly for debugging or testing features). */
    public void testScreenEnter(){
        navigator.launchTestScreen(this);
    }

    /** Navigates to the placement/results screen after a race. */
    public void placementScreenEnter(){navigator.launchPlacementScreen(this);}

    /** Navigates to the end game screen (e.g., after season ends). */
    public void endScreenEnter(){
        navigator.launchEndGameScreen(this);
    }

    /** Quits the application. */
    public void onQuitRequested() {
        System.exit(0);
    }

    /**
     * Returns the screen navigator instance.
     *
     * @return the {@link ScreenNavigator} used for screen transitions
     */
    public ScreenNavigator getNavigator(){
        return navigator;
    }


    /**
     * GetPlayer
     * @return player
     */
    public Player getPlayer(){
        return player;
    }


    /**
     * Get player's Season length
     * @return seasonLength
     */
    public int getSeasonLength(){
        return season_length;
    }

    /**
     * Set Player's Name
     * @param name
     */
    public void setPlayer(String name){
        player = new Player(name);
    }

    /**
     * Create a new player with custom settings
     * @param name Player's name
     * @param seasonLength Season length
     * @param startingMoney Starting amount of money
     */
    public void setPlayer(String name, int seasonLength, int startingMoney) {
        player = new Player(name, seasonLength, startingMoney);
    }

    /**
     * Sets the total number of races for the season.
     *
     * @param season_length an {@code int} representing season length
     */
    public void setSeasonLength(int season_length){
        this.season_length = season_length;
    }

    /**
     * Returns the current difficulty setting.
     *
     * @return the {@code Difficulty} enum (Easy or Hard)
     */
    public Difficulty getMyDifficulty(){
        return myDifficulty;
    }

    /** Sets the difficulty to Easy mode. */
    public void setDifficultyEasy() {
        myDifficulty = Difficulty.Easy;
    }

    /** Sets the difficulty to Hard mode. */
    public void setDifficultyHard() {
        myDifficulty = Difficulty.Hard;
    }

    /**
     * Sets the route/track to be used in the game.
     *
     * @param route the {@link Route} object to set
     */
    public void setGameRoute(Route route) {
        current_route = route;
    }

    /**
     * Sets the placement (position) in the last race.
     *
     * @param previous_race_placement the position (e.g., 1, 2, 3) in the last race
     */
    public void setPrevious_race_placement(int previous_race_placement){
        this.previous_race_placement = previous_race_placement;
    }

    /**
     * Gets the placement (position) from the last race.
     *
     * @return the race placement as an {@code int}
     */
    public int getPrevious_race_placement(){
        return previous_race_placement;
    }

    /**
     * Sets the reward received after the most recent race.
     *
     * @param lastRaceAward the reward amount
     */
    public void setLastRaceAward(int lastRaceAward) {
        this.lastRaceAward = lastRaceAward;
    }

    /**
     * Returns the amount of money awarded from the last race.
     *
     * @return the reward value as an {@code int}
     */
    public int getLastRaceAward(){
        return lastRaceAward;
    }

    /** Increments the number of races the player has completed by one. */
    public void incrementRacesCompleted(){
        racesCompleted++;
    }

    /**
     * Returns the total number of races completed by the player.
     *
     * @return the number of races completed
     */
    public int getRacesCompleted(){
        return  racesCompleted;
    }
}
