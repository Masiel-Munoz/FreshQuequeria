package org.example.freshquequeria.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Window;
import org.example.freshquequeria.HelloApplication;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ClienteJdbcDAO;
import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ControladorVerClientes {
    @FXML
    private TextField txf_BusquedaRut;
    @FXML
    private TableView<Cliente> tbl_Clientes;
    @FXML
    private TableColumn<Cliente, String> col_Rut;
    @FXML
    private TableColumn<Cliente, String> col_Nombre;
    @FXML
    private TableColumn<Cliente, String> col_Telefono;
    @FXML
    private TableColumn col_idProducto;
    @FXML
    private Button btn_Editar;
    @FXML
    private Button btn_Eliminar;
    @FXML
    private ComboBox cmb_VerTipo;
    @FXML
    private Label txt_Mensaje;
    @FXML
    private Label txt_Clientes;

    private final Conexion db = new Conexion();
    private final ClienteJdbcDAO daOcliente = new ClienteJdbcDAO(db);
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    @FXML
    private void editar() {
        Cliente clienteSeleccionado = tbl_Clientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado != null) {
            try {
                Window window = tbl_Clientes.getScene().getWindow();
                Ventana.<ControladorCliente>abrir(
                        window,
                        "Datos_Cliente",
                        "Editar",
                        controlador -> controlador.CargarDatos(clienteSeleccionado),
                        this::listar
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void initialize() throws SQLException {
        col_Rut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        col_Nombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        col_Telefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        FilteredList<Cliente> listaFiltrada = new FilteredList<>(listaClientes, c -> true);

        txf_BusquedaRut.textProperty().addListener((observable, oldValue, newValue) -> {
            listaFiltrada.setPredicate(cliente -> {
                if (newValue == null || newValue.isBlank()) {
                    return true;
                }
                String filtro = newValue.trim().toUpperCase();
                return cliente.getRut().toUpperCase().contains(filtro);
            });
        });

        SortedList<Cliente> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tbl_Clientes.comparatorProperty());
        tbl_Clientes.setItems(listaOrdenada);

        listar();


        List<Cliente> filas= daOcliente.mostrar();
        tbl_Clientes.setItems(FXCollections.observableArrayList(filas)); txt_Clientes.setText("Clientes: " + filas.size());

    }

    @FXML
    private void listar() {
        try {
            listaClientes.setAll(daOcliente.mostrar());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void eliminar() {
        Cliente clienteSeleccionado = tbl_Clientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado == null) {
            txt_Mensaje.setStyle("-fx-text-fill: #d32f2f;");
            txt_Mensaje.setText("Seleccione una fila para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Eliminar al cliente " + clienteSeleccionado.getNombreCompleto() + "?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                boolean eliminado = daOcliente.eliminar(clienteSeleccionado.getRut());
                if (eliminado) {
                    listar();
                    txt_Mensaje.setStyle("-fx-text-fill: #2e7d32;");
                    txt_Mensaje.setText("Cliente eliminado correctamente.");
                } else {
                    txt_Mensaje.setStyle("-fx-text-fill: #d32f2f;");
                    txt_Mensaje.setText("No se encontró el cliente para eliminar.");
                }
            } catch (SQLException e) {
                txt_Mensaje.setStyle("-fx-text-fill: #d32f2f;");
                txt_Mensaje.setText("Error al eliminar: el cliente tiene pedidos asociados.");
                e.printStackTrace();
            }
        }
    }
}