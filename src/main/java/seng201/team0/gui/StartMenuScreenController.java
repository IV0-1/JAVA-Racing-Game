package seng201.team0.gui;
import seng201.team0.GameManager;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class StartMenuScreenController extends ScreenController {

    @FXML
    private Button garageButton;

    @FXML
    private Button shopButton;

    @FXML
    private Label helloLabel;

    @FXML
    private Button startGameButton;

    @FXML
    void onGarageClicked(ActionEvent event) {
        getGameManager().garageScreenEnter();
    }

    @FXML
    void onShopClicked(ActionEvent event) {
        getGameManager().shopScreenEnter();
    }

    @FXML
    void onStartClicked(ActionEvent event) {
    }

    @FXML
    private void initialize() {
        updateHelloLabel();
    }


    public void updateHelloLabel(){
        if (getGameManager().getPlayer() != null) {
            String playerName = getGameManager().getPlayer().getName();
            helloLabel.setText("Hello, " + playerName + "!");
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
