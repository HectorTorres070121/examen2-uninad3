module com.example.examen2u3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.examen2u3 to javafx.fxml;
    exports com.example.examen2u3;
}