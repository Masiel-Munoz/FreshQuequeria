package org.example.freshquequeria.repository;

import org.example.freshquequeria.dao.ClienteDAO;
import org.example.freshquequeria.dao.ProductoDAO;

import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.model.Producto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PedidoRepository {

    private final ClienteDAO clienteDAO;
    private final ProductoDAO productoDAO;

    public PedidoRepository(ClienteDAO clienteDAO, ProductoDAO productoDAO) {
        this.clienteDAO = clienteDAO;
        this.productoDAO = productoDAO;
    }

    public List<Cliente> listarClientes() throws SQLException {//Devuelve todos los clientes para los ComboBox y las tablas.
        return clienteDAO.mostrar();
    }

    public void guardarCliente(Cliente cliente) throws SQLException {//Guarda o actualiza un cliente en la BD.
        clienteDAO.guardar(cliente);
    }

    public Optional<Cliente> buscarClientePorRut(String rut) throws SQLException {// Busca un cliente por su RUT filtrando la lista de clientes.
        return clienteDAO.mostrar().stream()
                .filter(c -> c.getRut().equalsIgnoreCase(rut.trim()))
                .findFirst();
    }

    public void registrarPedidoCompleto(Producto producto) throws SQLException {//Coordina dos DAOs para una operación.
        clienteDAO.guardar(producto.getCliente());//Guarda o actualiza el cliente del pedido usando el ClienteDAO.
        productoDAO.insertar(producto);//Inserta el producto usando ProductoDAO.
    }

    public List<Producto> listarPedidos() throws SQLException {//Devuelve los pedidos registrados para mostrarlos en la tabla.
        return productoDAO.obtenerTodos();
    }

    public List<Producto> listarPedidosPorTipo(String tipo) throws SQLException {//Filtra los pedidos por tipo para el ComboBox de filtro.
        if (tipo == null || tipo.equalsIgnoreCase("Todos")) {
            return productoDAO.obtenerTodos();
        }
        return productoDAO.obtenerTodos().stream()
                .filter(p -> p.getTipo().equalsIgnoreCase(tipo))
                .toList();
    }

    public void actualizarPedido(Producto producto) throws SQLException {//Actualiza un pedidido.
        clienteDAO.guardar(producto.getCliente());
        productoDAO.actualizar(producto);
    }

    public void eliminarPedido(int id) throws SQLException {//Elimina un pedido por su ID.
        productoDAO.eliminar(id);
    }

    public boolean eliminarCliente(String rut) throws SQLException { //Elimina un cliente por su RUT.
        return clienteDAO.eliminar(rut);
    }

    public int obtenerSiguienteId() throws SQLException {//Obtiene el código del próximo producto a crear.
        return productoDAO.obtenerSiguienteId();
    }
}