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
import javafx.scene.image.ImageView;
import seng201.team0.GameManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Player;
import seng201.team0.services.Garage_Handler;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Controller class for the Garage screen that manages player inventory of cars and parts.
 * Handles equipment management, sales transactions, and inventory display. Extends
 * {@link ScreenController} for common screen management functionality.
 */
public class GarageScreenController extends ScreenController {
    // Selection state
    private Car selectedCar;
    private Part selectedPart;
    private Garage_Handler garageHandler;
    private Player player;
    // FXML UI Elements
    @FXML
    private Button viewEquippedButton;
    @FXML
    private Label MoneyLabel;
    @FXML
    private ImageView carImage;
    @FXML
    private Button sellButton;
    @FXML
    private Button equipButton;
    @FXML
    private Button backButton;
    // Inventory lists
    @FXML
    ListView<Car> carsOwnedListView;
    @FXML
    ListView<Part> partsOwnedListView;
    @FXML
    ListView<Object> CarWithEngineListView;

    /**
     * Constructs a new GarageScreenController with the specified GameManager
     * @param manager The game manager controlling application state
     */
    public GarageScreenController(GameManager manager) {
        super(manager);
    }
    /**
     * Initializes UI components and sets up list views
     */
    @FXML
    public void initialize() {
        this.garageHandler = new Garage_Handler(getGameManager().getPlayer());
        updateMoneyLabel();
        // Set up list cell factories
        carsOwnedListView.setCellFactory(new CarCellFactory());
        partsOwnedListView.setCellFactory(new PartCellFactory());
        CarWithEngineListView.setCellFactory(listView -> new CarWithEngineCellFactory());

        refreshGarageLists();

        carsOwnedListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            System.out.println("Car selection: " + carsOwnedListView.getSelectionModel().getSelectedItems());
        });
    }
    /**
     * Updates the money display label with current player funds
     */
    private void updateMoneyLabel() {
        double playerMoney = getGameManager().getPlayer().getMoney();
        MoneyLabel.setText("$" + String.format("%.2f", playerMoney));
    }
    /**
     * Refreshes all inventory lists from player data
     */
    private void refreshGarageLists() {
        carsOwnedListView.setItems(FXCollections.observableArrayList(garageHandler.getOwnedCars()));
        partsOwnedListView.setItems(FXCollections.observableArrayList(garageHandler.getOwnedParts()));
    }
    /**
     * Handles navigation back to start menu
     * @param event The button click event
     */
    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }
    /**
     * Displays equipped items for selected car
     * @param event The button click event
     */
    @FXML
    void onViewClicked(ActionEvent event){
        Car selectedCar = carsOwnedListView.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            CarWithEngineListView.getItems().clear();
            showAlert(AlertType.WARNING, "Attention!", "Please Select A Car!");
            return;
        }

        CarWithEngineListView.getItems().clear();
        CarWithEngineListView.getItems().add(selectedCar); // Add the car
        CarWithEngineListView.getItems().addAll(selectedCar.getEquippedParts()); // Add all parts
    }

    /**
     * Handles sale of selected items
     * @param event The button click event
     */
    @FXML
    void onSellClicked(ActionEvent event) {
        selectedCar = carsOwnedListView.getSelectionModel().getSelectedItem();
        selectedPart = partsOwnedListView.getSelectionModel().getSelectedItem();
        boolean soldSomething = false;

        String selectionState;
        if (selectedCar == null && selectedPart == null) {
            selectionState = "NONE";
        } else if (selectedCar != null && selectedPart == null) {
            selectionState = "CAR_ONLY";
        } else if (selectedCar == null && selectedPart != null) {
            selectionState = "PART_ONLY";
        } else {
            selectionState = "BOTH"; // Both selected, prioritize car
        }

        switch (selectionState) {
            case "NONE":
                showAlert(AlertType.ERROR, "No Selection", "Please select a car or part to sell.");
                break;

            case "CAR_ONLY":
            case "BOTH":  // In case both selected, prioritize car
                if (garageHandler.getOwnedCars().size() <= 1) {
                    showAlert(AlertType.WARNING, "Sale Blocked", "You cannot sell your last remaining car!");
                    return;
                }
                soldSomething = garageHandler.sellCar(selectedCar);
                break;

            case "PART_ONLY":
                soldSomething = garageHandler.sellPart(selectedPart);
                break;
        }

        if (soldSomething) {
            refreshGarageLists();
            updateMoneyLabel();
            showAlert(AlertType.INFORMATION, "Sale Successful", "You have successfully sold the item!");
        } else if (!selectionState.equals("NONE")) {
            showAlert(AlertType.ERROR, "Sale Failed", "The selected item could not be sold.");
        }
    }

    /**
     * Handles equipment management for selected items
     * @param event The button click event
     */
    @FXML
    void onEquipClicked(ActionEvent event) {
        selectedCar = carsOwnedListView.getSelectionModel().getSelectedItem();
        selectedPart = partsOwnedListView.getSelectionModel().getSelectedItem();

        // Simulated switch using strings or enums
        String selectionState;
        if (selectedCar == null && selectedPart == null) {
            selectionState = "NONE";
        } else if (selectedCar != null && selectedPart == null) {
            selectionState = "CAR_ONLY";
        } else if (selectedCar == null && selectedPart != null) {
            selectionState = "PART_ONLY";
        } else {
            selectionState = "BOTH";
        }

        switch (selectionState) {
            case "NONE":
                showAlert(AlertType.INFORMATION, "No Selection", "Please select a car to equip, with or without parts!");
                return;

            case "CAR_ONLY":
                getGameManager().getPlayer().setCarEquipped(selectedCar);
                showAlert(AlertType.INFORMATION, "Car Equipped", selectedCar.getName() + " is now your current car.");
                return;

            case "PART_ONLY":
                showAlert(AlertType.INFORMATION, "No Car Selected", "Please select a car before equipping a part!");
                return;

            case "BOTH":
                getGameManager().getPlayer().setCarEquipped(selectedCar);

                if (selectedCar.hasEquippedPartType(selectedPart.getClass())) {
                    showAlert(AlertType.WARNING, "Equip Blocked", "This type of part is already equipped on the selected car.");
                    return;
                }

                selectedPart.applyEffect(selectedCar);
                selectedCar.equipPart(selectedPart);
                getGameManager().getPlayer().getPartsOwned().remove(selectedPart);

                refreshGarageLists();
                showAlert(AlertType.INFORMATION, "Equipped", selectedPart.getName() + " equipped to " + selectedCar.getName());
                break;
        }
    }


    /**
     * Displays an alert dialog to the user
     * @param type The alert type (ERROR, WARNING, etc.)
     * @param title The dialog title
     * @param message The content message
     */
    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Reloads the money from player object
     * @params null
     */
    public void refreshMoneyDisplay() {
        updateMoneyLabel();
    }
    /**
     * @return Path to the FXML file for this screen
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/garage.fxml";
    }
    /**
     * @return Title of the garage screen
     */
    @Override
    protected String getTitle() {
        return "Garage";
    }
}
