package org.example.freshquequeria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.freshquequeria.config.Conexion;

import java.io.IOException;
import java.sql.SQLException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException, SQLException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/view/Principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("FreshQuequeria");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();
        Conexion conexion = new Conexion();
        conexion.inicializar();
    }
}