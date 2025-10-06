module kevin.lab5painter {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens kevin.lab5painter to javafx.fxml;
    exports kevin.lab5painter;
}