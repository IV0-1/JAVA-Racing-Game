package seng201.team0.gui;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
import seng201.team0.models.Car;
// I used ChatGpt to assist me with the JavaDoc writing//
/**
 * A custom cell factory for rendering {@link Car} objects in a {@link ListView}.
 * This factory generates cells that display a car's image, name, cost, fuel economy,
 * handling, base speed, and reliability in a nicely formatted layout using an HBox and VBox.
 */
public class CarCellFactory implements Callback<ListView<Car>, ListCell<Car>>{
    /**
     * Creates a new {@link ListCell} for displaying {@link Car} objects in a {@link ListView}.
     *
     * @param param the ListView of Cars for which the cell is being created
     * @return a new customized {@link ListCell<Car>} displaying car image and stats
     */
    @Override
    public ListCell<Car> call(ListView<Car> param) {

        /*
          Updates the contents of the cell with a {@link Car} object or clears it if the cell is empty.

          @param car   the {@link Car} object to display in this cell, or null if the cell is empty
         * @param empty boolean indicating whether this cell is empty
         */
        return new ListCell<>() {
            @Override
            public void updateItem(Car car, boolean empty) {
                super.updateItem(car, empty);
                if (empty || car == null) {
                    setGraphic(null); // Clear the cell
                } else {
                    // Create a new HBox to store the elements to be displayed
                    HBox hBox = new HBox(5);
                    // Add a 'hero' image of a rocket

                    // Rocket emoji taken from: https://creazilla.com/nodes/52975-rocket-emoji-clipart
                    ImageView imageView = new ImageView(car.getImage()); //(car.getImage) for each one
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(50);
                    imageView.setFitHeight(50);

                    // Add an inner VBox to hold rocket info
                    VBox vBox = new VBox(5);
                    // Add rocket name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(car.getName());
                    nameLabel.setFont(new Font(20));
                    // Add the fuel and cleanliness labels to the VBox
                    vBox.getChildren().addAll(
                            nameLabel,
                            new Label(String.format("Cost: %s",car.getCost())),
                            new Label(String.format("Fuel economy: %s",car.getFuelEconomy())),
                            new Label(String.format("Handling level: %s", car.getHandling())),
                            new Label(String.format("Base Speed: %s",car.getSpeed())),
                            new Label(String.format("Reliability level: %s", car.getReliability()))
                    );
                    // Add the image and the VBox to the HBox
                    hBox.getChildren().addAll(
                            imageView,
                            vBox
                    );
                    // Set the cell's graphic content
                    setGraphic(hBox);
                }
            }
        };
    }
}
