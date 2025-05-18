package seng201.team0.gui;

import seng201.team0.GameManager;

public class EndScreenController extends ScreenController{


    /**
     * Creates a new RacingGameScreenController with the given GameManager
     * @param gameManager The game manager
     */
    public EndScreenController(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/end_screen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Edn of Racing Game";
    }


}
