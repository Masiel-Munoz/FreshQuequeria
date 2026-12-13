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
        abrir( owner ,"Ver_Clientes", "Ver Clientes");
    }

    public void CargarDatos(Cliente cliente){
        seleccion = (cliente == null) ? null : cliente.getRut();

        txf_Nombre.setText(cliente == null ? "" : String.valueOf(cliente.getNombreCompleto()));
        txf_Telefono.setText(cliente == null ? "" : String.valueOf(cliente.getTelefono()));
        txt_mensaje.setText("");//Limpia el mensaje previo al cargar.
    }

    @FXML private void Guardar(){
        String rut = txf_Rut.getText();
        String nombre_completo = txf_Nombre.getText();
        String telefono = txf_Telefono.getText();

        if(rut.isBlank() && nombre_completo.isBlank() && telefono.isBlank()){//Si todos los campos están vacíos muestra un mensaje.
            txt_mensaje.setText("Error al guardar: Complete los datos");
            return;
        }

        try {
            Cliente cliente = new Cliente(rut, nombre_completo, telefono);//Si al menos un campo tiene texto, muestra un mensaje más específico.
            daOcliente.guardar(cliente);
            txt_mensaje.setStyle("-fx-text-fill: #2e7d32;");//Texto verde.
            txt_mensaje.setText("Cliente guardado");

        } catch (Exception e) {

            txt_mensaje.setStyle("-fx-text-fill: #d32f2f");//Texto rojo.
            txt_mensaje.setText("Error al guardar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/*

@FXML
private void guardar() {
    String rut = txf_Rut.getText().trim();
    String nombre = txf_Nombre.getText().trim();
    String telefono = txf_Telefono.getText().trim();

    if (rut.isEmpty() || nombre.isEmpty()) {
        txt_mensaje.setText("El RUT y el nombre son obligatorios.");
        return;
    }

    try {
        Cliente cliente = new Cliente(rut, nombre, telefono);
        DAOcliente.guardar(cliente); // Ensure guardar() is static, or use an instance
        txt_mensaje.setText("Cliente guardado con éxito.");
    } catch (Exception e) {
        txt_mensaje.setText("Error al guardar el cliente: " + e.getMessage());
        e.printStackTrace();
    }
}

@FXML private void guardar() {
        try {
            Cliente x=new Cliente(seleccionado,Validacion.rut(txtRut.getText()), Validacion.texto(txtNombre.getText(),"nombre"), Validacion.mail(txtMail.getText()));
            dao.guardar(x);
        } catch(Exception ex) { Dialogos.error(ex); return; }
        // Si el refresco falla, el INSERT ya está confirmado: no repetir Guardar.
        nuevo();
        listar();
        estado.setText("Registro guardado. Pulse Listar si necesita refrescar.");
    }
 */