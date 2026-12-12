package org.example.freshquequeria.dao;

import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.model.Cliente;

import java.sql.Connection;
import java.util.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOcliente {
    private final Conexion db;

    public DAOcliente(Conexion db) {
        this.db = db;
    }

    public List<Cliente> Mostrar(){
        List<Cliente> Clientes = new ArrayList<>();
        try(Connection c = db.abrir();
            PreparedStatement p = ((java.sql.Connection) c).prepareStatement("SELECT * FROM cliente ORDER BY nombre_completo");
            ResultSet r=p.executeQuery()) {
            while (r.next()) Clientes.add(
                    new Cliente(
                            r.getString("rut"),
                            r.getString("nombre_completo"),
                            r.getString("telefono")
                    ));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Clientes;
    }

    public void guardar(Cliente x) {
        String sql=x.getRut() == null  ?
                "INSERT INTO cliente (rut,nombre_completo,telefono) VALUES (?,?,?)"
                :
                "UPDATE cliente SET nombre_completo=?,telefono=? WHERE rut=?";
        try(Connection c = db.abrir();
            PreparedStatement p = ((java.sql.Connection) c).prepareStatement(sql)) {
            p.setString(1,x.getRut().trim());
            p.setString(2,x.getNombreCompleto());
            p.setString(3,x.getTelefono());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void Eliminar(String rut) {
        try (Connection c = db.abrir();
        PreparedStatement p=c.prepareStatement("DELETE FROM cliente WHERE rut=?")) {
            p.setString(1,rut);
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos al eliminar",e);
        }
    }
}