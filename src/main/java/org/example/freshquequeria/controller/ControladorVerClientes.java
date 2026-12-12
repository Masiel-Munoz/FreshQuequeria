package org.example.freshquequeria.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Window;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ClienteJdbcDAO;
import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;
import java.sql.SQLException;

public class ControladorVerClientes {
    @FXML
    private TextField txf_BusquedaRut;
    @FXML
    private TableView<Cliente> tbl_Clientes;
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
    @FXML
    private String Seleccion = null;
    @FXML
    private Label txt_Mensaje;
    private final Conexion db = new Conexion();
    private final ClienteJdbcDAO daOcliente = new ClienteJdbcDAO(db);

    @FXML
    private void editar(){
        Cliente Seleccion = tbl_Clientes.getSelectionModel().getSelectedItem();
        if (Seleccion != null){
            try{
                Window window = tbl_Clientes.getScene().getWindow();
                ControladorCliente controlador = Ventana.abrir(window,"Datos_Cliente","Editar");
                controlador.CargarDatos(Seleccion);
            }catch (IOException e){
                e.printStackTrace();
            }
        }else {
            txt_Mensaje.setText("Seleccione una fila para editar");
        }
    }

    @FXML private void initialize() {
        col_Rut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        col_Nombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        col_Telefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        listar();
    }

    @FXML private void listar(){
        try {
            tbl_Clientes.setItems(FXCollections.observableArrayList(daOcliente.mostrar()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        txt_Mensaje.setText("");
    }

    @FXML private void eliminar(){
        Cliente Selection =  tbl_Clientes.getSelectionModel().getSelectedItem();
        if (Selection == null){
            txt_Mensaje.setText("seleccione una fila");
            return;
        }
        try {
            daOcliente.eliminar(Selection.getRut());
        } catch (SQLException e) {
            txt_Mensaje.setText("error al eliminar: " + e);
            e.printStackTrace();
        }
        listar();
    }

}

/*
    @FXML private void eliminar() {
        if(seleccionado==0) { Dialogos.informar("Seleccione una fila."); return; }
        if(!Dialogos.confirmar("¿Eliminar el registro seleccionado?")) return;
        try {
        dao.eliminar(seleccionado);
        } catch(Exception ex) {
        Dialogos.error(ex);
        return;
        }
        nuevo(); listar(); estado.setText("Registro eliminado.");
    }

 */