package org.example.freshquequeria.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Window;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ClienteJdbcDAO;
import org.example.freshquequeria.model.Cliente;

import java.io.IOException;

import static org.example.freshquequeria.utilities.Ventana.abrir;

public class ControladorCliente {
    @FXML private TextField txf_Rut;
    @FXML private TextField txf_Nombre;
    @FXML private TextField txf_Telefono;
    @FXML private Button btn_Guardar;
    @FXML private Button btn_VerClientes;
    @FXML private Label txt_mensaje;
    private String seleccion = null;
    private final Conexion db = new Conexion();
    private final ClienteJdbcDAO daOcliente = new ClienteJdbcDAO(db);

    @FXML private void verClientes() throws IOException {
        Window owner = btn_VerClientes.getScene().getWindow();
        abrir(owner, "Ver_Clientes", "Ver clientes");
    }

    public void CargarDatos(Cliente cliente) {
        if (cliente == null) return;

        seleccion = cliente.getRut();
        txf_Rut.setText(cliente.getRut() != null ? cliente.getRut() : "");
        txf_Rut.setDisable(true);
        txf_Nombre.setText(cliente.getNombreCompleto() != null ? cliente.getNombreCompleto() : "");
        txf_Telefono.setText(cliente.getTelefono() != null ? cliente.getTelefono() : "");
        if (txt_mensaje != null) {
            txt_mensaje.setText("");
        }
    }

    @FXML private void Guardar() {
        String rut = txf_Rut.getText();
        String nombre_completo = txf_Nombre.getText();
        String telefono = txf_Telefono.getText();

        if (rut.isBlank() && nombre_completo.isBlank() && telefono.isBlank()) {
            txt_mensaje.setStyle("-fx-text-fill: #d32f2f;");
            txt_mensaje.setText("Error al guardar: Complete los datos.");
            return;
        }

        try {
            Cliente cliente = new Cliente(rut, nombre_completo, telefono);
            daOcliente.guardar(cliente);
            txt_mensaje.setStyle("-fx-text-fill: #2e7d32;");
            txt_mensaje.setText("Cliente guardado.");
        } catch (Exception e) {
            txt_mensaje.setStyle("-fx-text-fill: #d32f2f;");
            txt_mensaje.setText("Error al guardar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}