package org.example.freshquequeria.controller;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ProductoJdbcDAO;
import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.model.Producto;
import org.example.freshquequeria.utilities.Ventana;


import java.io.IOException;
import java.sql.SQLException;

public class ControladorPrincipal {
    @FXML
    private TextField txtF_BusquedaPorCodigo;
    @FXML
    private TableView<Producto> tbl_Datos;
    @FXML
    private TableColumn<Producto, String> col_Codigo;
    @FXML
    private TableColumn<Producto, String> col_Tipo;
    @FXML
    private TableColumn<Producto, String> col_Cliente;
    @FXML
    private TableColumn<Producto, String> col_Delivery;
    @FXML
    private TableColumn<Producto, String> col_FechaEntrega;
    @FXML
    private TableColumn<Producto, Integer> col_Valor;
    @FXML
    private TableColumn<Producto, String> col_Estado;
    @FXML
    private Button btn_Editar;
    @FXML
    private Button btn_Eliminar;
    @FXML
    private Button btn_Recargar;
    @FXML
    private ComboBox cmb_VerTipo;
    @FXML
    private Label txt_mensaje;
    @FXML
    private AnchorPane base;
    private int seleccion = 0;

    private final Conexion db = new Conexion();
    private final ProductoJdbcDAO daOproducto = new ProductoJdbcDAO(db);
    private final ObservableList<Producto> listaProducto = FXCollections.observableArrayList();

    private void abrir(String archivo, String titulo) {
        try {
            Ventana.abrir(base.getScene().getWindow(), archivo, titulo);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML private void initialize() {
        cmb_VerTipo.getItems().addAll("Brownie","Cupcake","Queque");
        col_Codigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        col_Tipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        col_Cliente.setCellValueFactory(cellData -> {
            Cliente c = cellData.getValue().getCliente();
            return new SimpleStringProperty(c.getNombreCompleto() + " (" + c.getRut() + ")");
        });
        col_Delivery.setCellValueFactory(new PropertyValueFactory<>("delivery"));
        col_FechaEntrega.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        col_Valor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        col_Estado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tbl_Datos.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Producto>() {
            @Override
            public void changed(ObservableValue<? extends Producto> o, Producto antes, Producto ahora) {
            }
        });
        listar();
    }

    @FXML private void listar() {
        try {
            tbl_Datos.setItems(FXCollections.observableArrayList(daOproducto.obtenerTodos()));
        } catch (Exception e) {
            txt_mensaje.setText("Error al cargar productos");
            e.printStackTrace();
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

    @FXML private void eliminar(){
        System.out.println("comming soon");
        /*
        Producto Selection =  tbl_Datos.getSelectionModel().getSelectedItem();
        if (Selection == null){
            txt_mensaje.setText("seleccione una fila");
            return;
        }
        try {
            ProductoJdbcDAO.eliminar(Selection.getCodigo());
        } catch (SQLException e) {
            txt_mensaje.setText("error al eliminar: " + e);
            e.printStackTrace();
        }
        listar();

         */
    }

    @FXML private void editar(){
        System.out.println("comming soon");
    }

}
/*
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
 */

