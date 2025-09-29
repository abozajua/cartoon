package cartoon;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * PaneOrganizer is the top-level object and handles the graphical setup.
 * It contains the different panes methods.
 *
 * Declares the root, label, and sun instance variables and the distance
 * and count attributes.
 */
public class PaneOrganizer {
    private BorderPane root;
    private Label label;
    private int distance = 3737;
    private Circle sun;
    private int count = 1;

    /**
     * This is the constructor of the PaneOrganizer. The root and label are
     * initialized here.
     *
     * It also calls the methods that create the top, center, and bottom panes
     * and the one that sets up the timeline label.
     */
    public PaneOrganizer() {
        this.root = new BorderPane();
        this.root.setStyle("-fx-background-color: #99CCFF");
        this.label = new Label();
        this.createTopPane();
        this.createCenterPane();
        this.createBottomPane();
        this.setUpTimelineLabel();
    }

    /**
     * This method returns the root of BorderPane.
     */
    public BorderPane getRoot() {
        return this.root;
    }

    /**
     * This method creates the top pane, sets its size, alignment, and spacing,
     * adding it to the root.
     *
     * Instantiates the sun and sets its initial color. It also adds the sun and the
     * label to the top pane.
     *
     * Calls the key event method that makes the sun to change its color.
     */
    private void createTopPane() {
        HBox topPane = new HBox();
        topPane.setPrefSize(Constants.TOP_PANE_WIDTH,Constants.TOP_PANE_HEIGHT);
        topPane.setAlignment(Pos.CENTER);
        topPane.setSpacing(600);
        this.sun = new Circle(Constants.SUN_RADIUS);
        this.sun.setFill(Constants.SUN_COLOR);
        topPane.getChildren().addAll(this.sun,this.label);
        this.root.setTop(topPane);
        this.root.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
        this.sun.setFocusTraversable(true);
    }

    /**
     * This method creates the center pane, sets its size, and adds it to the root.
     *
     * Instantiates MyFaceMover and House classes.
     */
    private void createCenterPane() {
        Pane centerPane = new Pane();
        centerPane.setPrefSize(Constants.CENTER_PANE_WIDTH,Constants.CENTER_PANE_HEIGHT);
        this.root.setCenter(centerPane);
        new MyFaceMover(centerPane);
        new House(centerPane);
    }

    /**
     * This method creates the bottom pane, sets its size and style, and adds it to
     * the root.
     *
     * Creates a bottom and the action event to make it quit with the click.
     */
    private void createBottomPane() {
        StackPane bottomPane = new StackPane();
        bottomPane.setPrefSize(Constants.BOTTOM_PANE_WIDTH,Constants.BOTTOM_PANE_HEIGHT);
        bottomPane.setStyle(Constants.BOTTOM_PANE_COLOR);
        Button button = new Button("Quit");
        StackPane.setAlignment(button, Pos.CENTER_LEFT);
        this.root.setBottom(bottomPane);
        bottomPane.getChildren().add(button);
        button.setOnAction((ActionEvent e) -> System.exit(0));
        bottomPane.setFocusTraversable(false);
        button.setFocusTraversable(false);
    }

    /**
     * This method sets up the timeline of the label.
     *
     * Sets the cycle count and when it finishes, restarts the timeline
     * from the start.
     */
    private void setUpTimelineLabel() {
        KeyFrame kfDate = new KeyFrame(
                Duration.millis(1),
                (ActionEvent e) -> this.updateLabel());
        Timeline timeLineLabel = new Timeline(kfDate);
        timeLineLabel.setCycleCount(3738);
        timeLineLabel.setOnFinished(event -> {
            this.label.setText("YOU ARE AT HOME!");
            timeLineLabel.setDelay(Duration.seconds(1));
            this.distance = 3737;
            timeLineLabel.playFromStart();
        });
        timeLineLabel.play();
    }

    /**
     * This method updates the label when the action event calls it.
     */
    private void updateLabel() {
        this.label.setText("Distance from home: " + this.distance-- + " miles");
    }

    /**
     * This method sets up the key event of the sun. Making it to change its color
     * using a count.
     */
    private void handleKeyPress(KeyEvent e) {
        KeyCode keyPressed = e.getCode();
        if (keyPressed == KeyCode.SPACE) {
            if (this.count % 2 != 0) {
                this.sun.setFill(Constants.SUN_CHANGE_COLOR);
            } else {
                this.sun.setFill(Constants.SUN_COLOR);
            }
            this.count++;
        }
        //this makes sure that once the user input is handled, the event is consumed
        e.consume();
    }
}