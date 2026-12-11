package org.example.freshquequeria.controller;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import org.example.freshquequeria.model.Producto;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;

public class ControladorPrincipal {
    @FXML private TextField txtF_BusquedaPorCodigo;
    @FXML private TableView <Producto> tbl_Datos;
    @FXML private TableColumn <Producto, String> col_Codigo;
    @FXML private TableColumn <Producto, String> col_Tipo;
    @FXML private TableColumn <Producto, String> col_Cliente;
    @FXML private TableColumn <Producto, String> col_Delivery;
    @FXML private TableColumn <Producto, String> col_FechaEntrega;
    @FXML private TableColumn <Producto, Integer> col_Valor;
    @FXML private TableColumn <Producto, String> col_Estado;
    @FXML private Button btn_Editar;
    @FXML private Button btn_Eliminar;
    @FXML private Button btn_Recargar;
    @FXML private ComboBox btn_VerTipo;
    @FXML private Label txt_mensaje;
    @FXML private AnchorPane base;
    private int seleccion=0;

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

    @FXML private void Iniciar(){
        col_Codigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        col_Tipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        col_Cliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        col_Delivery.setCellValueFactory(new PropertyValueFactory<>("delivery"));
        col_FechaEntrega.setCellValueFactory(new PropertyValueFactory<>("fecha de entrega"));
        col_Valor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        col_Estado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tbl_Datos.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Producto>() {
            @Override
            public void changed(ObservableValue <? extends Producto> o, Producto antes, Producto ahora) {
            }
        });
        listar();
    }

    @FXML private void listar() {
        try {
            tbl_Datos.setItems(FXCollections.observableArrayList());
            datosProducto();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML private void eliminar(){
        if(seleccion==0) {
            txt_mensaje.setText("Seleccione una fila.");
            return;
        }
        /*
        try {
        dao.eliminar(seleccionado);
        } catch(Exception ex) {
        return;
        }
        listar();
        setText.setText("Registro eliminado.");
         */
    }

    @FXML private void editar(){

    }

}
/*
 */

