module com.example.oop_proj {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens com.example.oop_proj to javafx.fxml;
    exports com.example.oop_proj;
}