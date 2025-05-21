package seng201.team0.models.routes;

import javafx.scene.paint.Color;

public class Aranui extends Route {

    {
        GRASS_COLOR = Color.rgb(0, 128, 0);
        SKY_COLOR = Color.rgb(0, 0, 255);
        DARK_GRASS_COLOR = Color.rgb(0, 64, 0);

        trackDistance = 2000;

        award = 5000;

        random_event_multiplier = 1.0;

        route_Info = "Route: Main Subburb Route\n" +
                "Entries: 4\n" +
                "Prize money:" + award +  "\n" +
                "Description: This place has a lot of flat roads \nbut heaps of people.\n" + "Distance: " + trackDistance + "\n" +
                "Fuel Stops: 4\n" +
                "Difficulty: Easy";
    }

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

        track_map = "/images/Aranui_Dela_Monza.png";
        track_name = "Aranui Dela Monza";
    }
}
