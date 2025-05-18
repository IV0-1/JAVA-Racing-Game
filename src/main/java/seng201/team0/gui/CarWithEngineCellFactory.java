package seng201.team0.gui;

import javafx.scene.control.ListCell;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

public class CarWithEngineCellFactory extends ListCell<Object> {

    @Override
    protected void updateItem(Object item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setGraphic(null);
            setText(null);
        } else {
            HBox cellContent = new HBox(100); // spacing

            if (item instanceof String) {
                setText((String) item); // for strings like "Car: Ford GT"
                setGraphic(null);
            } else if (item instanceof Part) {
                Part part = (Part) item;
                Label partLabel = new Label("🔧 " + part.getClass().getSimpleName()
                        + ": " + part.getName()
                        + " (+" + part.getAffectedValue() + " " + part.getStatAffected() + ")");
                cellContent.getChildren().add(partLabel);
                setGraphic(cellContent);
                setText(null);
            } else if (item instanceof Car) {
                Car car = (Car) item;
                Label carLabel = new Label("🚗 Car: " + car.getName());
                cellContent.getChildren().add(carLabel);
                setGraphic(cellContent);
                setText(null);
            }
        }
    }
}
