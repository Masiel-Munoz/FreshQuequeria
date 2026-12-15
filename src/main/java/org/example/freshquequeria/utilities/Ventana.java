package org.example.freshquequeria.utilities;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.example.freshquequeria.HelloApplication;

import java.io.IOException;
import java.util.function.Consumer;

public final class Ventana {
    private Ventana() {}

    // 1. Versión de 3 parámetros (para abrir ventanas simples sin configuración ni acción al cerrar)
    public static <T> T abrir(Window window, String archivo, String titulo) throws IOException {
        return abrir(window, archivo, titulo, null, null);
    }

    // 2. Versión de 4 parámetros (para abrir ventanas con acción al cerrar, como crearCliente en pedidos)
    public static <T> T abrir(Window window, String archivo, String titulo, Runnable alCerrar) throws IOException {
        return abrir(window, archivo, titulo, null, alCerrar);
    }

    // 3. Versión completa de 5 parámetros (para Editar, donde cargas datos ANTES de mostrar y recargas al cerrar)
    public static <T> T abrir(Window window, String archivo, String titulo, Consumer<T> configurar, Runnable alCerrar) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("/view/" + archivo + ".fxml"));
        Parent root = loader.load();
        T controlador = loader.getController();

        if (configurar != null) {
            configurar.accept(controlador);
        }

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
        return controlador;
    }
}