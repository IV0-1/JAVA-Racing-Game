package seng201.team0.gui;
import javafx.scene.image.Image;
import seng201.team0.GameManager;


import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class StartMenuScreenController extends ScreenController {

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


    int routeIndex = 0;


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

    @FXML
    void onLeftRouteClicked(ActionEvent event){
        routeIndex = (routeIndex - 1 + 3) % 3;
        updateRoute();
    }

    @FXML
    void onRightRouteClicked(ActionEvent event){
        routeIndex = (routeIndex + 1) % 3;
        updateRoute();
    }

    @FXML
    private void initialize() {
        updateHelloLabel();
        updateStats();

        Image image = new Image(getGameManager().getPlayer().getCarEquipped().getImage());
        carImage.setImage(image);

        getGameManager().getPlayer().setRoutePicked(0);
        updateRoute();

    }


    public void updateHelloLabel(){
        if (getGameManager().getPlayer() != null) {
            String playerName = getGameManager().getPlayer().getName();
            helloLabel.setText("Hello, " + playerName + "!");
        }
    }

    public void updateRoute(){
        getGameManager().getPlayer().setRoutePicked(routeIndex);
        Image route_image = new Image(getGameManager().getPlayer().getRoutePicked().getTrackImage());
        routePhoto.setImage(route_image);

        routeLabel.setText("Route: " + getGameManager().getPlayer().getRoutePicked().getTrackName());
        routeInfo.setText(getGameManager().getPlayer().getRoutePicked().getRoute_Info());
    }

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
     * Do all these 3 for each controller
     * @param manager
     */
    public StartMenuScreenController(GameManager manager)
    {
        super(manager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/start_menu.fxml";
    }

    @Override
    protected String getTitle() {
        return "Start Menu Screen";
    }

}
