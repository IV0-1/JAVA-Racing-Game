package seng201.team0.gui;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameManager;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the post-race placement screen that displays race results and earnings.
 * Shows final position and monetary awards from the last race. Extends {@link ScreenController}
 * for common screen management functionality.
 */
public class PlacementScreenController extends ScreenController {
    // FXML UI Elements
    @FXML
    private Label earningLabel;
    @FXML
    private Label placeLabel;
    /**
     * Initializes race result data in UI components
     */
    @FXML
    void initialize(){
        earningLabel.setText("$" + getGameManager().getLastRaceAward());
        placeLabel.setText(getGameManager().getPrevious_race_placement() + "st place");
    }
    /**
     * Handles navigation back to start menu
     * @param event The button click event
     */
    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }
    /**
     * Handles restarting the race
     * @param event The button click event
     */
    @FXML
    void onRaceAgainClicked(ActionEvent event) {
        getGameManager().testScreenEnter();
    }

    /**
     * Constructs a new PlacementScreenController with the specified GameManager
     * @param manager The game manager controlling application state
     */
    public PlacementScreenController(GameManager manager)
    {
        super(manager);
    }
    /**
     * @return Path to the FXML file for this screen
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/placement_screen.fxml";
    }
    /**
     * @return Title of the placement screen
     */
    @Override
    protected String getTitle() {
        return "Placement Screen";
    }
}
