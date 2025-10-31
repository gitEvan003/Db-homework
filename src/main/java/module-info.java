module org.example.automotivecomboboxproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens org.example.automotivecomboboxproject to javafx.fxml;
    exports org.example.automotivecomboboxproject;
}