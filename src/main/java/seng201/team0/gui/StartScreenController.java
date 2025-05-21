package seng201.team0.gui;
import seng201.team0.GameManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.*;
import java.util.*;
import java.util.regex.Pattern;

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

    // This will be null if not in FXML
    @FXML
    private Label validationMessage;

    // Regex pattern for validating name (letters and numbers only, no special characters)
    private final Pattern validNamePattern = Pattern.compile("^[a-zA-Z0-9]+$");

    /**
     * Initializes UI state by disabling the start button and setting up listeners
     */
    @FXML
    private void initialize() {
        StartButton.setDisable(true);

        // If validationMessage exists in FXML, set it up
        if (validationMessage != null) {
            validationMessage.setVisible(false);
            validationMessage.setTextFill(javafx.scene.paint.Color.RED);
        }

        // Add a listener to validate the name in real-time
        NameField.textProperty().addListener((observable, oldValue, newValue) -> {
            validateName(newValue);
        });
    }

    /**
     * Validates name based on requirements:
     * - Between 3 and 15 characters
     * - No special characters (only letters and numbers)
     *
     * @param name The name to validate
     * @return True if name is valid, false otherwise
     */
    private boolean isValidName(String name) {
        // Check length constraint (3-15 characters)
        if (name.length() < 3 || name.length() > 15) {
            return false;
        }

        // Check for special characters
        return validNamePattern.matcher(name).matches();
    }

    /**
     * Displays a validation message by setting text on validationMessage label if it exists
     *
     * @param message The message to display
     * @param show Whether to show or hide the message
     */
    private void displayValidationMessage(String message, boolean show) {
        if (validationMessage != null) {
            validationMessage.setText(message);
            validationMessage.setVisible(show);
        } else {
            // Just log to console if no label exists
            if (show) {
                System.out.println("Validation message: " + message);
            }
        }
    }

    /**
     * Validates name and updates UI elements based on validation result
     * Also displays appropriate messages for validation errors
     *
     * @param name The name to validate
     */
    private void validateName(String name) {
        if (isValidName(name)) {
            getGameManager().setPlayer(name);
            StartButton.setDisable(false);
            // Reset error styling
            NameField.setStyle("-fx-border-color: inherit;");
            // Hide validation message
            displayValidationMessage("", false);
        } else {
            StartButton.setDisable(true);
            // Add visual indication of invalid input
            NameField.setStyle("-fx-border-color: red;");

            // Create appropriate error message based on validation failure
            String errorMessage = "";
            if (name.isEmpty()) {
                errorMessage = "Name cannot be empty";
            } else if (name.length() < 3 || name.length() > 15) {
                errorMessage = "Name must be at least 3 characters long and cannot exceed 15 characters";
            }
            if (!validNamePattern.matcher(name).matches()) {
                showAlert(Alert.AlertType.ERROR, "Invalid Name", "Name can only contain letters and numbers.");
                return;

            }
            // Display validation message
            displayValidationMessage(errorMessage, true);
        }
    }

    /**
     * Validates name input in real-time and controls start button state
     * @param event The text input event
     */
    @FXML
    void nameEntered(ActionEvent event) {
        String name = NameField.getText();
        validateName(name);
        StartButton.setDisable(true);

    }
    /**
     * Handles game start initiation with final validation
     * @param event The button click event
     */
    @FXML
    void onStartClicked(ActionEvent event) {
//        String name = NameField.getText().trim();
//
//        // Final validation before proceeding
//        if (name.length() < 3) {
//            showAlert(Alert.AlertType.ERROR, "Invalid Name", "Name must be at least 3 characters long.");
//            return;
//        }
//
//        if (name.length() > 15) {
//            showAlert(Alert.AlertType.ERROR, "Invalid Name", "Name cannot exceed 15 characters.");
//            return;
//        }
//
//        if (!validNamePattern.matcher(name).matches()) {
//            showAlert(Alert.AlertType.ERROR, "Invalid Name", "Name can only contain letters and numbers.");
//            return;
//        }

        getGameManager().difficultyScreenEnter();

        System.out.println(NameField.getText());
        System.out.println(getGameManager().getPlayer().getName());
    }

    /**
     * Constructs a StartScreenController with game manager reference
     * @param manager The game state manager
     */
    public StartScreenController(GameManager manager) {
        super(manager);}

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
     * Displays validation alerts to the user when trying to proceed with invalid input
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