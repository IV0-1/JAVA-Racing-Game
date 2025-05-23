package seng201.team0.models.routes;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.io.InputStream;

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

    protected String routeInfo;

    protected String trackMap;

    protected String trackName;

    protected double randomEventMultiplier;

    protected int award;

    protected InputStream trackMapStream;

    protected Image trackImage;

    // Constructor
    public Route() {
        initializeTrackSections();
    }

    /**
     * Initialise given route with its tracks and variables
     */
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

    /**
     * Returns the track image
     * @return trackMap
     */
    public Image getTrackImage(){
        return trackImage;
    }

    /**
     * Returns the track's name
     * @return trackName
     */
    public String getTrackName(){
        return trackName;
    }

    /**
     * Get Track distance
     * @return trackDistance
     */
    public int getTrackDistance(){return  trackDistance;}

    /**
     * Get award pf tracl
     * @return award
     */
    public int getAward(){
        return award;
    }

    /**
     * Gets the description and info of track
     * @return routeInfo
     */
    public String getrouteInfo(){
        return routeInfo;
    }

    /**
     * Return the multiplier of maps for events
     * @return
     */
    public double getrandomEventMultiplier(){
        return randomEventMultiplier;
    }
}
