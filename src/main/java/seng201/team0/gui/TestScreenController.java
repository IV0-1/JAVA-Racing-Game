package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import seng201.team0.GameManager;
import seng201.team0.services.CarService;
import seng201.team0.models.Car;
import seng201.team0.services.CrashService;
import seng201.team0.services.StrangerService;
import seng201.team0.services.WeatherService;

import javax.swing.plaf.synth.SynthTextAreaUI;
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

    //Track Crash/Stranger/Weather points
    private boolean checkpoint10 = false;
    private boolean checkpoint20 = false;
    private boolean checkpoint30 = false;
    private boolean checkpoint40 = false;
    private boolean checkpoint60 = false;
    private boolean checkpoint70 = false;
    private boolean checkpoint80 = false;
    private boolean checkpoint90 = false;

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
    private CrashService crashService;
    private StrangerService strangerService;
    private WeatherService weatherService;

    /**
     * Initializes race state and UI components
     */
    @FXML
    public void initialize() {
        carService = new CarService();
        crashService = new CrashService(getGameManager().getPlayer().getCarEquipped());
        strangerService = new StrangerService();
        weatherService = new WeatherService();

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

        Platform.runLater(() -> {
            trackLabel.setText("Route: " + getGameManager().getPlayer().getRoutePicked().getTrackName());
        });
    }
    /**
     * Calculates and updates race positions based on current distances
     */
    private void updatePlaces() {
        // Create arrays to track racers and their distances
        double[] distances = {playerDistance, racer1Distance, racer2Distance, racer3Distance, racer4Distance};
        int[] places = {1, 1, 1, 1, 1}; // Initialize all to first place

        if(playerCar.getCurrentFuel() < 0){
            playerPlace = 5;
        } else {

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
        checkpoint10 = false;
        checkpoint20 = false;
        checkpoint25 = false;
        checkpoint30 = false;
        checkpoint40 = false;
        checkpoint50 = false;
        checkpoint60 = false;
        checkpoint70 = false;
        checkpoint75 = false;
        checkpoint80 = false;
        checkpoint90 = false;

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
                    checkPoints();
                }
            }
        };
        gameLoop.start();
    }

    /**
     * Stops TestGame Loop
     */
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
            // Update progress bars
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

        // Update fuel bar
        Platform.runLater(this::updateFuelDisplay);
    }

    /**
     * Check refuel points at 25, 50, and 75 percent of each track.
     */
    private void checkPoints() {
        double progress = playerDistance / trackDistance;

        if (!gameOver){

            // 10% checkpoint
            if (!checkpoint10 && progress >= 0.10 && progress < 0.20) {
                checkpoint10 = true;
                checkEvents();
            }

            // 20% checkpoint
            if (!checkpoint20 && progress >= 0.20 && progress < 0.30) {
                checkpoint20 = true;
                checkEvents();
            }

            // 25% checkpoint
            if (!checkpoint25 && progress >= 0.25 && progress < 0.30) {
                checkpoint25 = true;
                showRefuelDialog("25%");
            }

            // 30% checkpoint
            if (!checkpoint30 && progress >= 0.30 && progress < 0.40) {
                checkpoint30 = true;
                checkEvents();
            }

            // 40% checkpoint
            if (!checkpoint40 && progress >= 0.40 && progress < 0.50) {
                checkpoint40 = true;
                checkEvents();
            }

            // 50% checkpoint
            if (!checkpoint50 && progress >= 0.50 && progress < 0.60) {
                checkpoint50 = true;
                showRefuelDialog("50%");
            }

            // 60% checkpoint
            if (!checkpoint60 && progress >= 0.60 && progress < 0.70) {
                checkpoint60 = true;
                checkEvents();
            }

            // 70% checkpoint
            if (!checkpoint70 && progress >= 0.70 && progress < 0.75) {
                checkpoint70 = true;
                checkEvents();
            }

            // 75% checkpoint
            if (!checkpoint75 && progress >= 0.75 && progress < 0.80) {
                checkpoint75 = true;
                showRefuelDialog("75%");
            }

            // 80% checkpoint
            if (!checkpoint80 && progress >= 0.80 && progress < 0.90) {
                checkpoint80 = true;
                checkEvents();
            }

            // 90% checkpoint
            if (!checkpoint90 && progress >= 0.90 && progress < 1.0) {
                checkpoint90 = true;
                checkEvents();
            }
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
        alert.setTitle("Pitstop Refuel");
        alert.setHeaderText("You've reached " + checkpoint + " of the track!");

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
     * Handle Crash event
     */
    private void showCrashDialog(){

            playerPaused = true;

            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Crashhhhh!");
                alert.setHeaderText("Your car crashed!");

                ButtonType yesButton = new ButtonType("Call Repair!");
                ButtonType noButton = new ButtonType("Retire");
                alert.getButtonTypes().setAll(yesButton, noButton);

                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == yesButton) {
                    // User chose to refuel
                    repairCar();
                } else {
                    gameOver = true;
                    stopTestGameLoop();
                    getGameManager().incrementRacesCompleted();
                    getGameManager().startMenuEnter();
                }
            });
    }

    /**
     * Handle Random Stranger event
     */
    private void showStrangerDialog(){

            playerPaused = true;

            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Random Event!");
                alert.setHeaderText("A Stranger has appeared!");

                ButtonType yesButton = new ButtonType("Pick up and drop off");
                ButtonType noButton = new ButtonType("Leave the person");
                alert.getButtonTypes().setAll(yesButton, noButton);

                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == yesButton) {
                    // User chose to refuel
                    pickUpStranger();
                } else {
                    playerPaused = false;
                }
            });
    }

    /**
     * Handle Weather Event
     */
    private void showWeatherDialog(){

            playerPaused = true;
            gameOver = true;

            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Severe Weather Warning!");
                alert.setHeaderText("Race is Cancelled!");
                alert.setContentText("Due to dangerous weather conditions, all races have been cancelled.");

                // Show alert and wait for user acknowledgment
                alert.showAndWait();

                // Stop the game loop
                stopTestGameLoop();

                // Return to the main menu or appropriate screen without counting this race
                getGameManager().incrementRacesCompleted();
                getGameManager().startMenuEnter();
            });
    }

    private void checkEvents(){
        if (weatherService.weatherBad(getGameManager().getPlayer().getRoutePicked().getrandomEventMultiplier())) {
            showWeatherDialog();
            return;
        }
        // Then check for crash events (second priority)
        if (crashService.checkForCrash(getGameManager().getPlayer().getRoutePicked().getrandomEventMultiplier())) {
            showCrashDialog();
            return;
        }
        // Finally check for stranger events (lowest priority)
        if (strangerService.pickedUpStranger(getGameManager().getPlayer().getRoutePicked().getrandomEventMultiplier())) {
            showStrangerDialog();
        }
    }


    /**
    * Handle refueling the car
    */
    private void refuelCar() {

    // Create a 1-second delay
    PauseTransition pause = new PauseTransition(Duration.seconds(1));
    pause.setOnFinished(event -> {
        // After delay, resume player movement
        playerPaused = false;
        playerCar.resetCurrentFuel();

        });
    pause.play();
    }

    /**
     * Handle refueling the car
     */
    private void repairCar() {
        // Create a 4-second delay
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            // After delay, resume player movement
            playerPaused = false;
        });
        pause.play();
    }

    private void pickUpStranger(){
        // Create a 4-second delay
        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(event -> {
            // After delay, resume player movement
            playerPaused = false;
            getGameManager().getPlayer().addMoney(1000);
        });
        pause.play();
    }

    /**
     * Handles race completion and reward calculation
     */
    private void checkGameOver() {

        if (playerDistance > trackDistance || playerCar.getCurrentFuel() < 0) {

            gameOver = true;
            stopTestGameLoop();

            playerCar.setCurrentFuel(playerCar.getMaxFuel());
            getGameManager().setPrevious_race_placement(playerPlace);

            award = award/playerPlace;
            getGameManager().getPlayer().addMoney(award);
            getGameManager().setLastRaceAward(award);

            getGameManager().incrementRacesCompleted();

            int races = getGameManager().getRacesCompleted();
            int season = getGameManager().getSeasonLength();

            Platform.runLater(() -> {
                if (races > season) {
                    getGameManager().endScreenEnter();
                } else {
                    getGameManager().placementScreenEnter();
                }
            });
        }
    }


    @FXML
    void onRetireClicked(ActionEvent event) {
        gameOver = true;
        stopTestGameLoop();
        playerCar.setCurrentFuel(playerCar.getMaxFuel());
        getGameManager().incrementRacesCompleted();
        getGameManager().placementScreenEnter();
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
