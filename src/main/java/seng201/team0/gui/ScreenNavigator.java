package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.GameManager;

import java.io.IOException;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Central navigation manager for handling screen transitions and layout in a JavaFX application.
 * Manages the root container and coordinates loading of different application screens.
 */
public class ScreenNavigator {

    private final Stage stage;

    private final BorderPane rootPane;

    /**
     * Initializes the screen navigator with primary stage
     * @param stage The main JavaFX stage for the application
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(800);
        rootPane.setPrefWidth(1280);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }
    /**
     * Launches the initial start screen
     * @param gameManager The game state manager
     */
    public void launchStartScreen(GameManager gameManager){
        ScreenController controller = new StartScreenController(gameManager);
        launchScreen(controller);
    }
    /**
     * Launches the difficulty selection screen
     * @param gameManager The game state manager
     */
    public void launchDifficultyScreen(GameManager gameManager) {
        ScreenController controller = new DifficultyScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchStartMenuScreen(GameManager gameManager){
        ScreenController controller = new StartMenuScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchGarageScreen(GameManager gameManager){
        ScreenController controller = new GarageScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchShopScreen(GameManager gameManager){
        ScreenController controller = new ShopScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchGameScreen(GameManager gameManager) {
        ScreenController controller = new GameScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchTestScreen(GameManager gameManager) {
        ScreenController controller = new TestScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchPlacementScreen(GameManager gameManager) {
        ScreenController controller = new PlacementScreenController(gameManager);
        launchScreen(controller);
    }

    public void launchEndGameScreen(GameManager gameManager){
        ScreenController controller = new EndScreenController(gameManager);
        launchScreen(controller);
    }


    // Similar Javadoc comments for other launch methods:
    // launchStartMenuScreen(), launchGarageScreen(), launchShopScreen(),
    // launchGameScreen(), launchTestScreen(), launchPlacementScreen(),
    // launchEndGameScreen()

    /**
     * Core method for loading and displaying screens
     * @param controller The screen controller to initialize and display
     */
    private void launchScreen(ScreenController controller) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            setupLoader.setControllerFactory(param -> controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
