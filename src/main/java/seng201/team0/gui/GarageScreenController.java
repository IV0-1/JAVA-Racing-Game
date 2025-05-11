package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import seng201.team0.GameManager;
import seng201.team0.models.Car;

public class GarageScreenController extends  ScreenController{

    @FXML
    ListView<Car> carsOwnedListView;

    @FXML
    private Button backButton;

    /**
     * Intialize stuff
     */
    @FXML
    public void initialize() {
        carsOwnedListView.setCellFactory(new CarCellFactory());
        carsOwnedListView.setItems(FXCollections.observableArrayList(getGameManager().getPlayer().getCarsOwned()));
//        carsOwnedListView.getSelectionModel().getSelectionMode(SelectionMode.MULTIPLE);
        carsOwnedListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            System.out.println("Action");
            System.out.println("Current Selection: " + carsOwnedListView.getSelectionModel().getSelectedItems());
        });

    };


    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }

    /**
     * Do all these 3 for each controller
     * @param manager
     */
    public GarageScreenController(GameManager manager)
    {
        super(manager);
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
