package org.example.freshquequeria.dao;

import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JbdcDAOproducto implements DAOproducto {
    private final Conexion db;

    public JbdcDAOproducto(Conexion db) {
        this.db = db;
    }

    @Override
    public List<Producto> obtenerTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT id,cliente_rut,tipo_producto,unidades,delivery,ubicacion,fecha,hora,estado,valor, " +
                "porcentaje_cacao,textura_brownie,sabor_cupcake,decorado_crema_cupcake,relleno_cupcake,sabor_queque,complemento_queque" +
                "FROM producto";

        try (Connection c = db.abrir();
             PreparedStatement p=c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) productos.add(new Producto(r.getInt("id"), r.getString("cliente_rut"),
                    r.getString("tipo_producto"), r.getInt("unidades"), r.getInt("delivery"),
                    r.getString("ubicacion"), r.getString("fecha"), r.getString("hora"),
                    r.getString("estado"), r.getDouble("valor"), r.getInt("porcentaje_cacao"),
                    r.getString("textura_brownie"), r.getString("sabor_cupcake"), r.getInt("decorado_crema_cupcake"),
                    r.getString("relleno_cupcake"), r.getString("sabor_queque"), r.getString("complemento_queque")) {

                @Override
                public String getTipo() {
                    return "";
                }

                @Override
                double calcularCostoInspeccion() {
                    return 0;
                }
            });
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
        return List.of();
    }



}
/* CODIGO DE RedSegura_SQLite, USADO DE REFERENCIA
    public void insertar(Inspeccion inspeccion) throws PersistenciaException{
        String sql = "INSERT INTO inspeccion (id_tipo, ubicacion, prioridad, puntos_revision, " +
                "responsable, circuito_energizado, programada, superficie_m2) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 1. Llenar parámetros comunes (del 2 al 4; el 1 se define según el tipo)
            ps.setString(2, inspeccion.getUbicacion());
            ps.setString(3, inspeccion.getPrioridad());
            ps.setInt(4, inspeccion.getPuntosRevision());

            // 2. Diferenciar el subtipo con instanceof
            if (inspeccion instanceof Electrica e) {
                ps.setInt(1, 1);
                ps.setString(5, e.getResponsable());
                ps.setInt(6, e.isCircuitoEnergizado() ? 1 : 0);
                ps.setInt(7, e.isProgramada() ? 1 : 0);
                ps.setNull(8, Types.DOUBLE);

            } else if (inspeccion instanceof Termografica t) {
                ps.setInt(1, 2);
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.INTEGER);
                ps.setDouble(8, t.getSuperficieM2());
            }

            // 3. Ejecutar la inserción
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar la inspección", e);
        }
    }

    public void actualizar(Inspeccion inspeccion) throws PersistenciaException{
        String sql = "UPDATE inspeccion " +
                "SET ubicacion = ?, prioridad = ?, puntos_revision = ?, " +
                "responsable = ?, circuito_energizado = ?, programada = ?, superficie_m2 = ? " +
                "WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 1. Llenar parámetros comunes (del 1 al 3)
            ps.setString(1, inspeccion.getUbicacion());
            ps.setString(2, inspeccion.getPrioridad());
            ps.setInt(3, inspeccion.getPuntosRevision());

            // 2. Llenar parámetros específicos según el subtipo (del 4 al 7)
            if (inspeccion instanceof Electrica e) {
                ps.setString(4, e.getResponsable());
                ps.setInt(5, e.isCircuitoEnergizado() ? 1 : 0);
                ps.setInt(6, e.isProgramada() ? 1 : 0);
                ps.setNull(7, Types.DOUBLE);

            } else if (inspeccion instanceof Termografica t) {
                ps.setNull(4, Types.VARCHAR);
                ps.setNull(5, Types.INTEGER);
                ps.setNull(6, Types.INTEGER);
                ps.setDouble(7, t.getSuperficieM2());
            }

            // 3. Asignar el ID en la cláusula WHERE (parámetro 8)
            ps.setInt(8, inspeccion.getId());

            // 4. Ejecutar y validar que se haya actualizado el registro
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se encontró la inspección con ID " + inspeccion.getId() + " para actualizar.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar la inspección", e);
        }
    }

    public void eliminar(int id) throws PersistenciaException{
        String sql = "DELETE FROM inspeccion WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 1. Asignar el ID a eliminar
            ps.setInt(1, id);

            // 2. Ejecutar y capturar filas afectadas
            int filasAfectadas = ps.executeUpdate();

            // 3. Validar que el registro existía
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se pudo eliminar: el registro con ID " + id + " ya no existe.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la inspección", e);
        }
    }
}

 */