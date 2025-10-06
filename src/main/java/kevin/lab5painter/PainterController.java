package kevin.lab5painter;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.util.converter.NumberStringConverter;

public class PainterController {
    // enum representing pen sizes
    private enum PenSize {
        SMALL(2),
        MEDIUM(4),
        LARGE(6);

        private final int radius;

        PenSize(int radius) { this.radius = radius; }

        public int getRadius() { return radius; }
    };

    // GUI components
    @FXML private RadioButton blackRadioButton;
    @FXML private RadioButton redRadioButton;
    @FXML private RadioButton greenRadioButton;
    @FXML private RadioButton blueRadioButton;
    @FXML private RadioButton smallRadioButton;
    @FXML private RadioButton mediumRadioButton;
    @FXML private RadioButton largeRadioButton;

    @FXML private Pane drawingAreaPane;
    @FXML private ToggleGroup colorToggleGroup;
    @FXML private ToggleGroup sizeToggleGroup;

    // New RGB sliders and text fields
    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;

    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;

    // Painter state
    private PenSize radius = PenSize.MEDIUM;
    private Paint brushColor = Color.BLACK;

    // set user data for the RadioButtons
    public void initialize() {
        // Set color and size radio button data
        blackRadioButton.setUserData(Color.BLACK);
        redRadioButton.setUserData(Color.RED);
        greenRadioButton.setUserData(Color.GREEN);
        blueRadioButton.setUserData(Color.BLUE);
        smallRadioButton.setUserData(PenSize.SMALL);
        mediumRadioButton.setUserData(PenSize.MEDIUM);
        largeRadioButton.setUserData(PenSize.LARGE);

        // Bidirectional bindings between sliders and text fields
        Bindings.bindBidirectional(
                redTextField.textProperty(),
                redSlider.valueProperty(),
                new NumberStringConverter()
        );
        Bindings.bindBidirectional(
                greenTextField.textProperty(),
                greenSlider.valueProperty(),
                new NumberStringConverter()
        );
        Bindings.bindBidirectional(
                blueTextField.textProperty(),
                blueSlider.valueProperty(),
                new NumberStringConverter()
        );

        // Listeners to update brush color when sliders change
        redSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());
        greenSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());
        blueSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());

        // Listeners to update brush color when text is edited
        redTextField.textProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());
        greenTextField.textProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());
        blueTextField.textProperty().addListener((obs, oldVal, newVal) -> updateBrushColorFromRGB());
    }

    // Updates brushColor from RGB slider values
    private void updateBrushColorFromRGB() {
        try {
            int red = (int) redSlider.getValue();
            int green = (int) greenSlider.getValue();
            int blue = (int) blueSlider.getValue();

            brushColor = Color.rgb(red, green, blue);
        } catch (NumberFormatException e) {
            // Ignore invalid input
        }
    }

    // Handles drawingArea's onMouseDragged MouseEvent
    @FXML
    private void drawingAreaMouseDragged(MouseEvent e) {
        Circle newCircle = new Circle(e.getX(), e.getY(),
                radius.getRadius(), brushColor);
        drawingAreaPane.getChildren().add(newCircle);
    }

    // Handles color RadioButton selection
    @FXML
    private void colorRadioButtonSelected(javafx.event.ActionEvent e) {
        brushColor = (Color) colorToggleGroup.getSelectedToggle().getUserData();
    }

    // Handles size RadioButton selection
    @FXML
    private void sizeRadioButtonSelected(javafx.event.ActionEvent e) {
        radius = (PenSize) sizeToggleGroup.getSelectedToggle().getUserData();
    }

    // Handles Undo Button
    @FXML
    private void undoButtonPressed(javafx.event.ActionEvent event) {
        int count = drawingAreaPane.getChildren().size();
        if (count > 0) {
            drawingAreaPane.getChildren().remove(count - 1);
        }
    }

    // Handles Clear Button
    @FXML
    private void clearButtonPressed(javafx.event.ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}