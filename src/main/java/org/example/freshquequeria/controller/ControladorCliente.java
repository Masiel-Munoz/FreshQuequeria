package org.example.freshquequeria.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Window;

import java.io.IOException;

import static org.example.freshquequeria.utilities.Ventana.abrir;

public class ControladorCliente {
    @FXML private TextField txf_Rut;
    @FXML private TextField txf_Nombre;
    @FXML private TextField txf_Telefono;
    @FXML private Button btn_Guardar;
    @FXML private Button btn_VerClientes;
    @FXML private Label txt_mensaje;

    @FXML private void verClientes() throws IOException {
        Window owner = btn_VerClientes.getScene().getWindow();
        abrir( owner ,"Ver_Clientes", "Ver Clientes");
    }


}