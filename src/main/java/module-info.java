module org.example.freshquequeria {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.freshquequeria to javafx.fxml;
    exports org.example.freshquequeria;
}