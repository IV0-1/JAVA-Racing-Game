package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.GameManager;

public class FXAppEntry extends Application {

    /**
     * Opens the gui with a {@link ScreenNavigator} as the main screen
     * @param primaryStage The current fxml stage, handled by this JavaFX Application class
     */
    @Override
    public void start(Stage primaryStage) {
        new GameManager(new ScreenNavigator(primaryStage));
    }
}
