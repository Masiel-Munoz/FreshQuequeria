package org.example.freshquequeria.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.PopupWindow;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

import static org.example.freshquequeria.utilities.Ventana.abrir;

public class ControladorProducto {
    @FXML private TextField txf_Codigo;
    @FXML private ComboBox cmb_TipoHorneado;
    @FXML private DatePicker dt_FechaEntrega;
    @FXML private CheckBox chk_delivery;
    @FXML private TextField txf_FechaEntrega;
    @FXML private TextField txf_RutCliente;
    @FXML private VBox Vbx_Direccion;
    @FXML private TextField txf_Direccion;
    @FXML private Button btn_CrearCliente;
    @FXML private HBox Vbx_DatosBrownie;
    @FXML private TextField txf_PorChoco;
    @FXML private ComboBox cmb_Tipo;
    @FXML private HBox Vbx_DatosQueque;
    @FXML private TextField txf_Sabor;
    @FXML private ComboBox cmb_Complemento;
    @FXML private HBox Vbx_DatosCupcake;
    @FXML private ComboBox cmb_Sabor;
    @FXML private CheckBox chk_sabor;
    @FXML private CheckBox chk_relleno;
    @FXML private Button btn_guardar;

    @FXML private void crearCliente() throws IOException {
        Window owner = btn_CrearCliente.getScene().getWindow();
        abrir( owner ,"Datos_Cliente", "Datos Cliente");
    }



}