package seng201.team0.gui;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import seng201.team0.GameManager;

// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the Difficulty Selection screen in the game.
 * Handles user interactions for selecting game difficulty and season length.
 * Extends {@link ScreenController} to inherit common screen management functionality.
 */
public class DifficultyScreenController extends ScreenController{


    @FXML
    private Slider seaseonSlider;
    /**
     * Initializes the controller after its root element has been processed.
     * Sets up a listener on the season length slider to update game settings.
     */


    @FXML void initialize(){

        getGameManager().setSeasonLength((int) seaseonSlider.getValue());

        seaseonSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                getGameManager().setSeasonLength((int) seaseonSlider.getValue());
            }
        });
    }
    /**
     * Handles the Easy difficulty button click event.
     * Sets the game difficulty to easy and transitions to the next screen.
     *
     * @param event The ActionEvent triggered by clicking the Easy button
     */

    @FXML
    void onEasyClicked(ActionEvent event) {
        getGameManager().setDifficultyEasy();
        getGameManager().getPlayer().setMoney(25000);
        getGameManager().startMenuEnter();
    }
    /**
     * Handles the Hard difficulty button click event.
     * Sets the game difficulty to hard and transitions to the next screen.
     *
     * @param event The ActionEvent triggered by clicking the Hard button
     */

    @FXML
    void onHardClicked(ActionEvent event) {
        getGameManager().setDifficultyHard();
        getGameManager().getPlayer().setMoney(15000);
        getGameManager().startMenuEnter();
    }
    /**
     * Constructs a new DifficultyScreenController with the specified GameManager.
     *
     * @param manager The GameManager instance that controls the game state
     */


    public DifficultyScreenController(GameManager manager)
    {
        super(manager);
    }
    /**
     * Returns the path to the FXML file for this screen.
     *
     * @return String representing the path to the difficulty screen FXML file
     */

    @Override
    protected String getFxmlFile() {
        return "/fxml/difficulty_screen.fxml";
    }
    /**
     * Returns the title of this screen.
     *
     * @return String representing the title of the difficulty screen
     */

    @Override
    protected String getTitle() {
        return "Difficulty Screen";
    }
}
