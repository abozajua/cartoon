package cartoon;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

/**
 * MyFaceMover handles the setup of the program logic. It declares
 * MyFace instance variable.
 */
public class MyFaceMover {
    private MyFace myFace;

    /**
     * This is the constructor of the MyFaceMover. The face is initialized here.
     *
     * It also calls the method the sets up the timeline face.
     */
    public MyFaceMover(Pane centerPane) {
        this.myFace = new MyFace(centerPane);
        this.setUpTimelineFace();
    }

    /**
     * This method sets up the timeline of the face.
     *
     * Sets the cycle count and when it finishes, restarts the timeline
     * from the start.
     */
    private void setUpTimelineFace() {
        KeyFrame kf = new KeyFrame(
                Duration.millis(2),
                (ActionEvent e) -> this.updateMovingFace());
        final Timeline timeLine = new Timeline(kf);
        timeLine.setCycleCount(1840);
        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(event -> {
            this.myFace.setXLoc(0);
            timeLine.playFromStart();
        });
        timeLine.setOnFinished(event -> pause.play());
        timeLine.play();
    }

    /**
     * This method updates the position of the face when the action event
     * calls it.
     */
    private void updateMovingFace() {
        this.myFace.moving();
    }
}
