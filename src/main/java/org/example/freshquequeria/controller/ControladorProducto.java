package org.example.freshquequeria.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ProductoJdbcDAO;
import org.example.freshquequeria.model.*;

import java.io.IOException;
import java.sql.SQLException;

import static org.example.freshquequeria.utilities.Ventana.abrir;

public class ControladorProducto {
    @FXML
    private TextField txf_Codigo;
    @FXML
    private ComboBox<String> cmb_TipoHorneado;
    @FXML
    private DatePicker dt_FechaEntrega;
    @FXML
    private CheckBox chk_delivery;
    @FXML
    private TextField txf_HoraEntrega;
    @FXML
    private TextField txf_RutCliente;
    @FXML
    private VBox Vbx_Direccion;
    @FXML
    private TextField txf_Direccion;
    @FXML
    private Button btn_CrearCliente;
    @FXML
    private HBox Vbx_DatosBrownie;
    @FXML
    private ComboBox <Integer> cmb_PorChoco;
    @FXML
    private ComboBox<String> cmb_Tipo;
    @FXML
    private HBox Vbx_DatosQueque;
    @FXML
    private TextField txf_Sabor;
    @FXML
    private ComboBox<String> cmb_Complemento;
    @FXML
    private HBox Vbx_DatosCupcake;
    @FXML
    private CheckBox chk_Sabor;
    @FXML
    private CheckBox chk_decorado;
    @FXML
    private CheckBox chk_relleno;
    @FXML
    private Button btn_guardar;
    @FXML
    private Label txt_mensaje;
    private String seleccion = null;
    private final Conexion db = new Conexion();
    private final ProductoJdbcDAO daOcliente = new ProductoJdbcDAO(db);

    @FXML
    private void crearCliente() throws IOException {
        Window owner = btn_CrearCliente.getScene().getWindow();
        abrir(owner, "Datos_Cliente", "Datos Cliente");
    }

    @FXML
    public void initialize() {
        cmb_TipoHorneado.getItems().addAll("Brownie", "Cupcake", "Queque");
        cmb_Tipo.getItems().addAll("Chewie", "Fudgy", "Cakey");
        cmb_PorChoco.getItems().addAll(50,60,70,80);
        cmb_Complemento.getItems().addAll("Mostacilla", "Chips de chocolate", "Nueces");
        cmb_TipoHorneado.valueProperty().addListener((observable, anterior, nuevo) -> mostrarClase());
        chk_delivery.selectedProperty().addListener((observable, anterior, nuevo) -> mostrarDireccion());
        mostrarClase();
        mostrarDireccion();
    }

    private void mostrarClase() {
        boolean brownie = "Brownie".equals(cmb_TipoHorneado.getValue());
        boolean cupcake = "Cupcake".equals(cmb_TipoHorneado.getValue());
        boolean queque = "Queque".equals(cmb_TipoHorneado.getValue());
        Vbx_DatosBrownie.setVisible(brownie);
        Vbx_DatosBrownie.setManaged(brownie);
        Vbx_DatosCupcake.setVisible(cupcake);
        Vbx_DatosCupcake.setManaged(cupcake);
        Vbx_DatosQueque.setVisible(queque);
        Vbx_DatosQueque.setManaged(queque);

    }

    private void mostrarDireccion() {
        boolean delivery = chk_delivery.isSelected();
        Vbx_Direccion.setVisible(delivery);
        Vbx_Direccion.setManaged(delivery);
    }

    private Producto crearProducto(){
        if (cmb_TipoHorneado.getValue()== null) {
            txt_mensaje.setText("Seleccione el tipo de horneado");
            return null;
        }

        if (txf_Codigo.getText().isBlank() ||
        txf_HoraEntrega.getText().isBlank() ||
        dt_FechaEntrega.getValue()==null ||
        txf_RutCliente.getText().isBlank()) {
            txt_mensaje.setText("Complete los campos comunes");
            return null;
        }

        boolean delivery = chk_delivery.isSelected();
        String ubicacion = delivery ? txf_Direccion.getText().trim() : "Retiro en tienda";

        if (chk_delivery.isSelected() && txf_Direccion.getText().isBlank()){
            txt_mensaje.setText("Si selecciono delivery, complete la direccion");
            return null;
        }

        int id;

        try {
            id = Integer.parseInt(txf_Codigo.getText().trim());
        } catch (NumberFormatException e){
            txt_mensaje.setText("ingrese solamente numeros enteros como ID");
            e.printStackTrace();
            return null;
        }

        Cliente cliente;
        try {
            cliente = daOcliente.buscarCliente(txf_RutCliente.getText().trim());
            if (cliente == null) {
                txt_mensaje.setText("No existe un cliente registrado con ese RUT");
                return null;
            }
        } catch (SQLException e) {
            txt_mensaje.setText("Error al buscar el cliente en la base de datos");
            e.printStackTrace();
            return null;
        }

        String fecha = dt_FechaEntrega.getValue().toString();
        int unidades = 1;
        String estado = "Pendiente";

        if (cmb_TipoHorneado.getValue().equals("Brownie")){
            if (cmb_Tipo.getValue()==null ||
                    cmb_PorChoco.getValue()==null){
                txt_mensaje.setText("complete los campos de brownie");
                return null;
                }

            try {
                return new Brownie(
                        id,
                        cliente,
                        unidades,
                        delivery,
                        ubicacion,
                        fecha,
                        txf_HoraEntrega.getText(),
                        estado,
                        cmb_PorChoco.getValue(),
                        cmb_Tipo.getValue()
                        );
            } catch (NumberFormatException e){
                txt_mensaje.setText("Error al crear :"+ e);
                e.printStackTrace();
                return null;
            }

        }

        if (cmb_TipoHorneado.getValue().equals("Cupcake")){
            String saborCupcake = chk_Sabor.isSelected() ? "Vainilla" : "Chocolate";
            String relleno = chk_relleno.isSelected() ? "Con relleno" : "Sin relleno";
            return new Cupcake(
                    id,
                    cliente,
                    unidades,
                    delivery,
                    ubicacion,
                    fecha,
                    txf_HoraEntrega.getText(),
                    estado,
                    saborCupcake,
                    relleno,
                    chk_decorado.isSelected()
                        );
        }
        if (cmb_TipoHorneado.getValue().equals("Queque")){
            if (cmb_Complemento.getValue()==null ||
                txf_Sabor.getText().trim().isEmpty()){
                    txt_mensaje.setText("complete los campos de Queque");
                    return null;
                }
            return new Queque(
                    id,
                    cliente,
                    unidades,
                    delivery,
                    ubicacion,
                    fecha,
                    txf_HoraEntrega.getText(),
                    estado,
                    cmb_Complemento.getValue(),
                    txf_Sabor.getText()
                        );
        }
        return null;
    }


    /*

        private Equipo crearEquipo() {
        if (tipo.getValue() == null) throw new IllegalArgumentException("Seleccione el tipo de equipo.");
        if (codigo.getText().isBlank()) throw new IllegalArgumentException("El código es obligatorio.");
        if (marca.getText().isBlank()) throw new IllegalArgumentException("La marca es obligatoria.");
        int valorAnio = leerEntero(anio, "El año");


        if (tipo.getValue().equals("Sonido")) {
            double valorPotencia;
            try {
            valorPotencia = Double.parseDouble(potencia.getText().trim().replace(',', '.'));
            }
            catch (NumberFormatException e) {
             throw new IllegalArgumentException("La potencia debe ser numérica.");
             }
            return new EquipoSonido(
            codigo.getText(),
            marca.getText(),
            valorAnio,
            valorPotencia,
            microfono.isSelected());
        }
        return new EquipoIluminacion(
        codigo.getText(),
        marca.getText(),
        valorAnio,
        leerEntero(focos, "La cantidad de focos"), controladorIncluido.isSelected());
    }

    @FXML private void agregar() {
    try {
        Equipo equipo = crearEquipo();
        for (Equipo existente : equipos) {
            if (existente.getCodigo().equalsIgnoreCase(equipo.getCodigo()))
                throw new IllegalArgumentException("El código ya está registrado.");
        }
        List<Equipo> nuevaLista = new ArrayList<>(equipos); nuevaLista.add(equipo);
        if (guardar(nuevaLista)) operacionExitosa("Equipo agregado correctamente.");
    } catch (IllegalArgumentException e) { mensaje.setText(e.getMessage()); }
}


    //CREAR CLIENTE
    @FXML private void Guardar(){
        String rut = txf_Rut.getText();
        String nombre_completo =  txf_Nombre.getText();
        String telefono = txf_Telefono.getText();

        if(rut.isEmpty() || nombre_completo.isEmpty() || telefono.isEmpty()){
            txt_mensaje.setText("Complete los datos");
            return;
        }
        try {
            Cliente cliente = new Cliente(rut, nombre_completo, telefono);
            daOcliente.guardar(cliente);
            txt_mensaje.setText("Cliente guardado");
        } catch (Exception e) {
            txt_mensaje.setText("Error al guardar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
     */

}




/*

    // La lista original almacena ambos tipos; la observable solo muestra el filtro.
    private final List<Equipo> equipos = new ArrayList<>();
    private final ObservableList<Equipo> visibles = FXCollections.observableArrayList();
    private final EquipoRepository repositorio = new EquipoRepository();
    private boolean archivoValido = true;

    private void mostrarCampos() {
        boolean sonido = "Sonido".equals(tipo.getValue());
        boolean iluminacion = "Iluminación".equals(tipo.getValue());
        datosSonido.setVisible(sonido); datosSonido.setManaged(sonido);
        datosIluminacion.setVisible(iluminacion); datosIluminacion.setManaged(iluminacion);
    }

    private void cargarFormulario(Equipo equipo) {
        tipo.setValue(equipo.getTipo());
        codigo.setText(equipo.getCodigo()); codigo.setDisable(true);
        marca.setText(equipo.getMarca()); anio.setText(String.valueOf(equipo.getAnio()));
        potencia.clear(); focos.clear(); microfono.setSelected(false); controladorIncluido.setSelected(false);
        if (equipo instanceof EquipoSonido sonido) {
            potencia.setText(String.valueOf(sonido.getPotencia())); microfono.setSelected(sonido.isMicrofono());
        } else if (equipo instanceof EquipoIluminacion iluminacion) {
            focos.setText(String.valueOf(iluminacion.getFocos())); controladorIncluido.setSelected(iluminacion.isControladorIncluido());
        }
    }


    private int leerEntero(TextField campo, String nombre) {
        try { return Integer.parseInt(campo.getText().trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(nombre + " debe ser un número entero."); }
    }


    private Equipo crearEquipo() {
        if (tipo.getValue() == null) throw new IllegalArgumentException("Seleccione el tipo de equipo.");
        if (codigo.getText().isBlank()) throw new IllegalArgumentException("El código es obligatorio.");
        if (marca.getText().isBlank()) throw new IllegalArgumentException("La marca es obligatoria.");
        int valorAnio = leerEntero(anio, "El año");
        if (tipo.getValue().equals("Sonido")) {
            double valorPotencia;
            try { valorPotencia = Double.parseDouble(potencia.getText().trim().replace(',', '.')); }
            catch (NumberFormatException e) { throw new IllegalArgumentException("La potencia debe ser numérica."); }
            return new EquipoSonido(codigo.getText(), marca.getText(), valorAnio, valorPotencia, microfono.isSelected());
        }
        return new EquipoIluminacion(codigo.getText(), marca.getText(), valorAnio,
                leerEntero(focos, "La cantidad de focos"), controladorIncluido.isSelected());
    }

private boolean guardar(List<Equipo> nuevaLista) {
    if (!archivoValido) { mensaje.setText("Guardado bloqueado: respalde o corrija equipos.json y reinicie."); return false; }
    try {
        repositorio.guardar(nuevaLista);
        equipos.clear(); equipos.addAll(nuevaLista);
        return true;
    } catch (IOException e) {
        mensaje.setText("No se guardaron los cambios: " + e.getMessage()); return false;
    }
}


@FXML private void agregar() {
    try {
        if (tabla.getSelectionModel().getSelectedItem() != null)
            throw new IllegalArgumentException("Limpie el formulario antes de agregar otro equipo.");
        Equipo equipo = crearEquipo();
        for (Equipo existente : equipos) {
            if (existente.getCodigo().equalsIgnoreCase(equipo.getCodigo()))
                throw new IllegalArgumentException("El código ya está registrado.");
        }
        List<Equipo> nuevaLista = new ArrayList<>(equipos); nuevaLista.add(equipo);
        if (guardar(nuevaLista)) operacionExitosa("Equipo agregado correctamente.");
    } catch (IllegalArgumentException e) { mensaje.setText(e.getMessage()); }
}



    public void CargarDatos(Cliente cliente){
        seleccion = cliente.getRut();
        txf_Rut.setText(cliente.getRut() != null ? cliente.getRut() : "");
        txf_Rut.setDisable(true);
        txf_Nombre.setText(cliente.getNombreCompleto() != null ? cliente.getNombreCompleto() : "");
        txf_Telefono.setText(cliente.getTelefono() != null ? cliente.getTelefono() : "");
    }
 */