package seng201.team0.gui;
import seng201.team0.GameManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import seng201.team0.GameManager;
import javafx.scene.control.*;
import java.util.*;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the initial player setup screen that handles name entry validation.
 * Serves as the entry point for new game sessions. Extends {@link ScreenController} for
 * common screen management functionality.
 */
public class StartScreenController extends ScreenController {
    // FXML UI Elements
    @FXML
    private TextField NameField;

    @FXML
    private Button StartButton;
    /**
     * Initializes UI state by disabling the start button
     */
    @FXML
    private void initialize() {
        StartButton.setDisable(true);
    }

    /**
     * Validates name input in real-time and controls start button state
     * @param event The text input event
     */
    @FXML
    void nameEntered(ActionEvent event) {
        String name = NameField.getText();

        if (!name.isEmpty()){
            getGameManager().setPlayer(name);
            StartButton.setDisable(false);
        }

        else {
            StartButton.setDisable(true);
        }
    }
    /**
     * Handles game start initiation with final validation
     * @param event The button click event
     */
    @FXML
    void onStartClicked(ActionEvent event) {
        String name = NameField.getText().trim();

        // Validate again on start click
        if (name.length() < 3 || name.length() > 15) {
            showAlert(Alert.AlertType.ERROR, "Invalid Name", "Name must be between 3 and 15 characters.");
            return;
        }

        getGameManager().difficultyScreenEnter();

        System.out.println(NameField.getText());
        System.out.println(getGameManager().getPlayer().getName());
    }

    /**
     * Constructs a StartScreenController with game manager reference
     * @param manager The game state manager
     */
    public StartScreenController(GameManager manager)
    {
        super(manager);
    }
    /**
     * @return Path to start screen FXML file
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/start.fxml";
    }
    /**
     * @return Title for start screen
     */
    @Override
    protected String getTitle() {
        return "Start Screen";
    }
    /**
     * Displays validation alerts to the user
     * @param type Alert severity level
     * @param title Dialog header text
     * @param message Content message
     */
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
