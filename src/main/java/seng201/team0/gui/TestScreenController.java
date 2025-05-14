package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import seng201.team0.GameManager;

public class TestScreenController extends ScreenController{


    private double trackDistance  = 100;
    private double playerDistance = 0;
    private double racer1Distance = 1;


    private double player_progress = 0;

    private double playerSpeed = 1;

    private double racingTime = 0;
    private boolean gameOver = false;
    private boolean inTestGame = false;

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



    private AnimationTimer gameLoop;


    @FXML
    public void initialize(){
        playerSpeed = getGameManager().getPlayer().getCarEquipped().getSpeed();
        startTestGameLoop();
    }

    private void startTestGameLoop(){

        stopTestGameLoop();
        gameOver = false;
        inTestGame = false;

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
//                    racer2Distance = 0;
//                    racer3Distance = 0;
//                    racer4Distance = 0;
                    playerProgressBar.setProgress(0);
                    racingTime = 0;
                }

                if (inTestGame && !gameOver) {
                    racingTime += elapsedSeconds;
                    updateTestGameState(elapsedSeconds);
                    checkGameOver();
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

    private void updateTestGameState(double elapsedTime){
        playerDistance += playerSpeed * elapsedTime;
        racer1Distance += racer1Distance * elapsedTime;

        System.out.println("Player distance: " + playerDistance + ", Progress: " + (playerDistance / trackDistance));
        System.out.println("Racer1 distance: " + racer1Distance + ", Progress: " + (racer1Distance / trackDistance));


        // Update UI on JavaFX application thread
        Platform.runLater(() -> {
            // Update progress bars (ensure values are between 0.0 and 1.0)
            playerProgressBar.setProgress(playerDistance/trackDistance);
            racer1ProgressBar.setProgress(racer1Distance/trackDistance);

            // Update time display
            time.setText(String.format("Time: %.2f", racingTime));
        });
    }

    private void checkGameOver() {

        if (playerDistance > trackDistance) {
            gameOver = true;
            stopTestGameLoop();
            getGameManager().startMenuEnter();
        }
    }

    /**
     * Creates a new RacingGameScreenController with the given GameManager
     * @param gameManager The game manager
     */
    public TestScreenController(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/test_screen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Racing Game";
    }

}
