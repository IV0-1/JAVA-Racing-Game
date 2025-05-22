package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameManager;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the End Game screen in the application.
 * Handles the display and functionality of the end game screen.
 * Extends {@link ScreenController} to inherit common screen management functionality.
 */

public class EndScreenController extends ScreenController{


    @FXML
    private Label endScreenLabel;

    /**
     * Initialize
     */
    @FXML
    public void initialize(){
        endScreenLabel.setText("You have earned " + getGameManager().getPlayer().getMoney() + " dollars for you grandchildren!");
    }

    @FXML
    void onBackToStartClicked(ActionEvent event) {
        getGameManager().difficultyScreenEnter();
    }



    /**
     * Constructs a new EndScreenController with the specified GameManager.
     *
     * @param gameManager The GameManager instance that controls the game state and logic.
     *                    Must not be null.
     */
    public EndScreenController(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Gets the path to the FXML file that defines the layout of the end screen.
     *
     * @return String representing the file path to the end screen FXML file.
     *         Format: "/fxml/end_screen.fxml"
     */

    @Override
    protected String getFxmlFile() {
        return "/fxml/end_screen.fxml";
    }
    
    /**
     * Gets the title to be displayed for the end screen.
     *
     * @return String representing the title of the end screen.
     *         Current value: "Edn of Racing Game" (Note: Likely a typo, should be "End of Racing Game")
     */

    @Override
    protected String getTitle() {
        return "Edn of Racing Game";
    }


}
