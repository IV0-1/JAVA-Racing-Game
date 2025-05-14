package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.scene.control.ListView;
import seng201.team0.GameManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.Shop_Handler;


public class ShopScreenController extends ScreenController{

    private final Shop_Handler shopService;

    @FXML
    ListView<Car> carsOnSaleListView;
    @FXML
    ListView<Part> partListView;

    @FXML
    private Button backButton;

    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }

    /**
     * Intialize stuff
     */
    @FXML
    public void initialize() {
        carsOnSaleListView.setCellFactory(new CarCellFactory());
        partListView.setCellFactory(new PartCellFactory());
//        carsOnSaleListView.setItems(FXCollections.observableArrayList(getGameManager().getPlayer().getCarsOwned()));
        carsOnSaleListView.setItems(FXCollections.observableArrayList(shopService.getCarsForSale()));
        partListView.setItems(FXCollections.observableArrayList(shopService.getPartsForSale()));

//        carsOwnedListView.getSelectionModel().getSelectionMode(SelectionMode.MULTIPLE);
        carsOnSaleListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            System.out.println("Action");
            System.out.println("Current Selection: " + carsOnSaleListView.getSelectionModel().getSelectedItems());
        });

        partListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Part>) r -> {
            System.out.println("Action");
            System.out.println("Current Selection: " + partListView.getSelectionModel().getSelectedItems());
        });
    };

    /**
     * Do all these 3 for each controller
     * @param manager
     */
    public ShopScreenController(GameManager manager)
    {
        super(manager);
        shopService = new Shop_Handler();
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/shop.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop Screen";
    }
}
