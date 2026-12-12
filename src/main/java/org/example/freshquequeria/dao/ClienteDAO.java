package org.example.freshquequeria.dao;

import org.example.freshquequeria.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> mostrar() throws SQLException;

    void guardar(Cliente x) throws SQLException;

    boolean eliminar(String rut) throws SQLException;
}