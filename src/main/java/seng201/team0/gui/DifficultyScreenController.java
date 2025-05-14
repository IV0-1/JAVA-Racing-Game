package seng201.team0.gui;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import seng201.team0.GameManager;

public class DifficultyScreenController extends ScreenController{

    @FXML
    void onEasyClicked(ActionEvent event) {
        getGameManager().setDifficultyEasy();
        getGameManager().startMenuEnter();
    }

    @FXML
    void onHardClicked(ActionEvent event) {
        getGameManager().setDifficultyHard();
        getGameManager().startMenuEnter();
    }

    /**
     * Do all these 3 for each controller
     * @param manager
     */
    public DifficultyScreenController(GameManager manager)
    {
        super(manager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/difficulty_screen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Difficulty Screen";
    }
}
