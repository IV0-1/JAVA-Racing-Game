package seng201.team0.gui;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameManager;

public class PlacementScreenController extends ScreenController {

    @FXML
    private Label earningLabel;

    @FXML
    private Label placeLabel;

    @FXML
    void initialize(){
        earningLabel.setText("$" + getGameManager().getLastRaceAward());
        placeLabel.setText(getGameManager().getPrevious_race_placement() + "st place");
    }

    @FXML
    void onBackClicked(ActionEvent event) {
        getGameManager().startMenuEnter();
    }

    @FXML
    void onRaceAgainClicked(ActionEvent event) {
        getGameManager().testScreenEnter();
    }

    /**
     * Do all these 3 for each controller
     * @param manager
     */
    public PlacementScreenController(GameManager manager)
    {
        super(manager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/placement_screen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Placement Screen";
    }
}
