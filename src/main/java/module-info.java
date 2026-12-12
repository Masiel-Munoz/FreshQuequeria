module org.example.freshquequeria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens org.example.freshquequeria.controller to javafx.fxml;
    opens org.example.freshquequeria.model to javafx.base;
    exports org.example.freshquequeria;
}