package seng201.team0.gui;
import javafx.scene.image.Image;
import seng201.team0.GameManager;


import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the main menu screen that displays player stats, vehicle information,
 * and route selection. Serves as the central hub for game preparation. Extends {@link ScreenController}
 * for common screen management functionality.
 */
public class StartMenuScreenController extends ScreenController {
    // UI Components
    @FXML
    private ImageView carImage;

    @FXML
    private Label difficultyLabel;

    @FXML
    private Label fuelEconomyLabel;

    @FXML
    private Label fuelLabel;

    @FXML
    private Label handlingLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label moneyLabel;

    @FXML
    private Label reliabilityLabel;

    @FXML
    private Label routeLabel;

    @FXML
    private Label speedLabel;

    @FXML
    private Button garageButton;

    @FXML
    private Button shopButton;

    @FXML
    private Label helloLabel;

    @FXML
    private ImageView routePhoto;

    @FXML
    private Button startGameButton;

    @FXML
    private Label routeInfo;

    @FXML
    private Label seasonLabel;

    // Route selection state
    int routeIndex = 0;

    // Navigation handlers
    @FXML
    void onGarageClicked(ActionEvent event) {
        getGameManager().garageScreenEnter();
    }

    @FXML
    void onShopClicked(ActionEvent event) {
        getGameManager().shopScreenEnter();
    }

    @FXML
    void onSeasonStartClicked(ActionEvent event) {
        getGameManager().testScreenEnter();
    }

    @FXML
    void onTrackStartClicked(ActionEvent event) {
        getGameManager().gameScreenEnter();
    }
    /**
     * Cycles through available routes (left button)
     * @param event The button click event
     */
    @FXML
    void onLeftRouteClicked(ActionEvent event){
        routeIndex = (routeIndex - 1 + 3) % 3;
        updateRoute();
    }
    /**
     * Cycles through available routes (right button)
     * @param event The button click event
     */
    @FXML
    void onRightRouteClicked(ActionEvent event){
        routeIndex = (routeIndex + 1) % 3;
        updateRoute();
    }
    /**
     * Initializes UI components with player and vehicle data
     */
    @FXML
    private void initialize() {
        updateHelloLabel();
        updateStats();

        Image image = new Image(getGameManager().getPlayer().getCarEquipped().getImage());
        carImage.setImage(image);

        getGameManager().getPlayer().setRoutePicked(0);
        updateRoute();

    }

    /**
     * Updates player greeting label
     */
    public void updateHelloLabel(){
        if (getGameManager().getPlayer() != null) {
            String playerName = getGameManager().getPlayer().getName();
            helloLabel.setText("Hello, " + playerName + "!");
        }
    }
    /**
     * Refreshes route display based on current selection
     */
    public void updateRoute(){
        getGameManager().getPlayer().setRoutePicked(routeIndex);
        Image route_image = new Image(getGameManager().getPlayer().getRoutePicked().getTrackImage());
        routePhoto.setImage(route_image);

        routeLabel.setText("Route: " + getGameManager().getPlayer().getRoutePicked().getTrackName());
        routeInfo.setText(getGameManager().getPlayer().getRoutePicked().getRoute_Info());
    }
    /**
     * Updates all vehicle statistics and game state displays
     */
    public void updateStats(){
        if (getGameManager().getPlayer() != null) {
            String carName = getGameManager().getPlayer().getCarEquipped().getName();
            int carSpeed = getGameManager().getPlayer().getCarEquipped().getSpeed();
            double carHandling = getGameManager().getPlayer().getCarEquipped().getHandling();
            double carReliability = getGameManager().getPlayer().getCarEquipped().getReliability();
            double carFuel = getGameManager().getPlayer().getCarEquipped().getCurrentFuel();
            double carFuelEconomy = getGameManager().getPlayer().getCarEquipped().getFuelEconomy();
            int playerMoney = getGameManager().getPlayer().getMoney();

            String difficulty = String.valueOf(getGameManager().getMyDifficulty());

            double fuel_reset = getGameManager().getPlayer().getCarEquipped().getMaxFuel();
            getGameManager().getPlayer().getCarEquipped().setCurrentFuel((float) fuel_reset);


            nameLabel.setText("Name: " + carName);
            fuelLabel.setText("Fuel: " + carFuel);
            fuelEconomyLabel.setText("Fuel Economy: " + carFuelEconomy);
            speedLabel.setText("Speed: " + carSpeed);
            handlingLabel.setText("Handling: " + carHandling);
            reliabilityLabel.setText("Reliability: " + carReliability);
            seasonLabel.setText("SEASON: " + getGameManager().getRacesCompleted() + "/" + getGameManager().getSeasonLength());
            moneyLabel.setText("MONEY: $" + playerMoney);
            difficultyLabel.setText("Game Diffficulty: " + difficulty);
        }
    }


    /**
     * Constructs a StartMenuScreenController with game manager reference
     * @param manager The game state manager
     */
    public StartMenuScreenController(GameManager manager)
    {
        super(manager);
    }
    /**
     * @return Path to start menu FXML file
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/start_menu.fxml";
    }
    /**
     * @return Title for start menu screen
     */
    @Override
    protected String getTitle() {
        return "Start Menu Screen";
    }

}
