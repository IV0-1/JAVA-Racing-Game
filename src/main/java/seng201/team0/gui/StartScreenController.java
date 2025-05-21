package seng201.team0.gui;
import seng201.team0.GameManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import seng201.team0.GameManager;
import javafx.scene.control.*;

import java.util.*;

public class StartScreenController extends ScreenController {

    @FXML
    private TextField NameField;

    @FXML
    private Button StartButton;

    @FXML
    private void initialize() {
        StartButton.setDisable(true);
    }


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
     * Do all these 3 for each controller
     * @param manager
     */
    public StartScreenController(GameManager manager)
    {
        super(manager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/start.fxml";
    }

    @Override
    protected String getTitle() {
        return "Start Screen";
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
