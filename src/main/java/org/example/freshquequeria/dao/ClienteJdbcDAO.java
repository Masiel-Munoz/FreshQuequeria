package org.example.freshquequeria.dao;

import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteJdbcDAO {
    private final Conexion db;

    public ClienteJdbcDAO(Conexion db) {
        this.db = db;
    }

    public List<Cliente> mostrar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono FROM cliente ORDER BY nombre_completo";

        try (Connection c = db.abrir(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {

            while (r.next()) {
                clientes.add(new Cliente(
                        r.getString("rut"),
                        r.getString("nombre_completo"),
                        r.getString("telefono")));
            }
        }
        return clientes;
    }

    public void guardar(Cliente x) throws SQLException {
        String sql = """
                INSERT INTO cliente (rut, nombre_completo, telefono)
                VALUES (?, ?, ?)
                ON CONFLICT(rut) DO UPDATE SET
                nombre_completo = excluded.nombre_completo,
                telefono = excluded.telefono
                """;

        try (Connection c = db.abrir(); PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, x.getRut());
            p.setString(2, x.getNombreCompleto());
            p.setString(3, x.getTelefono());
            p.executeUpdate();
        }
    }

    public boolean eliminar(String rut) throws SQLException {
        String sql = "DELETE FROM cliente WHERE rut = ?";

        try (Connection c = db.abrir();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, rut.trim().toUpperCase());//Se limpia ya que es un String externo, no un new Cliente.
            return p.executeUpdate() > 0;
        }
    }
}