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
import javafx.stage.Window;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ProductoJdbcDAO;
import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.model.Producto;
import org.example.freshquequeria.utilities.Ventana;


import java.io.IOException;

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
    private TableColumn<Producto, String> col_Fecha;
    @FXML
    private TableColumn<Producto, String> col_Hora;
    @FXML
    private TableColumn<Producto, String> col_Valor;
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


    @FXML
    private void initialize() {
        cmb_VerTipo.getItems().addAll("Brownie", "Cupcake", "Queque");
        col_Codigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        col_Tipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        col_Cliente.setCellValueFactory(cellData -> {
            Cliente c = cellData.getValue().getCliente();
            return new SimpleStringProperty(c.getNombreCompleto() + " (" + c.getRut() + ")");
        });
        col_Delivery.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().isDelivery() ? "✔" : "✖")//Pone símbolo según isDelivery()
        );
        col_Delivery.setCellFactory(columna -> new javafx.scene.control.TableCell<Producto, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    if ("✔".equals(item)) {
                        setStyle("-fx-text-fill: #2e7d32; -fx-font-weight: bold; -fx-alignment: CENTER;");
                    } else {
                        setStyle("-fx-text-fill: #d32f2f; -fx-font-weight: bold; -fx-alignment: CENTER;");
                    }
                }
            }
        });
        col_Fecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        col_Hora.setCellValueFactory(new PropertyValueFactory<>("hora"));

        java.text.NumberFormat formatoCLP = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.forLanguageTag("es-CL"));
        col_Valor.setCellValueFactory(cellData -> {
            long valor = cellData.getValue().getValor();
            return new SimpleStringProperty(formatoCLP.format(valor));
        });

        col_Estado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        col_Estado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tbl_Datos.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Producto>() {
            @Override
            public void changed(ObservableValue<? extends Producto> o, Producto antes, Producto ahora) {
            }
        });
        listar();
    }

    @FXML
    private void listar() {
        try {
            tbl_Datos.setItems(FXCollections.observableArrayList(daOproducto.obtenerTodos()));
        } catch (Exception e) {
            txt_mensaje.setText("Error al cargar productos");
            e.printStackTrace();
        }
    }

    @FXML
    private void datosProducto() {
        abrir("Datos_Producto", "Datos producto");
    }

    @FXML
    private void datosCliente() {
        abrir("Datos_Cliente", "Datos Cliente");
    }

    @FXML
    private void verClientes() {
        abrir("Ver_Clientes", "Tabla Clientes");
    }

    @FXML
    private void salir() {
        Platform.exit();
    }

    @FXML
    private void eliminar() {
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
        Producto Seleccion = tbl_Datos.getSelectionModel().getSelectedItem();
        if (Seleccion != null){
            try{
                Window window = tbl_Datos.getScene().getWindow();
                ControladorProducto controlador = Ventana.abrir(window,"Datos_Producto","Editar");
                controlador.cargarDatos(Seleccion);
            }catch (IOException e){
                e.printStackTrace();
            }
        }else {
            txt_mensaje.setText("Seleccione una fila para editar");
        }
    }

}
/*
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

