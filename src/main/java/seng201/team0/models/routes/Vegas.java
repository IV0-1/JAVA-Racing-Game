package seng201.team0.models.routes;

import javafx.scene.paint.Color;

public class Vegas extends Route {

    {
        GRASS_COLOR = Color.rgb(199,162,15);
        DARK_GRASS_COLOR = Color.rgb(133,92,15);
        SKY_COLOR = Color.rgb(247, 129, 15);

        trackDistance = 4000;

        award = 10000;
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

        track_map = "/images/Las Vegas Strip.png";
        track_name = "Las Vegas Strip";

    }

}
