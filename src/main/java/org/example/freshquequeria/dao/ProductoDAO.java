package org.example.freshquequeria.dao;

import org.example.freshquequeria.model.Cliente;
import org.example.freshquequeria.model.Producto;

import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {
    List<Producto> obtenerTodos() throws SQLException;

    void insertar(Producto producto) throws SQLException;

    void actualizar(Producto producto) throws SQLException ;

    void eliminar(int id) throws SQLException;

    Cliente buscarCliente(String rut) throws SQLException;
}