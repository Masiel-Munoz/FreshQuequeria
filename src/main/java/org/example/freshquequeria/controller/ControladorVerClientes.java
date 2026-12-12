package org.example.freshquequeria.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControladorVerClientes {
    @FXML
    private TextField txf_BusquedaRut;
    @FXML
    private TableView tbl_Clientes;
    @FXML
    private TableColumn col_Rut;
    @FXML
    private TableColumn col_Nombre;
    @FXML
    private TableColumn col_Telefono;
    @FXML
    private TableColumn col_idProducto;
    @FXML
    private Button btn_Editar;
    @FXML
    private Button btn_Eliminar;
    @FXML
    private Button btn_Recargar;
    @FXML
    private ComboBox cmb_VerTipo;
}
    /*
    @FXML private void Mostrar(){
        tbl_Clientes.setItems(FXCollections.observableArrayList(//));
    }
}

     */