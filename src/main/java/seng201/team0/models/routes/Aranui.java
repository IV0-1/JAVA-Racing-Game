package seng201.team0.models.routes;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
 * Aranui Race Route
 */
public class Aranui extends Route {

    {
        GRASS_COLOR = Color.rgb(0, 128, 0);
        SKY_COLOR = Color.rgb(0, 0, 255);
        DARK_GRASS_COLOR = Color.rgb(0, 64, 0);

        trackDistance = 4000;

        award = 5000;

        randomEventMultiplier = 1.0;

        routeInfo = "Route: Main Subburb Route\n" +
                "Entries: 4\n" +
                "Prize money:" + award +  "\n" +
                "Description: This place has a lot of flat roads \nbut heaps of people.\n" + "Distance: " + trackDistance + "\n" +
                "Fuel Stops: 4\n" +
                "Difficulty: Easy";
    }

    /**
     * Initialise Aranui varabiles and track sections
     */
    @Override
    protected void initializeTrackSections() {
        trackSections = new double[] {
                0.0, 0.0, 0.0, -1.0, -1.0,     // Straight
                0.0, 0.0, 0.0, 1.0, 1.0,       // Right bend
                0.0, 0.0, -1.0, -1.0, 0.0,       // Straight
                0.0, 0.0, 0.0, 0.0, -1.0,       // Right bend
                1.0, 0.0, 0.0, -1.0, 0.0,  // Left bend
                0.0, 0.0, 0.0, 0.0, 0.0,       // Straight
        };


        trackMap = "/images/Aranui_Dela_Monza.png";
        trackMapStream = getClass().getResourceAsStream(trackMap);
        trackName = "Aranui Dela Monza";
        trackImage = new Image(trackMapStream);
    }
}
