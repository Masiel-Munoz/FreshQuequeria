package org.example.freshquequeria.utilities;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.example.freshquequeria.HelloApplication;

import java.io.IOException;

public final class Ventana {
    private Ventana() {}

    public static <T> T abrir(Window window, String archivo, String titulo) throws IOException {
        return abrir(window, archivo, titulo, null);
    }

    public static <T> T abrir(Window window, String archivo, String titulo, Runnable alCerrar) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("/view/" + archivo + ".fxml"));
        Parent root = loader.load();

        Stage stage = new Stage();
        stage.setTitle(titulo);
        stage.setScene(new Scene(root));

        if (window != null) {
            stage.initOwner(window);
            stage.initModality(Modality.WINDOW_MODAL);
        }

        if (alCerrar != null) {
            stage.setOnHidden(event -> alCerrar.run());
        }

        stage.showAndWait();
        return loader.getController();
    }
}