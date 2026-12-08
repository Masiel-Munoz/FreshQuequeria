package org.example.freshquequeria.utilities;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Window;
import org.example.freshquequeria.HelloApplication;

import java.io.IOException;

public final class Ventana { //final es usado para que no se creen subclases en base a esta
    private Ventana(){};

    public static void abrir(Window window, String archivo, String titulo) throws IOException {
        Parent root = FXMLLoader.load(HelloApplication.class.getResource("/view/"+archivo+".fxml"));
    }
}
