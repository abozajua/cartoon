package cartoon;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;

/**
 * MyFace is the composite shape class to set up the face that will be moving.
 * It declares the shapes used in the face composition.
 */
public class MyFace {
    private Ellipse hair;
    private Rectangle hairCover;
    private Circle face;
    private Circle mouth;
    private Rectangle mouthCover;
    private Ellipse leftEye;
    private Circle leftIris;
    private Ellipse rightEye;
    private Circle rightIris;

    /**
     * This is the constructor of MyFace.
     *
     * It  calls the method that sets up the face composite shape and its
     * X location.
     */
    public MyFace(Pane centerPane) {
        this.setUpFace(centerPane);
        this.setXLoc(Constants.START_X_OFFSET);
    }

    /**
     * This method initialized the different shapes that compose the face and
     * adds them to the centerPane.
     */
    private void setUpFace(Pane centerPane) {
        this.hair = new Ellipse(0, Constants.HAIR_YLOC,
                Constants.HAIR_XRADIUS, Constants.HAIR_YRADIUS);
        this.hair.setFill(Constants.HAIR_COLOR);
        this.hairCover = new Rectangle(0, Constants.HAIR_COVER_YLOC,
                Constants.HAIR_COVER_WIDTH, Constants.HAIR_COVER_HEIGHT);
        this.hairCover.setFill(Constants.HAIR_COVER_COLOR);
        this.face = new Circle(0, Constants.FACE_YLOC,
                Constants.FACE_RADIUS, Constants.FACE_COLOR);
        this.mouth = new Circle(0, Constants.MOUTH_YLOC,
                Constants.MOUTH_RADIUS, Constants.MOUTH_COLOR);
        this.mouthCover = new Rectangle(0, Constants.MOUTH_COVER_YLOC,
                Constants.MOUTH_COVER_WIDTH, Constants.MOUTH_COVER_HEIGHT);
        this.mouthCover.setFill(Constants.FACE_COLOR);
        this.leftEye = new Ellipse(0, Constants.LEFT_EYE_CENTER_Y,
                Constants.EYE_XRADIUS, Constants.EYE_YRADIUS);
        this.leftEye.setFill(Constants.EYE_COLOR);
        this.leftIris = new Circle(0, Constants.LEFT_IRIS_CENTER_Y,
                Constants.IRIS_RADIUS, Constants.IRIS_COLOR);
        this.rightEye = new Ellipse(0, Constants.RIGHT_EYE_CENTER_Y,
                Constants.EYE_XRADIUS, Constants.EYE_YRADIUS);
        this.rightEye.setFill(Constants.EYE_COLOR);
        this.rightIris = new Circle(0, Constants.RIGHT_IRIS_CENTER_Y,
                Constants.IRIS_RADIUS, Constants.IRIS_COLOR);

        centerPane.getChildren().addAll(this.hair, this.hairCover, this.face, this.mouth,
                this.mouthCover, this.leftEye, this.leftIris, this.rightEye, this.rightIris);
    }

    /**
     * This method set the new X location of the composite shape of face and
     * adds the amount it moves.
     */
    public void moving() {
        this.setXLoc(this.hair.getCenterX() + Constants.DISTANCE_X);
    }

    /**
     * This method set the first X location of the composite shape of face.
     */
    public void setXLoc(double x) {
        this.hair.setCenterX(x);
        this.hairCover.setX(x - Constants.HAIR_COVER_OFFSET);
        this.face.setCenterX(x);
        this.mouth.setCenterX(x);
        this.mouthCover.setX(x - Constants.MOUTH_COVER_OFFSET);
        this.leftEye.setCenterX(x - Constants.EYE_OFFSET);
        this.leftIris.setCenterX(x - Constants.EYE_OFFSET);
        this.rightEye.setCenterX(x + Constants.EYE_OFFSET);
        this.rightIris.setCenterX(x + Constants.EYE_OFFSET);
    }
}