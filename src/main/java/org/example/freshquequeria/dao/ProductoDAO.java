package org.example.freshquequeria.dao;

import org.example.freshquequeria.model.Producto;

import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {
    List<Producto> obtenerTodos() throws SQLException;

    void insertar(Producto producto) throws SQLException;

    void actualizar(Producto producto) throws SQLException ;

    boolean eliminar(int id) throws SQLException;

    int obtenerSiguienteId() throws SQLException;

    boolean existePedidoDuplicado(Producto p) throws SQLException;
}