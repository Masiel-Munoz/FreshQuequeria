package org.example.freshquequeria.controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Window;
import org.example.freshquequeria.HelloApplication;
import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.utilities.Ventana;

import java.io.IOException;

import static org.example.freshquequeria.utilities.Ventana.abrir;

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
    @FXML
    private String Seleccion = null;

    @FXML
    private void editar(){
        Cliente Seleccion = (Cliente) tbl_Clientes.getSelectionModel().getSelectedItem();
        if (Seleccion != null){
            try{
                Window window = tbl_Clientes.getScene().getWindow();
                ControladorCliente controlador = Ventana.abrir(window,"Datos_Cliente","Editar");
                controlador.CargarDatos(Seleccion);
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}

/*
    @FXML private void Mostrar(){
        tbl_Clientes.setItems(FXCollections.observableArrayList(//));
    }


    @FXML private void Iniciar(){
        col_Rut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        col_Nombre.setCellValueFactory(new PropertyValueFactory<>("nombre_completo"));
        col_Telefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        col_idProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));
        tbl_Clientes.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Cliente>() {
            @Override
            public void changed(ObservableValue<? extends Cliente> o, Object antes, Object ahora) {
                Cargar(ahora);
            }
        });
        listar();
    }
}

    private void cargar(Cliente x) {
        seleccionado=x==null ? 0 : x.getId();
        txtRut.setText(x==null ? "" : String.valueOf(x.getRut()));
        txtNombre.setText(x==null ? "" : String.valueOf(x.getNombre()));
        txtMail.setText(x==null ? "" : String.valueOf(x.getMail()));
        estado.setText(x==null ? "Nuevo registro" : "Editando ID " + seleccionado);
    }


    //Convertir id a string:
private void cargar(Cliente x) {
    // Assign null if x is null, otherwise get the String ID
    seleccionado = (x == null) ? null : x.getId();

    txtRut.setText(x == null ? "" : String.valueOf(x.getRut()));
    txtNombre.setText(x == null ? "" : String.valueOf(x.getNombre()));
    txtMail.setText(x == null ? "" : String.valueOf(x.getMail()));

    // Concatenation (+ seleccionado) works the exact same way with Strings
    estado.setText(x == null ? "Nuevo registro" : "Editando ID " + seleccionado);
}

    @FXML private void nuevo() { tabla.getSelectionModel().clearSelection(); cargar(null); }

    @FXML private void guardar() {
        try {
            Cliente x=new Cliente(seleccionado,Validacion.rut(txtRut.getText()), Validacion.texto(txtNombre.getText(),"nombre"), Validacion.mail(txtMail.getText()));
            dao.guardar(x);
        } catch(Exception ex) { Dialogos.error(ex); return; }
        // Si el refresco falla, el INSERT ya está confirmado: no repetir Guardar.
        nuevo(); listar(); estado.setText("Registro guardado. Pulse Listar si necesita refrescar.");
    }

    @FXML private void eliminar() {
        if(seleccionado==0) { Dialogos.informar("Seleccione una fila."); return; }
        if(!Dialogos.confirmar("¿Eliminar el registro seleccionado?")) return;
        try { dao.eliminar(seleccionado); }
        catch(Exception ex) { Dialogos.error(ex); return; }
        nuevo(); listar(); estado.setText("Registro eliminado.");
    }

    @FXML private void listar() {
        try { tabla.setItems(FXCollections.observableArrayList(dao.listar())); nuevo(); }
        catch(Exception ex) { Dialogos.error(ex); }
    }
}

    @FXML private void initialize() {
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colMail.setCellValueFactory(new PropertyValueFactory<>("mail"));
        tabla.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Cliente>() {
            @Override public void changed(ObservableValue<? extends Cliente> o, Cliente antes, Cliente ahora) { cargar(ahora); }
        });
        listar();
    }
 */