package seng201.team0.gui;

import javafx.event.ActionEvent;
import seng201.team0.GameManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class ShopScreenController extends ScreenController{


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
    public ShopScreenController(GameManager manager)
    {
        super(manager);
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
