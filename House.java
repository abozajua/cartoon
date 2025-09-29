package cartoon;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

/**
 * House is the composite shape class to set up where the face is entering.
 */
public class House {

    /**
     * This is the constructor of House.
     *
     * It  calls the method that sets up the house composite shape.
     */
    public House(Pane centerPane) {
        this.setUpHouse(centerPane);
    }

    /**
     * This method initialized the different shapes that compose the house and
     * adds them to the centerPane.
     */
    public void setUpHouse(Pane centerPane) {
        Rectangle wall = new Rectangle(Constants.WALL_XLOC, Constants.WALL_YLOC,
                Constants.WALL_WIDTH, Constants.WALL_HEIGHT);
        wall.setFill(Constants.WALL_COLOR);
        Polygon ceiling = new Polygon(-78, 241, 239, 241, 81, 73);
        ceiling.setLayoutX(Constants.CEILING_XLOC);
        ceiling.setLayoutY(Constants.CEILING_YLOC);
        ceiling.setFill(Constants.CEILING_COLOR);
        Rectangle leftWindow = new Rectangle(Constants.LEFT_WINDOW_XLOC,
                Constants.LEFT_WINDOW_YLOC, Constants.LEFT_WINDOW_WIDTH,
                Constants.LEFT_WINDOW_HEIGHT);
        leftWindow.setFill(Constants.LEFT_WINDOW_COLOR);
        Rectangle rightWindow = new Rectangle(Constants.RIGHT_WINDOW_XLOC,
                Constants.RIGHT_WINDOW_YLOC, Constants.RIGHT_WINDOW_WIDTH,
                Constants.RIGHT_WINDOW_HEIGHT);
        rightWindow.setFill(Constants.RIGHT_WINDOW_COLOR);
        Rectangle door = new Rectangle(Constants.DOOR_XLOC, Constants.DOOR_YLOC,
                Constants.DOOR_WIDTH, Constants.DOOR_HEIGHT);
        door.setFill(Constants.DOOR_COLOR);
        Circle doorHandle = new Circle(Constants.DOOR_HANDLE_XLOC, Constants.DOOR_HANDLE_YLOC,
                Constants.DOOR_HANDLE_RADIUS, Constants.DOOR_HANDLE_COLOR);

        centerPane.getChildren().addAll(wall, ceiling, leftWindow, rightWindow,
                door, doorHandle);
    }
}