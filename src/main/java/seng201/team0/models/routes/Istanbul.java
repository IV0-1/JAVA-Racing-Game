package seng201.team0.models.routes;

import javafx.scene.paint.Color;

public class Istanbul extends Route {

    {
        GRASS_COLOR = Color.rgb(203, 196, 109);
        DARK_GRASS_COLOR = Color.rgb(203, 170, 107);
        SKY_COLOR = Color.rgb(79, 114, 188);

        trackDistance = 10000;

        award = 6000;

        random_event_multiplier = 1.1;

        route_Info = "Route: Main Istanbul Route\n" +
                "Entries: 4\n" +
                "Prize money:" + award +  "\n" +
                "Description: Istanbul has coastline roads. \n Weather can sometimes be bad.\n" + "Distance: " + trackDistance + "\n" +
                "Fuel Stops: 4\n" +
                "Difficulty: Medium";
    }


    @Override
    protected void initializeTrackSections() {
        trackSections = new double[] {
                0.0, 0.0, 0.0, 0.0, 0.0,
                -1.0, -1.0, -1.0, 0.0, 0.0,
                0.0, 0.0, 0.0, -2.0, -2.0,
                2.0, 0.0, 0.0, 2.0, -2.0,
                0.0, 0.0, -1.0, -1.0, 0.0,
                1.0, 1.0, 0.0, 0.0, 0.0,
                1.0, 1.0, 0.0, 0.0, 0.0,
        };

        track_map = "/images/Istanbul Circuit.png";
        track_name = "Istanbul Circuit";
    }
}
