package org.example.freshquequeria.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;

public class ControladorPrincipal {
    @FXML private TextField txtF_BusquedaPorCodigo;
    @FXML private TableView tbl_Datos;
    @FXML private TableColumn col_Codigo;
    @FXML private TableColumn col_Tipo;
    @FXML private TableColumn col_Cliente;
    @FXML private TableColumn col_Delivery;
    @FXML private TableColumn col_FechaEntrega;
    @FXML private TableColumn col_Valor;
    @FXML private TableColumn col_Estado;
    @FXML private Button btn_Editar;
    @FXML private Button btn_Eliminar;
    @FXML private Button btn_Recargar;
    @FXML private ComboBox btn_VerTipo;
    @FXML private AnchorPane base;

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

