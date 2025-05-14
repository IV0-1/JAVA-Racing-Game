package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.*;
import seng201.team0.GameManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.Shop_Handler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class ShopScreenController extends ScreenController {

    private  Shop_Handler shopService;

    @FXML
    private Label MoneyLabel;

    @FXML
    private Button buyButton;

    @FXML
    private Button sellButton;

    @FXML
    private ListView<Car> carsOnSaleListView;

    @FXML
    private ListView<Part> partListView;

    @FXML
    private Button backButton;

    public ShopScreenController(GameManager manager) {
        super(manager);
        shopService = new Shop_Handler();
    }

    @FXML
    public void initialize() {
        updateMoneyLabel();

        // Set cell factories
        carsOnSaleListView.setCellFactory(new CarCellFactory());
        partListView.setCellFactory(new PartCellFactory());

        // Load shop items
        carsOnSaleListView.setItems(FXCollections.observableArrayList(shopService.getCarsForSale()));
        partListView.setItems(FXCollections.observableArrayList(shopService.getPartsForSale()));

        // Allow only one selection at a time
        carsOnSaleListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                partListView.getSelectionModel().clearSelection();
            }
        });

        partListView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                carsOnSaleListView.getSelectionModel().clearSelection();
            }
        });
    }

    @FXML
    void onBuyClicked(ActionEvent event) {
        Car selectedCar = carsOnSaleListView.getSelectionModel().getSelectedItem();
        Part selectedPart = partListView.getSelectionModel().getSelectedItem();

        if (selectedCar != null) {
            boolean success = shopService.buyCar(getGameManager().getPlayer(), selectedCar);
            if (success) {
                showAlert("Success", "You bought the car for $" + selectedCar.getCost());
                getGameManager().getPlayer().getCarsOwned().add(selectedCar);
                updateMoneyLabel();
            } else {
                showAlert("Error", "Not enough money to buy this car.");

            }
        } else if (selectedPart != null) {
            boolean success = shopService.buyPart(getGameManager().getPlayer(), selectedPart);
            if (success) {
                showAlert("Success", "You bought the part for $" + selectedPart.getCost());
                getGameManager().getPlayer().getPartsOwned().add(selectedPart);
                updateMoneyLabel();
            } else {
                showAlert("Error", "Not enough money to buy this part.");
            }
        } else {
            showAlert("No Selection", "Please select a car or part to buy.");
        }
    }

    @FXML
    void onSellClicked(ActionEvent event) {
        Car selectedCar = carsOnSaleListView.getSelectionModel().getSelectedItem();
        Part selectedPart = partListView.getSelectionModel().getSelectedItem();

        if (selectedCar != null) {
            double salePrice = selectedCar.getCost() * 0.5; // example resale value
            getGameManager().getPlayer().addMoney((int) salePrice);
            showAlert("Sold", "You sold the car for $" + String.format("%.2f", salePrice));
            updateMoneyLabel();
        } else if (selectedPart != null) {
            double salePrice = selectedPart.getCost() * 0.5; // example resale value
            getGameManager().getPlayer().addMoney((int) salePrice);
            showAlert("Sold", "You sold the part for $" + String.format("%.2f", salePrice));
            updateMoneyLabel();
        } else {
            showAlert("No Selection", "Please select a car or part to sell.");
        }
    }

    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }

    private void updateMoneyLabel() {
        double playerMoney = getGameManager().getPlayer().getMoney();
        MoneyLabel.setText("$" + String.format("%.2f", playerMoney));
    }

    public void refreshMoneyDisplay() {
        updateMoneyLabel();
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/shop.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop Screen";
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
