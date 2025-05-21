package seng201.team0.gui;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
import seng201.team0.models.Part;
// I used ChatGpt to assist me with writing JavaDoc//
/**
 * Custom cell factory for rendering {@link Part} objects in a {@link ListView}.
 * Creates list cells that display part information with icons and formatted text.
 * Implements {@link Callback} to provide specialized ListCell rendering.
 */
public class PartCellFactory implements Callback<ListView<Part>, ListCell<Part>>{
    /**
     * Creates and returns a configured {@link ListCell} for displaying Part objects
     * @param param The ListView requesting the cell
     * @return ListCell<Part> configured to display part information
     */
    @Override
    public ListCell<Part> call(ListView<Part> param) {
        return new ListCell<>() {
            /**
             * Updates the cell content based on the part item
             * @param part The Part object to display or null
             * @param empty Indicates if the cell represents empty space
             */
            @Override
            public void updateItem(Part part, boolean empty) {
                super.updateItem(part, empty);
                if (empty || part == null) {
                    setGraphic(null);
                } else {
                    // Create a new HBox to store the elements to be displayed
                    HBox hBox = new HBox(5);
                    // Add a 'hero' image of a rocket

                    // Rocket emoji taken from: https://creazilla.com/nodes/52975-rocket-emoji-clipart
                    ImageView imageView = new ImageView("/images/rockets.png"); //(car.getImage) for each one
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(50);
                    imageView.setFitHeight(50);

                    // Add an inner VBox to hold rocket info
                    VBox vBox = new VBox(5);
                    // Add rocket name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(part.getName());
                    nameLabel.setFont(new Font(20));
                    // Add the fuel and cleanliness labels to the VBox
                    vBox.getChildren().addAll(
                            nameLabel,
                            new Label(String.format("+%s %s", part.getAffectedValue(),part.getStatAffected())),
                            new Label(String.format("Price: $%s",part.getCost()))

                    );
                    // Add the image and the VBox to the HBox
                    hBox.getChildren().addAll(
                            imageView,
                            vBox
                    );
                    setGraphic(hBox);
                }
            }
        };
    }
}
