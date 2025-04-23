package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.GameManager;

public class GarageScreenController extends  ScreenController{

    @FXML
    private Button backButton;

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
