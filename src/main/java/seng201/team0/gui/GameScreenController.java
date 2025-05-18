package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import seng201.team0.GameManager;
import seng201.team0.models.routes.Aranui;
import seng201.team0.models.routes.Route;

import java.util.HashSet;
import java.util.Set;

public class GameScreenController extends ScreenController{

    @FXML
    private Canvas gameCanvas;

    private GraphicsContext gc;
    private AnimationTimer gameLoop;

    // Screen dimensions
    private final int screenWidth = 800;
    private final int screenHeight = 600;

    // Track parameters
    private double fDistance = 0;     // Distance traveled around the track
    private double fCurvature = 0;    // Current track curvature
    private double fTrackCurvature = 0; // Target track curvature
    private int nTrackSection = 1;    // Current track section (0 is start/finish)

    // Car parameters
    private double fPlayerCurvature = 0; // Player position across the track, left to right
    private double fPlayerSpeed = 0;     // Player forward speed

//    // Track sections and curvatures
//    private final double[] trackSections = {
//            0.0, 2.0, -1.0, -2.0, 2.0,    // Straight
////            1.0, 1.0, 1.0, 1.0, 1.0,      // Right bend
////            0.0, 0.0, 0.0, 0.0, 0.0,      // Straight
////            1.0, 1.0, 1.0, 1.0, 1.0,      // Right bend
////            -1.0, -1.0, -1.0, -1.0, -1.0, // Left bend
////            0.0, 0.0, 0.0, 0.0, 0.0,      // Straight
////            -0.5, -0.5, -0.5, -0.5, -0.5, // Gentle left
////            0.0, 0.0, 0.0, 0.0, 0.0,      // Straight
////            0.5, 0.5, 0.5, 0.5, 0.5,      // Gentle right
////            0.0, 0.0, 0.0, 0.0, 0.0       // Straight (finish)
//    };

    // Track route
    private Route currentRoute;
    private double[] trackSections;

//    // Colors
//    private final Color GRASS_COLOR = Color.rgb(0, 128, 0);
//    private final Color COLOR_DARK_GREEN = Color.rgb(0, 64, 0);
//    private final Color COLOR_RED = Color.rgb(255, 0, 0);
//    private final Color COLOR_WHITE = Color.rgb(255, 255, 255);
//    private final Color COLOR_GREY = Color.rgb(128, 128, 128);
//    private final Color SKY_COLOR = Color.rgb(0, 0, 255);
//    private final Color COLOR_YELLOW = Color.rgb(255, 255, 0);
//    private final Color COLOR_BLACK = Color.rgb(0, 0, 0);

    // Key tracking
    private Set<KeyCode> keysPressed = new HashSet<>();

    // Game state
    private boolean gameOver = false;
    private boolean inGame = false;
    private int currentLap = 0;
    private double startDistance = 0;
    private double lapTime = 0;
    private double bestLapTime = Double.MAX_VALUE;

    /**
     * Creates a new RacingGameScreenController with the given GameManager
     * @param gameManager The game manager
     */
    public GameScreenController(GameManager gameManager) {
        super(gameManager);

        currentRoute = getGameManager().getPlayer().getRoutePicked();
        trackSections = currentRoute.getTrackSections();
    }

    @FXML
    public void initialize() {
        gc = gameCanvas.getGraphicsContext2D();

        currentRoute = getGameManager().getPlayer().getRoutePicked();
        trackSections = currentRoute.getTrackSections();

        Platform.runLater(() -> {
            // Set up key listeners
            gameCanvas.getScene().setOnKeyPressed(this::handleKeyPressed);
            gameCanvas.getScene().setOnKeyReleased(this::handleKeyReleased);

            // Give the canvas focus to receive key events
            gameCanvas.setFocusTraversable(true);
            gameCanvas.requestFocus();

            // Start the game loop
            startGameLoop();

        });
    }

    private void handleKeyPressed(KeyEvent event) {
        keysPressed.add(event.getCode());
        event.consume();
    }

    private void handleKeyReleased(KeyEvent event) {
        keysPressed.remove(event.getCode());
        event.consume();
    }

    private void startGameLoop() {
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

                // Start the game with any key press if not already in game
                if (!inGame && !keysPressed.isEmpty()) {
                    inGame = true;
                    startDistance = fDistance;
                    currentLap = 0;
                    lapTime = 0;
                }

                if (inGame && !gameOver) {
                    // Update lap time
                    lapTime += elapsedSeconds;

                    // Handle player input
                    updatePlayerControls(elapsedSeconds);

                    // Update game state
                    updateGameState(elapsedSeconds);

                    // Check game over conditions
                    checkGameOver();
                }

                // Clear the canvas
                gc.clearRect(0, 0, screenWidth, screenHeight);

                // Draw the scene
                drawTrack(gc);
                drawPlayer(gc);
                drawHUD(gc, totalTime);
            }
        };
        gameLoop.start();
    }

    public void stopGameLoop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }

    private void updatePlayerControls(double elapsedTime) {
        // Handle key inputs
        if (keysPressed.contains(KeyCode.UP) || keysPressed.contains(KeyCode.W)) {
            // Accelerate
            fPlayerSpeed += 2.0 * elapsedTime;
        } else if (keysPressed.contains(KeyCode.DOWN) || keysPressed.contains(KeyCode.S)) {
            // Brake
            fPlayerSpeed -= 10.0 * elapsedTime;
        } else {
            // Natural deceleration
            if (fPlayerSpeed > 0)
                fPlayerSpeed -= 1.0 * elapsedTime;
            else if (fPlayerSpeed < 0)
                fPlayerSpeed += 1.0 * elapsedTime;

            // Stop completely if speed is very small
            if (Math.abs(fPlayerSpeed) < 0.1) fPlayerSpeed = 0;
        }

        // Limit speed
        if (fPlayerSpeed > 1.0) fPlayerSpeed = 1.0;
        if (fPlayerSpeed < -0.3) fPlayerSpeed = -0.3; // Limit reverse speed

        // Steering
        double steeringIntensity = fPlayerSpeed * 5.0;
        if (keysPressed.contains(KeyCode.LEFT) || keysPressed.contains(KeyCode.A)) {
            // Steer left
            fPlayerCurvature -= steeringIntensity * elapsedTime;
        }

        if (keysPressed.contains(KeyCode.RIGHT) || keysPressed.contains(KeyCode.D)) {
            // Steer right
            fPlayerCurvature += steeringIntensity * elapsedTime;
        }

        // Limit player curvature (how far from center they can go)
        if (fPlayerCurvature > 2) fPlayerCurvature = 2;
        if (fPlayerCurvature < -2) fPlayerCurvature = -2;
    }

    private void updateGameState(double elapsedTime) {
        // Move car forward based on speed
        fDistance += fPlayerSpeed * 100.0 * elapsedTime;

        // Get track section and curvature based on distance
        int trackSection = (int)(fDistance / 200) % trackSections.length;
        fTrackCurvature = trackSections[trackSection];

        // Smoothly update track curvature
        if (fCurvature < fTrackCurvature)
            fCurvature += elapsedTime * 0.5;
        else if (fCurvature > fTrackCurvature)
            fCurvature -= elapsedTime * 0.5;

        // Centrifugal force affects player position
        fPlayerCurvature -= 5*(fCurvature * fPlayerSpeed * elapsedTime);

        // Check for new lap
        if (fDistance - startDistance > trackSections.length * 200) {
            currentLap++;
            // Record lap time
            if (lapTime < bestLapTime) {
                bestLapTime = lapTime;
            }
            lapTime = 0;
            startDistance = fDistance;
        }

        // Set the track section (used for start/finish line coloring)
        nTrackSection = trackSection / 5;
    }

    private void checkGameOver() {
        // Check if player is off the track (simple collision detection)
        double playerOffset = fPlayerCurvature;
        if (Math.abs(playerOffset) > 1) {
            // Slow down dramatically if on grass
            fPlayerSpeed *= 0.95;
        }
        // Could add more game over conditions here
    }

    private void drawTrack(GraphicsContext gc) {
        // Draw sky
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(0, 0, screenWidth, screenHeight / 2);

        // Draw Track - Each row is split into grass, clip-board and track
        for (int y = 0; y < screenHeight / 2; y++) {
            // Perspective is used to modify the width of the track row segments
            double fPerspective = (double)y / (screenHeight / 2.0);
            double fRoadWidth = 0.1 + fPerspective * 0.50; // Min 10% Max 90%
            double fClipWidth = fRoadWidth * 0.15;
            fRoadWidth *= 0.5; // Halve it as track is symmetrical around center of track, but offset...

            // ...depending on where the middle point is, which is defined by the current
            // track curvature.
            double fMiddlePoint = 0.5 + fCurvature * Math.pow((1.0 - fPerspective), 3);

            // Work out segment boundaries
            int nLeftGrass = (int)((fMiddlePoint - fRoadWidth - fClipWidth) * screenWidth);
            int nLeftClip = (int)((fMiddlePoint - fRoadWidth) * screenWidth);
            int nRightClip = (int)((fMiddlePoint + fRoadWidth) * screenWidth);
            int nRightGrass = (int)((fMiddlePoint + fRoadWidth + fClipWidth) * screenWidth);

            int nRow = screenHeight / 2 + y;

            // Using periodic oscillatory functions to give lines, where the phase is controlled
            // by the distance around the track
            Color nGrassColour = Math.sin(20.0 * Math.pow(1.0 - fPerspective, 3) + fDistance * 0.1) > 0.0 ? currentRoute.GRASS_COLOR : currentRoute.DARK_GRASS_COLOR;
            Color nClipColour = Math.sin(80.0 * Math.pow(1.0 - fPerspective, 2) + fDistance) > 0.0 ? currentRoute.COLOR_RED : currentRoute.COLOR_WHITE;

            // Start finish straight changes the road color to inform the player lap is reset
            Color nRoadColour = (nTrackSection == 0) ? currentRoute.COLOR_WHITE : currentRoute.COLOR_GREY;

            // Draw the row segments

            // Left grass
            gc.setFill(nGrassColour);
            gc.fillRect(0, nRow, nLeftGrass, 1);

            // Left clip
            gc.setFill(nClipColour);
            gc.fillRect(nLeftGrass, nRow, nLeftClip - nLeftGrass, 1);

            // Road
            gc.setFill(nRoadColour);
            gc.fillRect(nLeftClip, nRow, nRightClip - nLeftClip, 1);

            // Right clip
            gc.setFill(nClipColour);
            gc.fillRect(nRightClip, nRow, nRightGrass - nRightClip, 1);

            // Right grass
            gc.setFill(nGrassColour);
            gc.fillRect(nRightGrass, nRow, screenWidth - nRightGrass, 1);
        }
    }

    private void drawPlayer(GraphicsContext gc) {
        // Draw a simple car
        gc.setFill(currentRoute.SKY_COLOR);

        // Calculate car position based on player curvature
        double carPos = (0.5 + fPlayerCurvature * 0.2) * screenWidth;

        // Car dimensions
        int carWidth = 40;
        int carHeight = 20;

        // Car position (bottom center of screen)
        int carX = (int)carPos - carWidth / 2;
        int carY = screenHeight - carHeight - 20;

        // Draw car body
        gc.fillRect(carX, carY, carWidth, carHeight);

        // Draw wheels
        gc.setFill(currentRoute.COLOR_BLACK);
        gc.fillRect(carX - 3, carY, 6, carHeight);
        gc.fillRect(carX + carWidth - 3, carY, 6, carHeight);

        // Draw windshield
        gc.setFill(currentRoute.COLOR_YELLOW);
        gc.fillRect(carX + 5, carY + 3, carWidth - 10, 5);
    }

    private void drawHUD(GraphicsContext gc, double totalTime) {
        gc.setFill(Color.BLACK);

        if (!inGame) {
            // Draw start screen
            gc.fillText("RACING GAME", screenWidth / 2 - 50, screenHeight / 4);
            gc.fillText("Press any key to start", screenWidth / 2 - 80, screenHeight / 4 + 30);
            return;
        }

        // Draw speed indicator
        gc.fillText(String.format("SPEED: %.1f%%", fPlayerSpeed * 100), 20, 30);

        // Draw lap information
        gc.fillText(String.format("LAP: %d", currentLap), 20, 50);
        gc.fillText(String.format("TIME: %.2fs", lapTime), 20, 70);

        if (bestLapTime < Double.MAX_VALUE) {
            gc.fillText(String.format("BEST: %.2fs", bestLapTime), 20, 90);
        }

        // Draw controls helper
        gc.fillText("Controls: Arrow keys or WASD to drive", screenWidth - 250, 30);

        if (gameOver) {
            gc.fillText("GAME OVER", screenWidth / 2 - 50, screenHeight / 2);
        }
    }

    @FXML
    private void onBackButtonClicked() {
        // Stop the game loop before navigating away
        stopGameLoop();
        // Navigate back to a different screen (e.g., the garage)
        getGameManager().garageScreenEnter();
    }

    /**
     * Set the current route for the game
     * @param route The route to use
     */
    public void setTrackRaceRoute(Route route) {
        this.currentRoute = route;
        this.trackSections = route.getTrackSections();
        // Reset game state when changing routes
        fDistance = 0;
        fCurvature = 0;
        fTrackCurvature = 0;
        nTrackSection = 1;
        fPlayerCurvature = 0;
        fPlayerSpeed = 0;
        inGame = false;
        gameOver = false;
        currentLap = 0;
        lapTime = 0;
        bestLapTime = Double.MAX_VALUE;
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/game_screen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Racing Game";
    }
}
