package seng201.team0.models.routes;

import javafx.scene.paint.Color;

public class Istanbul extends Route {

    {
        GRASS_COLOR = Color.rgb(203, 196, 109);
        DARK_GRASS_COLOR = Color.rgb(203, 170, 107);
        SKY_COLOR = Color.rgb(79, 114, 188);

        trackDistance = 3000;

        award = 6000;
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
