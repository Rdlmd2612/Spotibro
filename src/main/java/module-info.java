module com.example.spotibro {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens com.example.spotibro to javafx.fxml;
    exports com.example.spotibro;
}