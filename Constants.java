package cartoon;
import javafx.scene.paint.Color;

/**
 * Constants is the class that keeps track of location, sizes and colors of
 * the scenes, panes and shapes.
 */
public class Constants {
    public static final int SCENE_WIDTH = 1100;
    public static final int SCENE_HEIGHT = 850;

    public static final int TOP_PANE_WIDTH = 1100;
    public static final int TOP_PANE_HEIGHT = 260;

    public static final int CENTER_PANE_WIDTH = 1100;
    public static final int CENTER_PANE_HEIGHT = 480;

    public static final int BOTTOM_PANE_WIDTH = 1100;
    public static final int BOTTOM_PANE_HEIGHT = 110;

    public static final String BOTTOM_PANE_COLOR = "-fx-background-color: #5A9923";

    public static final double SUN_RADIUS = 50;
    public static final Color SUN_COLOR = Color.rgb(255,217,102);
    public static final Color SUN_CHANGE_COLOR = Color.rgb(255,128,0);

    public static final double WALL_XLOC = 790;
    public static final double WALL_YLOC = 197;
    public static final double WALL_WIDTH = 250;
    public static final double WALL_HEIGHT = 250;
    public static final Color WALL_COLOR = Color.rgb(195,171,208);

    public static final double LEFT_WINDOW_XLOC = 831.88;
    public static final double LEFT_WINDOW_YLOC = 250;
    public static final double LEFT_WINDOW_WIDTH = 51.25;
    public static final double LEFT_WINDOW_HEIGHT = 51.25;
    public static final Color LEFT_WINDOW_COLOR = Color.rgb(213,228,245);

    public static final double RIGHT_WINDOW_XLOC = 950.63;
    public static final double RIGHT_WINDOW_YLOC = 249;
    public static final double RIGHT_WINDOW_WIDTH = 51.25;
    public static final double RIGHT_WINDOW_HEIGHT = 51.25;
    public static final Color RIGHT_WINDOW_COLOR = Color.rgb(213,228,245);

    public static final double DOOR_XLOC = 886;
    public static final double DOOR_YLOC = 322;
    public static final double DOOR_WIDTH = 60;
    public static final double DOOR_HEIGHT = 125;
    public static final Color DOOR_COLOR = Color.rgb(166,128,184);

    public static final double DOOR_HANDLE_XLOC = 930;
    public static final double DOOR_HANDLE_YLOC = 380;
    public static final double DOOR_HANDLE_RADIUS = 5;
    public static final Color DOOR_HANDLE_COLOR = Color.rgb(51,51,51);

    public static final double CEILING_XLOC = 838;
    public static final double CEILING_YLOC = -44;
    public static final Color CEILING_COLOR = Color.rgb(51,51,51);

    public static final double FACE_YLOC = 155;
    public static final double FACE_RADIUS = 70;
    public static final Color FACE_COLOR = Color.rgb(255,204,153);

    public static final double MOUTH_YLOC = 165;
    public static final double MOUTH_RADIUS = 40;
    public static final Color MOUTH_COLOR = Color.WHITE;

    public static final double MOUTH_COVER_YLOC = 115;
    public static final double MOUTH_COVER_WIDTH = 100;
    public static final double MOUTH_COVER_HEIGHT = 50;

    public static final double EYE_XRADIUS = 16;
    public static final double EYE_YRADIUS = 10;
    public static final Color EYE_COLOR = Color.WHITE;
    public static final double LEFT_EYE_CENTER_Y = 130;
    public static final double RIGHT_EYE_CENTER_Y = 130;

    public static final double IRIS_RADIUS = 6;
    public static final Color IRIS_COLOR = Color.BLACK;
    public static final double LEFT_IRIS_CENTER_Y = 130;
    public static final double RIGHT_IRIS_CENTER_Y = 130;

    public static final double HAIR_XRADIUS = 100;
    public static final double HAIR_YRADIUS = 150;
    public static final Color HAIR_COLOR = Color.rgb(102,51,0);
    public static final double HAIR_YLOC = 215;

    public static final double HAIR_COVER_YLOC = 235;
    public static final double HAIR_COVER_WIDTH = 200;
    public static final double HAIR_COVER_HEIGHT = 150;
    public static final Color HAIR_COVER_COLOR = Color.rgb(153,204,255);

    public static final double DISTANCE_X = 0.5;
    public static final double START_X_OFFSET = 0;
    public static final double EYE_OFFSET = 25;
    public static final double MOUTH_COVER_OFFSET = 45;
    public static final double HAIR_COVER_OFFSET = 100;
}