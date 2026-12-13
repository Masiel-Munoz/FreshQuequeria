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
        String sqlCheck = "SELECT COUNT(*) FROM cliente WHERE rut = ?";
        String sqlUpdate = "UPDATE cliente SET nombre_completo = ?, telefono = ? WHERE rut = ?";
        String sqlInsert = "INSERT INTO cliente (rut, nombre_completo, telefono) VALUES (?, ?, ?)";

        try (Connection c = db.abrir()) {
            boolean existe = false;
            try (PreparedStatement pCheck = c.prepareStatement(sqlCheck)) {
                pCheck.setString(1, x.getRut());
                try (ResultSet r = pCheck.executeQuery()) {
                    if (r.next()) {
                        existe = r.getInt(1) > 0;
                    }
                }
            }

            if (existe) {
                try (PreparedStatement pUpd = c.prepareStatement(sqlUpdate)) {
                    pUpd.setString(1, x.getNombreCompleto());
                    pUpd.setString(2, x.getTelefono());
                    pUpd.setString(3, x.getRut());
                    pUpd.executeUpdate();
                }
            } else {
                try (PreparedStatement pIns = c.prepareStatement(sqlInsert)) {
                    pIns.setString(1, x.getRut());
                    pIns.setString(2, x.getNombreCompleto());
                    pIns.setString(3, x.getTelefono());
                    pIns.executeUpdate();
                }
            }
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