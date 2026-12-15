package org.example.freshquequeria.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.dao.ClienteJdbcDAO;
import org.example.freshquequeria.dao.ProductoJdbcDAO;
import org.example.freshquequeria.model.*;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
    private ComboBox<Cliente> cmb_RutCliente;
    @FXML
    private VBox Vbx_Direccion;
    @FXML
    private TextField txf_Direccion;
    @FXML
    private Button btn_CrearCliente;
    @FXML
    private Spinner<Integer> spn_unidades;
    @FXML
    private VBox Vbx_DatosBrownie;
    @FXML
    private ComboBox<Integer> cmb_PorChoco;
    @FXML
    private ComboBox<String> cmb_Tipo;
    @FXML
    private VBox Vbx_DatosQueque;
    @FXML
    private ComboBox<String> cmb_SaborQueque;
    @FXML
    private ComboBox<String> cmb_Complemento;
    @FXML
    private VBox Vbx_DatosCupcake;
    @FXML
    private ComboBox<String> cmb_sabor;
    @FXML
    private CheckBox chk_relleno;
    @FXML
    private ComboBox<String> cmb_relleno;
    @FXML
    private CheckBox chk_decorado;
    @FXML
    private Label txt_mensaje;
    @FXML
    private ComboBox<String> cmb_estado;

    private Producto productoActual = null;
    private final Conexion db = new Conexion();
    private final ClienteJdbcDAO daOcliente = new ClienteJdbcDAO(db);
    private final ProductoJdbcDAO daOproducto = new ProductoJdbcDAO(db);

    @FXML
    private void crearCliente() throws IOException {
        Window owner = btn_CrearCliente.getScene().getWindow();
        abrir(owner, "Datos_Cliente", "Datos Cliente");
    }

    @FXML
    public void initialize() {
        txf_Codigo.setEditable(false);
        spn_unidades.setEditable(true);

        // Cargar opciones y valores por defecto
        cmb_TipoHorneado.getItems().addAll("Brownie", "Cupcake", "Queque");

        cmb_Tipo.getItems().addAll("Chewie", "Fudgy", "Cakey");
        cmb_Tipo.setValue("Chewie");

        cmb_PorChoco.getItems().addAll(50, 60, 70, 80);
        cmb_PorChoco.setValue(50);

        cmb_SaborQueque.getItems().addAll("Vainilla", "Chocolate", "Naranja", "Marmoleado");
        cmb_SaborQueque.setValue("Vainilla");

        cmb_Complemento.getItems().addAll("Ninguno", "Nueces", "Chips de chocolate", "Mostacilla");
        cmb_Complemento.setValue("Ninguno");

        cmb_sabor.getItems().addAll("Vainilla", "Chocolate");
        cmb_sabor.setValue("Vainilla");

        cmb_relleno.getItems().addAll("Manjar", "Crema pastelera", "Mermelada", "Nutella");
        cmb_relleno.setDisable(true);
        chk_relleno.selectedProperty().addListener((obs, ant, marcado) -> {
            cmb_relleno.setDisable(!marcado);
            if (!marcado) {
                cmb_relleno.setValue(null);
            } else if (cmb_relleno.getValue() == null) {
                cmb_relleno.setValue("Manjar");
            }
        });

        // Listener único cuando cambia el producto seleccionado
        cmb_TipoHorneado.valueProperty().addListener((observable, anterior, nuevo) -> {
            mostrarClase();
            actualizarCodigo();
            actualizarRangoUnidades();
        });

        chk_delivery.selectedProperty().addListener((observable, anterior, nuevo) -> mostrarDireccion());

        mostrarClase();
        mostrarDireccion();

        cmb_RutCliente.setConverter(new javafx.util.StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                return (cliente == null) ? "" : cliente.getRut();
            }

            @Override
            public Cliente fromString(String string) {
                return null;
            }
        });
        recargarClientes();

        if (productoActual == null) {
            cmb_TipoHorneado.setValue("Brownie");
        }

        txf_Codigo.setFocusTraversable(false);
        Platform.runLater(() -> cmb_RutCliente.requestFocus());

        cmb_estado.getItems().addAll("Pedido recibido", "En preparación", "Esperando retiro", "En camino", "Retirado", "Entregado");
        cmb_estado.setValue("Pedido recibido");

        // Al abrir la ventana por primera vez, carga las opciones según cómo parta chk_delivery
        actualizarOpcionesEstado();

// Cada vez que se marque o desmarque Delivery, actualiza la lista al instante
        chk_delivery.selectedProperty().addListener((obs, antes, ahora) -> {
            actualizarOpcionesEstado();

        });
    }

    private void actualizarCodigo() {
        String tipo = cmb_TipoHorneado.getValue();
        if (tipo == null) {
            txf_Codigo.clear();
            return;
        }

        String prefijo = switch (tipo) {
            case "Brownie" -> "BW";
            case "Cupcake" -> "CK";
            case "Queque"  -> "QQ";
            default        -> "";
        };

        try {
            int numero = (productoActual == null)
                    ? daOproducto.obtenerSiguienteId()
                    : productoActual.getId();
            txf_Codigo.setText(prefijo + "-" + numero);
        } catch (SQLException e) {
            txt_mensaje.setStyle("-fx-text-fill: #d32f2f;");
            txt_mensaje.setText("Error al generar el código: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void actualizarOpcionesEstado() {
        // 1. Guardamos qué estado estaba seleccionado antes de cambiar la lista
        String estadoAnterior = cmb_estado.getValue();
        boolean esDelivery = chk_delivery.isSelected();

        // 2. Cargamos solo las opciones permitidas según el check
        cmb_estado.getItems().clear();
        if (esDelivery) {
            cmb_estado.getItems().addAll(
                    "Pedido recibido",
                    "En preparación",
                    "En camino",
                    "Entregado"
            );
        } else {
            cmb_estado.getItems().addAll(
                    "Pedido recibido",
                    "En preparación",
                    "Esperando retiro",
                    "Retirado"
            );
        }

        // 3. Si el estado anterior sigue siendo válido en la nueva lista (ej. "En preparación"), lo mantenemos.
        //    Si no era válido (ej. estaba en "En camino" y quitaron delivery), vuelve seguro a "Pedido recibido".
        if (estadoAnterior != null && cmb_estado.getItems().contains(estadoAnterior)) {
            cmb_estado.setValue(estadoAnterior);
        } else {
            cmb_estado.setValue("Pedido recibido");
        }
    }

    private void actualizarRangoUnidades() {
        String tipo = cmb_TipoHorneado.getValue();
        if (tipo == null) return;

        int min = "Cupcake".equals(tipo) ? 6 : 1;
        int max = "Cupcake".equals(tipo) ? 48 : 50;

        SpinnerValueFactory.IntegerSpinnerValueFactory factory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(min, max, min);
        spn_unidades.setValueFactory(factory);
    }

    public void cargarDatos(Producto producto) {
        this.productoActual = producto;
        cmb_TipoHorneado.setValue(producto.getTipo());
        actualizarCodigo();

        chk_delivery.setSelected(producto.isDelivery());
        cmb_estado.setValue(producto.getEstado());
        txf_Direccion.setText(producto.isDelivery() ? producto.getUbicacion() : "");
        txf_HoraEntrega.setText(producto.getHora());

        if (producto.getFecha() != null && !producto.getFecha().isBlank()) {
            dt_FechaEntrega.setValue(LocalDate.parse(producto.getFecha(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }

        if (producto.getCliente() != null) {
            for (Cliente c : cmb_RutCliente.getItems()) {
                if (c.getRut().equals(producto.getCliente().getRut())) {
                    cmb_RutCliente.setValue(c);
                    break;
                }
            }
        }

        if (producto instanceof Brownie b) {
            cmb_PorChoco.setValue(b.getPorcentajeCacao());
            cmb_Tipo.setValue(b.getTexturaBrownie());
        } else if (producto instanceof Cupcake c) {
            cmb_sabor.setValue(c.getSaborCupcake());
            boolean tieneRelleno = c.getRellenoCupcake() != null && !c.getRellenoCupcake().equalsIgnoreCase("Ninguno");
            chk_relleno.setSelected(tieneRelleno);
            cmb_relleno.setValue(tieneRelleno ? c.getRellenoCupcake() : null);
            chk_decorado.setSelected(c.isDecoradoCremaCupcake());
        } else if (producto instanceof Queque q) {
            cmb_Complemento.setValue(q.getComplementoQueque());
            cmb_SaborQueque.setValue(q.getSaborQueque());
        }

        actualizarRangoUnidades();
        spn_unidades.getValueFactory().setValue(producto.getUnidades());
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

    @FXML
    private void recargarClientes() {
        try {
            Cliente anterior = cmb_RutCliente.getValue();
            cmb_RutCliente.setItems(FXCollections.observableArrayList(daOcliente.mostrar()));
            if (anterior != null) {
                for (Cliente c : cmb_RutCliente.getItems()) {
                    if (c.getRut().equals(anterior.getRut())) {
                        cmb_RutCliente.setValue(c);
                    }
                }
            }
        } catch (Exception e) {
            txt_mensaje.setText("Error al cargar clientes");
            e.printStackTrace();
        }
    }

    private void mostrarDireccion() {
        boolean delivery = chk_delivery.isSelected();
        Vbx_Direccion.setVisible(delivery);
        Vbx_Direccion.setManaged(delivery);
    }

    private Producto crearProducto() {
        txt_mensaje.setStyle("-fx-text-fill: #d32f2f;");

        if (cmb_TipoHorneado.getValue() == null) {
            txt_mensaje.setText("Seleccione el tipo de horneado.");
            return null;
        }

        if (txf_HoraEntrega.getText().isBlank() ||
                dt_FechaEntrega.getValue() == null ||
                cmb_RutCliente.getValue() == null) {
            txt_mensaje.setText("Complete fecha, hora y cliente.");
            return null;
        }

        boolean delivery = chk_delivery.isSelected();
        String ubicacion = delivery ? txf_Direccion.getText().trim() : "Retiro en tienda";

        if (delivery && txf_Direccion.getText().isBlank()) {
            txt_mensaje.setText("Si seleccionó delivery, complete la dirección.");
            return null;
        }

        int id = (productoActual == null) ? 0 : productoActual.getId();
        Cliente cliente = cmb_RutCliente.getValue();

        LocalDate fechaOrden = dt_FechaEntrega.getValue();
        LocalDate hoy = LocalDate.now();
        if (fechaOrden.isBefore(hoy.plusDays(2)) || fechaOrden.isAfter(hoy.plusDays(30))) {
            txt_mensaje.setText("La fecha debe ser entre 2 y 30 días desde hoy.");
            return null;
        }

        String fecha = fechaOrden.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String estado = cmb_estado.getValue();
        try {
            spn_unidades.commitValue();
        } catch (Exception e) {
            txt_mensaje.setText("Ingrese un número válido en unidades.");
            return null;
        }
        int unidades = spn_unidades.getValue();

        if (cmb_TipoHorneado.getValue().equals("Brownie")) {
            if (cmb_Tipo.getValue() == null || cmb_PorChoco.getValue() == null) {
                txt_mensaje.setText("Complete los campos de Brownie.");
                return null;
            }
            return new Brownie(
                    id,
                    cliente,
                    unidades,
                    delivery,
                    ubicacion,
                    fecha,
                    txf_HoraEntrega.getText().trim(),
                    estado,
                    cmb_PorChoco.getValue(),
                    cmb_Tipo.getValue()
            );
        }

        if (cmb_TipoHorneado.getValue().equals("Cupcake")) {
            if (cmb_sabor.getValue() == null) {
                txt_mensaje.setText("Seleccione el sabor del Cupcake.");
                return null;
            }
            if (chk_relleno.isSelected() && cmb_relleno.getValue() == null) {
                txt_mensaje.setText("Seleccione el tipo de relleno.");
                return null;
            }
            String relleno = chk_relleno.isSelected() ? cmb_relleno.getValue() : "Ninguno";
            return new Cupcake(
                    id,
                    cliente,
                    unidades,
                    delivery,
                    ubicacion,
                    fecha,
                    txf_HoraEntrega.getText().trim(),
                    estado,
                    cmb_sabor.getValue(),
                    relleno,
                    chk_decorado.isSelected()
            );
        }

        if (cmb_TipoHorneado.getValue().equals("Queque")) {
            if (cmb_Complemento.getValue() == null || cmb_SaborQueque.getValue() == null) {
                txt_mensaje.setText("Complete los campos de Queque.");
                return null;
            }
            String complemento = cmb_Complemento.getValue().equals("Ninguno") ? null : cmb_Complemento.getValue();
            return new Queque(
                    id,
                    cliente,
                    unidades,
                    delivery,
                    ubicacion,
                    fecha,
                    txf_HoraEntrega.getText().trim(),
                    estado,
                    complemento,
                    cmb_SaborQueque.getValue()
            );
        }

        return null;
    }

    @FXML
    private void Guardar() {
        try {
            Producto producto = crearProducto();
            if (producto == null) {
                return;
            }

            if (productoActual == null) {
                daOproducto.insertar(producto);
                txt_mensaje.setStyle("-fx-text-fill: #2e7d32;");
                txt_mensaje.setText("Pedido guardado con código " + producto.getCodigo() + ".");
                actualizarCodigo();
            } else {
                daOproducto.actualizar(producto);
                txt_mensaje.setStyle("-fx-text-fill: #2e7d32;");
                txt_mensaje.setText("Pedido " + producto.getCodigo() + " actualizado.");
            }
        } catch (IllegalArgumentException | SQLException e) {
            txt_mensaje.setStyle("-fx-text-fill: #d32f2f;");
            txt_mensaje.setText("Error al guardar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}