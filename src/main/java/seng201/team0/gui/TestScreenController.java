package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import seng201.team0.GameManager;
import seng201.team0.services.CarService;
import seng201.team0.models.Car;

import java.util.Optional;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the test racing screen that manages real-time race simulation.
 * Handles car physics, opponent AI, fuel management, and random events. Extends
 * {@link ScreenController} for common screen management functionality.
 */
public class TestScreenController extends ScreenController{

    // Race state
    // Player car state
    private Car playerCar;
    private Car racer1Car;
    private Car racer2Car;
    private Car racer3Car;
    private Car racer4Car;

    private double trackDistance  = 500;
    private double playerDistance = 1;
    private double racer1Distance = 1;
    private double racer2Distance = 1;
    private double racer3Distance = 1;
    private double racer4Distance = 1;

    private double playerSpeed = 1;
    private double racer1Speed = 1;
    private double racer2Speed = 1;
    private double racer3Speed = 1;
    private double racer4Speed = 1;

    private double racingTime = 0;
    private boolean gameOver = false;
    private boolean inTestGame = false;

    // Track if player car is paused for refueling
    private boolean playerPaused = false;

    // Track refuel checkpoints
    private boolean checkpoint25 = false;
    private boolean checkpoint50 = false;
    private boolean checkpoint75 = false;

    //Break Down System
    private boolean playerBrokenDown = false;
    private double breakdownRepairTime = 5.0; // seconds to repair
    private double breakdownTimer = 0;

    private int playerPlace = 1;
    private int racer1Place = 2;
    private int racer2Place = 3;
    private int racer3Place = 4;
    private int racer4Place = 5;

    public int award;

    // UI Components
    @FXML
    private ProgressBar racer1ProgressBar;

    @FXML
    private ProgressBar racer2ProgressBar;

    @FXML
    private ProgressBar racer3ProgressBar;

    @FXML
    private ProgressBar racer4ProgressBar;

    @FXML
    private ProgressBar playerProgressBar;

    @FXML
    private Label time;

    @FXML
    private Label racer1Label;

    @FXML
    private Label racer2Label;

    @FXML
    private Label racer3Label;

    @FXML
    private Label racer4Label;

    @FXML
    private Label playerLabel;

    @FXML
    private ProgressBar fuelBar;


    @FXML
    private Label trackLabel;


    @FXML
    private Label distanceLabel;


    // Services
    private AnimationTimer gameLoop;
    private CarService carService;

    /**
     * Initializes race state and UI components
     */
    @FXML
    public void initialize() {
        carService = new CarService();

        playerCar = getGameManager().getPlayer().getCarEquipped();
        playerSpeed = playerCar.getSpeed();

        // Initialize fuel based on car's fuel economy
        updateFuelDisplay();

        // Initialize distance
        trackDistance = getGameManager().getPlayer().getRoutePicked().getTrackDistance();
        award  = getGameManager().getPlayer().getRoutePicked().getAward();

        generateRandomRacers();
        updateLabels();
        startTestGameLoop();
    }
    /**
     * Calculates and updates race positions based on current distances
     */
    private void updatePlaces() {
        // Create arrays to track racers and their distances
        double[] distances = {playerDistance, racer1Distance, racer2Distance, racer3Distance, racer4Distance};
        int[] places = {1, 1, 1, 1, 1}; // Initialize all to first place

        // Calculate places based on distances (larger distance = better place)
        for (int i = 0; i < distances.length; i++) {
            for (int j = 0; j < distances.length; j++) {
                if (distances[j] > distances[i]) {
                    places[i]++; // If another racer is ahead, increment place (1st→2nd, etc.)
                }
            }
        }
        // Update individual place variables
        playerPlace = places[0];
        racer1Place = places[1];
        racer2Place = places[2];
        racer3Place = places[3];
        racer4Place = places[4];
    }
    /**
     * Updates fuel gauge display with current fuel level and color coding
     */
    private void updateFuelDisplay() {
        if (fuelBar != null) {
            double fuelPercentage = playerCar.getCurrentFuel() / playerCar.getMaxFuel();
            fuelBar.setProgress(fuelPercentage);

            // Change color based on fuel level
            if (fuelPercentage > 0.6) {
                fuelBar.setStyle("-fx-accent: green;");
            } else if (fuelPercentage > 0.3) {
                fuelBar.setStyle("-fx-accent: orange;");
            } else {
                fuelBar.setStyle("-fx-accent: red;");
            }
        }
    }
    /**
     * Starts the core racing simulation loop
     */
    private void startTestGameLoop(){

        stopTestGameLoop();
        gameOver = false;
        inTestGame = false;

        // Reset checkpoints
        checkpoint25 = false;
        checkpoint50 = false;
        checkpoint75 = false;
        playerPaused = false;

        gameLoop = new AnimationTimer() {
            private long lastUpdate = 0;
            private double totalTime = 0;

            @Override
            public void handle(long now) {
                if (lastUpdate == 0) {
                    lastUpdate = now;
                    return;
                }

                // Calculate elapsed time
                double elapsedSeconds = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;
                totalTime += elapsedSeconds;

                if (!inTestGame) {
                    inTestGame = true;
                    playerDistance = 1;
                    racer1Distance = 1;
                    racer2Distance = 1;
                    racer3Distance = 1;
                    racer4Distance = 1;
                    racingTime = 0;
                }

                if (inTestGame && !gameOver) {
                    racingTime += elapsedSeconds;
                    updateTestGameState(elapsedSeconds);
                    checkGameOver();
                    checkRefuelPoints();
                }
            }
        };
        gameLoop.start();
    }

    public void stopTestGameLoop(){
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }
    /**
     * Updates all race progress and car states
     * @param elapsedTime Time since last update in seconds
     */
    private void updateTestGameState(double elapsedTime){

        if (!playerPaused && !playerBrokenDown) {
            playerDistance += playerSpeed * elapsedTime;
            // Consume fuel when moving - improved calculation
            updateFuel(elapsedTime);
        } else if (playerBrokenDown) {
            // Handle breakdown repair
            breakdownTimer += elapsedTime;
            if (breakdownTimer >= breakdownRepairTime) {
                playerBrokenDown = false;
                breakdownTimer = 0;
                Platform.runLater(() -> {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Car Repaired");
                    alert.setHeaderText("Your car has been repaired!");
                    alert.setContentText("You can continue racing now.");
                    alert.showAndWait();
                });
            }
        }

        racer1Distance += racer1Speed * elapsedTime;
        racer2Distance += racer2Speed * elapsedTime;
        racer3Distance += racer3Speed * elapsedTime;
        racer4Distance += racer4Speed * elapsedTime;

        updatePlaces();

        System.out.println("Player distance: " + playerDistance + ", Progress: " + (playerDistance / trackDistance));
        System.out.println("Racer1 distance: " + racer1Distance + ", Progress: " + (racer1Distance / trackDistance));


        // Update UI on JavaFX application thread
        Platform.runLater(() -> {
            // Update progress bars (ensure values are between 0.0 and 1.0)
            playerProgressBar.setProgress(playerDistance/trackDistance);
            racer1ProgressBar.setProgress(racer1Distance/trackDistance);
            racer2ProgressBar.setProgress(racer2Distance/trackDistance);
            racer3ProgressBar.setProgress(racer3Distance/trackDistance);
            racer4ProgressBar.setProgress(racer4Distance/trackDistance);

            // Update time display
            time.setText(String.format("Time: %.2f", racingTime));

            //Update Distance on distnaceLabel
            if (distanceLabel != null) {
                distanceLabel.setText(String.format("Distance: %.1f / %.1f km",
                        playerDistance, trackDistance));
            }
        });
    }
    /**
     * Manages fuel consumption and UI updates
     * @param elapsedTime Time since last update in seconds
     */
    private void updateFuel(double elapsedTime) {
        // Calculate fuel consumption based on speed and fuel economy
        // Fuel economy is km per liter, so higher is better
        double fuelUsed = (playerSpeed * elapsedTime) / playerCar.getFuelEconomy();

        playerCar.deductFuel(fuelUsed);

        // Ensure fuel doesn't go below 0
        if (playerCar.getCurrentFuel() < 0) {
            playerCar.setCurrentFuel(0);
            // If out of fuel, slow down the car significantly
            playerSpeed = playerCar.getSpeed() * 0.3; // 30% of original speed
        }
        // Update fuel bar
        Platform.runLater(this::updateFuelDisplay);
    }
    /**
     * Checks player progress against refuel checkpoint milestones
     */
    private void checkRefuelPoints() {
        double progress = playerDistance / trackDistance;

        // 25% checkpoint
        if (!checkpoint25 && progress >= 0.25 && progress < 0.5) {
            checkpoint25 = true;
            showRefuelDialog("25%");
        }

        // 50% checkpoint
        if (!checkpoint50 && progress >= 0.5 && progress < 0.75) {
            checkpoint50 = true;
            showRefuelDialog("50%");
        }

        // 75% checkpoint
        if (!checkpoint75 && progress >= 0.75 && progress < 1.0) {
            checkpoint75 = true;
            showRefuelDialog("75%");
        }
    }

    /**
     * Shows refuel confirmation dialog at track checkpoints
     * @param checkpoint The percentage milestone reached (25%, 50%, 75%)
     */
private void showRefuelDialog(String checkpoint) {
    // Pause player's car
    playerPaused = true;

    // Create dialog in JavaFX thread
    Platform.runLater(() -> {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Refuel Opportunity");
        alert.setHeaderText("You've reached " + checkpoint + " of the track!");
        alert.setContentText("Do you want to refuel? It will take 2 seconds but your opponents will keep racing.");

        ButtonType yesButton = new ButtonType("Yes, refuel");
        ButtonType noButton = new ButtonType("No, continue racing");
        alert.getButtonTypes().setAll(yesButton, noButton);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == yesButton) {
            // User chose to refuel
            refuelCar();
        } else {
            // User chose to continue without refueling
            playerPaused = false;
        }
    });
}

    /**
    * Handle refueling the car
    */
    private void refuelCar() {

    // Create a 2-second delay
    PauseTransition pause = new PauseTransition(Duration.seconds(2));
    pause.setOnFinished(event -> {
        // After delay, resume player movement
        playerPaused = false;
        playerCar.resetCurrentFuel();

        });
    pause.play();
    }
    /**
     * Checks for random breakdown events based on car reliability
     * @param elapsedTime Time since last update in seconds
     */
    private void checkForRandomEvents(double elapsedTime) {
        // Only check for breakdown if not already broken down or paused
        if (!playerBrokenDown && !playerPaused && Math.random() < 0.0005) { // very small chance per frame
            // Check against car reliability (higher reliability = less chance of breakdown)
            double breakdownChance = 1.0 - (playerCar.getReliability() / 100.0);
            if (Math.random() < breakdownChance) {
                triggerBreakdown();
            }
        }
    }
    /**
     * Handles car breakdown scenario - stops player progress and initiates repair timer
     */
    private void triggerBreakdown() {
        playerBrokenDown = true;
        breakdownTimer = 0;

        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Car Breakdown");
            alert.setHeaderText("Your car has broken down!");
            alert.setContentText(String.format(
                    "Due to reliability issues, your car needs repairs.\n" +
                            "Repairs will take %.1f seconds.\n" +
                            "Your opponents will continue racing.",
                    breakdownRepairTime));
            alert.show();
        });
    }

    /**
     * Handles race completion and reward calculation
     */
    private void checkGameOver() {

        if (playerDistance > trackDistance) {
            gameOver = true;
            playerCar.setCurrentFuel(playerCar.getMaxFuel());
            getGameManager().setPrevious_race_placement(playerPlace);
            award = award/playerPlace;
            getGameManager().getPlayer().addMoney(award);
            getGameManager().setLastRaceAward(award);
            stopTestGameLoop();
            getGameManager().incrementRacesCompleted();
            int races = getGameManager().getRacesCompleted();
            int season = getGameManager().getSeasonLength();
            if (races >= season) {
                getGameManager().endScreenEnter();
            } else {
                getGameManager().placementScreenEnter();
            }

        }
    }

    /**
     * Generates a random racers for player to versus with.
     */
    private void generateRandomRacers() {
        // Generate random cars with different speeds for each racer
        racer1Car = carService.getRandomCar();
        racer2Car = carService.getRandomCar();
        racer3Car = carService.getRandomCar();
        racer4Car = carService.getRandomCar();

        // Set the speeds from the generated cars
        racer1Speed = racer1Car.getSpeed();
        racer2Speed = racer2Car.getSpeed();
        racer3Speed = racer3Car.getSpeed();
        racer4Speed = racer4Car.getSpeed();
    }
    // Set the label for the Npc and player as the names
    private void updateLabels(){
        playerLabel.setText(playerCar.getName());
        racer1Label.setText(racer1Car.getName());
        racer2Label.setText(racer2Car.getName());
        racer3Label.setText(racer3Car.getName());
        racer4Label.setText(racer4Car.getName());
    }

    /**
     * Creates a new RacingGameScreenController with the given GameManager
     * @param gameManager The game manager
     */
    public TestScreenController(GameManager gameManager) {
        super(gameManager);
    }
    /**
     * @return Path to test screen FXML file
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/test_screen.fxml";
    }
    /**
     * @return Title for racing screen
     */
    @Override
    protected String getTitle() {
        return "Racing Game";
    }

}
