package seng201.team0.models.routes;

import javafx.scene.paint.Color;

public abstract class Route {


    // Standard colors available for all routes
    public Color GRASS_COLOR = Color.rgb(0, 128, 0);
    public Color SKY_COLOR = Color.rgb(0, 0, 255);
    public Color DARK_GRASS_COLOR = Color.rgb(0, 64, 0);
//    public Color COLOR_DARK_GREEN = Color.rgb(0, 64, 0);

    public final Color COLOR_RED = Color.rgb(255, 0, 0);
    public final Color COLOR_WHITE = Color.rgb(255, 255, 255);
    public final Color COLOR_GREY = Color.rgb(128, 128, 128);
    public final Color COLOR_YELLOW = Color.rgb(255, 255, 0);
    public final Color COLOR_BLACK = Color.rgb(0, 0, 0);

    // Track section definitions
    // Each route must implement these values
    protected double[] trackSections;

    protected int trackDistance;

    protected String route_Info;

    protected String track_map;

    protected String track_name;

    protected double random_event_multiplier;

    protected int award;

    // Constructor
    public Route() {
        initializeTrackSections();
    }

    protected abstract void initializeTrackSections();

    /**
     * Get the track sections for this route.
     * @return Array of track section values
     */
    public double[] getTrackSections() {
        return trackSections;
    }

    /**
     * Get the total length of the route.
     * @return The number of track sections
     */
    public int getRouteLength() {
        return trackSections.length;
    }

    public String getTrackImage(){
        return track_map;
    }

    public String getTrackName(){
        return track_name;
    }

    public int getTrackDistance(){return  trackDistance;}

    public int getAward(){
        return award;
    }

    public String getRoute_Info(){
        return route_Info;
    }

    public double getRandom_event_multiplier(){
        return random_event_multiplier;
    }
}
