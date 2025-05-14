package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import seng201.team0.GameManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.Garage_Handler;

public class GarageScreenController extends ScreenController {

    private Car selectedCar;
    private Part selectedPart;

    private Garage_Handler garageHandler;

    @FXML
    private Label MoneyLabel;

    @FXML
    private Button sellButton;

    @FXML
    private Button equipButton;

    @FXML
    ListView<Car> carsOwnedListView;

    @FXML
    ListView<Part> partsOwnedListView;

    @FXML
    private Button backButton;

    public GarageScreenController(GameManager manager) {
        super(manager);
    }

    @FXML
    public void initialize() {
        this.garageHandler = new Garage_Handler(getGameManager().getPlayer());
        updateMoneyLabel();

        carsOwnedListView.setCellFactory(new CarCellFactory());
        partsOwnedListView.setCellFactory(new PartCellFactory());

        refreshGarageLists();

        carsOwnedListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            System.out.println("Car selection: " + carsOwnedListView.getSelectionModel().getSelectedItems());
        });
    }

    private void updateMoneyLabel() {
        double playerMoney = getGameManager().getPlayer().getMoney();
        MoneyLabel.setText("$" + String.format("%.2f", playerMoney));
    }

    private void refreshGarageLists() {
        carsOwnedListView.setItems(FXCollections.observableArrayList(garageHandler.getOwnedCars()));
        partsOwnedListView.setItems(FXCollections.observableArrayList(garageHandler.getOwnedParts()));
    }

    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }

    @FXML
    void onSellClicked(ActionEvent event) {
        selectedCar = carsOwnedListView.getSelectionModel().getSelectedItem();
        selectedPart = partsOwnedListView.getSelectionModel().getSelectedItem();
        boolean soldSomething = false;

        if (selectedCar != null) {
            soldSomething = garageHandler.sellCar(selectedCar);
        } else if (selectedPart != null) {
            soldSomething = garageHandler.sellPart(selectedPart);
        }

        if (soldSomething) {
            refreshGarageLists();
            updateMoneyLabel();
            showAlert(AlertType.INFORMATION, "Sale Successful", "You have successfully sold the item!");
        } else {
            showAlert(AlertType.ERROR, "Sale Failed", "The selected item could not be sold.");
        }
    }

    @FXML
    void onEquipClicked(ActionEvent event) {
        selectedCar = carsOwnedListView.getSelectionModel().getSelectedItem();
        selectedPart = partsOwnedListView.getSelectionModel().getSelectedItem();

        getGameManager().getPlayer().setCarEquipped(selectedCar);
        showAlert(AlertType.INFORMATION, "Equip Feature", "Equip feature is under development.");
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void refreshMoneyDisplay() {
        updateMoneyLabel();
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/garage.fxml";
    }

    @Override
    protected String getTitle() {
        return "Garage";
    }
}
