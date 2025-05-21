package seng201.team0.gui;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import seng201.team0.GameManager;

public class DifficultyScreenController extends ScreenController{


    @FXML
    private Slider seaseonSlider;


    @FXML void initialize(){

        getGameManager().setSeasonLength((int) seaseonSlider.getValue());

        seaseonSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                getGameManager().setSeasonLength((int) seaseonSlider.getValue());
            }
        });
    }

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
