package seng201.team0.gui;
import seng201.team0.GameManager;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class StartMenuScreenController extends ScreenController {


    @FXML
    private Label DifficultyLabel;

    @FXML
    private Button EasyButton;

    @FXML
    private Button HardButton;

    @FXML
    private Button garageButton;

    @FXML
    private Button shopButton;

    @FXML
    private Label helloLabel;

    @FXML
    private Button startGameButton;

    @FXML
    void onHardButtonClicked(ActionEvent event) {
        String difficulty = getGameManager().setDifficulty("Hard");
        DifficultyLabel.setText("Difficulty:" + difficulty);
    }

    @FXML
    void onEasyButtonClicked(ActionEvent event) {
        String difficulty = getGameManager().setDifficulty("Easy");
        DifficultyLabel.setText("Difficulty:" + difficulty);
    }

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
        getGameManager().gameScreenEnter();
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
