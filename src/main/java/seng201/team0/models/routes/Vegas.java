package seng201.team0.models.routes;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
 * Vegas Route Class
 */
public class Vegas extends Route {

    {
        GRASS_COLOR = Color.rgb(199,162,15);
        DARK_GRASS_COLOR = Color.rgb(133,92,15);
        SKY_COLOR = Color.rgb(247, 129, 15);

        trackDistance = 12000;

        award = 10000;

        randomEventMultiplier = 1.2;

        routeInfo = "Route: Main Desert Route\n" +
                "Entries: 4\n" +
                "Prize money:" + award +  "\n" +
                "Description: Hopefully no hurricanes in this dessert\n" + "Distance: " + trackDistance + "\n" +
                "Fuel Stops: 4\n" +
                "Difficulty: Medium";
    }
    @Override
    protected void initializeTrackSections() {
        trackSections = new double[] {
                0.0, 0.0, 0.0, 0.0, 0.0,     // Straight
                -1.0, -1.0, 0.0, 0.0, 0.0,       // Right bend
                0.0, 0.0, -2.0, 0.0, -2.0,       // Straight
                2.0, 0.0, 0.0, 0.0, 1.0,       // Right bend
                -1.0, 0.0, -1.0, 1.0, 0.0,  // Left bend
                -1.0, 1.0, 1.0, 0.0, 0.0,       // Straight
        };

        trackMap = "/images/Las Vegas Strip.png";
        trackName = "Las Vegas Strip";
        trackMapStream = getClass().getResourceAsStream(trackMap);
        trackImage = new Image(trackMapStream);

    }

}
