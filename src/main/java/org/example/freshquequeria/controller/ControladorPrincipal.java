package org.example.freshquequeria.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;

public class ControladorPrincipal {
    @FXML
    private AnchorPane base;

    private void abrir(String archivo, String titulo){
        try{
            Ventana.abrir(base.getScene().getWindow(),archivo,titulo);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML private void datosProducto(){
        abrir("Datos_Producto", "Datos producto");
    }

    @FXML private void datosCliente(){
        abrir("Datos_Cliente", "Datos Cliente");
    }

    @FXML private void verClientes(){
        abrir("Ver_Clientes", "Tabla Clientes");
    }

    @FXML private void salir() {
        Platform.exit();
    }
}

/*

public class HelloController {



}
 */
