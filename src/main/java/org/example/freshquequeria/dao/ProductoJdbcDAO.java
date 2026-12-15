package org.example.freshquequeria.dao;

import org.example.freshquequeria.config.Conexion;
import org.example.freshquequeria.model.Producto;
import org.example.freshquequeria.model.Brownie;
import org.example.freshquequeria.model.Cupcake;
import org.example.freshquequeria.model.Queque;
import org.example.freshquequeria.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoJdbcDAO implements ProductoDAO {
    private final Conexion db;

    public ProductoJdbcDAO(Conexion db) {
        this.db = db;
    }

    @Override
    public List<Producto> obtenerTodos() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = """
                SELECT p.*, nombre_completo, c.telefono
                FROM producto p
                INNER JOIN cliente c ON p.cliente_rut = c.rut
                ORDER BY p.id DESC
                """;

        try (Connection c = db.abrir();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {
                Cliente cliente = new Cliente(
                        r.getString("cliente_rut"),
                        r.getString("nombre_completo"),
                        r.getString("telefono")
                );

                int id = r.getInt("id");
                String tipo = r.getString("tipo_producto");
                int unidades = r.getInt("unidades");
                boolean delivery = r.getInt("delivery") == 1;
                String ubicacion = r.getString("ubicacion");
                String fecha = r.getString("fecha");
                String hora = r.getString("hora");
                String estado = r.getString("estado");

                Producto producto = switch (tipo) {
                    case "Brownie" -> new Brownie(
                            id, cliente, unidades, delivery, ubicacion, fecha, hora, estado,
                            r.getInt("porcentaje_cacao"),
                            r.getString("textura_brownie")
                    );
                    case "Cupcake" -> new Cupcake(
                            id, cliente, unidades, delivery, ubicacion, fecha, hora, estado,
                            r.getString("sabor_cupcake"),
                            r.getString("relleno_cupcake"),
                            r.getInt("decorado_crema_cupcake") == 1
                    );
                    case "Queque" -> new Queque(
                            id, cliente, unidades, delivery, ubicacion, fecha, hora, estado,
                            r.getString("complemento_queque"), r.getString("Sabor_queque")
                    );
                    default -> throw new SQLException("Producto desconocido en BD: " + tipo);
                };

                productos.add(producto);
            }
        }
        return productos;
    }

    @Override
    public void insertar(Producto producto) throws SQLException {
        String sql = """
                INSERT INTO producto (
                cliente_rut, tipo_producto, unidades, delivery, ubicacion, fecha, hora, estado, valor,
                porcentaje_cacao, textura_brownie,
                sabor_cupcake, decorado_crema_cupcake, relleno_cupcake,
                complemento_queque,Sabor_queque)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection c = db.abrir();
             PreparedStatement p = c.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            cargar(p, producto);
            p.executeUpdate();

            try (ResultSet llaves = p.getGeneratedKeys()) {
                if (llaves.next()) {
                    producto.setId(llaves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Producto producto) throws SQLException {
        String sql = """
                UPDATE producto SET
                    cliente_rut = ?, tipo_producto = ?, unidades = ?, delivery = ?, ubicacion = ?, fecha = ?, hora = ?, estado = ?, valor = ?,
                    porcentaje_cacao = ?, textura_brownie = ?,
                    sabor_cupcake = ?, decorado_crema_cupcake = ?, relleno_cupcake = ?,
                    complemento_queque = ?, Sabor_queque = ?
                WHERE id = ?
                """;

        try (Connection c = db.abrir();
             PreparedStatement p = c.prepareStatement(sql)) {

            cargar(p, producto);
            p.setInt(17, producto.getId());
            p.executeUpdate();
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM producto WHERE id = ?";

        try (Connection c = db.abrir();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);
            int i = p.executeUpdate();
            return i > 0;
        }
    }

    private void cargar(PreparedStatement p, Producto producto) throws SQLException {
        p.setString(1, producto.getCliente().getRut());
        p.setString(2, producto.getTipo());
        p.setInt(3, producto.getUnidades());
        p.setInt(4, producto.isDelivery() ? 1 : 0);

        if (producto.getUbicacion() != null) {
            p.setString(5, producto.getUbicacion());
        } else {
            p.setNull(5, Types.VARCHAR);
        }

        p.setString(6, producto.getFecha());
        p.setString(7, producto.getHora());
        p.setString(8, producto.getEstado());
        p.setLong(9, producto.getValor());

        p.setNull(10, Types.INTEGER);//porcentaje_cacao
        p.setNull(11, Types.VARCHAR);//textura_brownie
        p.setNull(12, Types.VARCHAR);//sabor_cupcake
        p.setNull(13, Types.INTEGER);//decorado_crema_cupcake
        p.setNull(14, Types.VARCHAR);//relleno_cupcake
        p.setNull(15, Types.VARCHAR);//complemento_queque
        p.setNull(16, Types.VARCHAR);//sabor_queque

        if (producto instanceof Brownie bw) {
            p.setInt(10, bw.getPorcentajeCacao());
            p.setString(11, bw.getTexturaBrownie());

        } else if (producto instanceof Cupcake ck) {
            p.setString(12, ck.getSaborCupcake());
            p.setInt(13, ck.isDecoradoCremaCupcake() ? 1 : 0);
            if ("Ninguno".equalsIgnoreCase(ck.getRellenoCupcake())) {
                p.setNull(14, Types.VARCHAR);
            } else {
                p.setString(14, ck.getRellenoCupcake());
            }
        } else if (producto instanceof Queque qq) {
            if ("Ninguno".equalsIgnoreCase(qq.getComplementoQueque())) {
                p.setNull(15, Types.VARCHAR);
            } else {
                p.setString(15, qq.getComplementoQueque());
            }
            if (qq.getSaborQueque() == null || qq.getSaborQueque().equals("Ninguno")) {
                p.setNull(16, java.sql.Types.VARCHAR);
            } else {
                p.setString(16, qq.getSaborQueque().trim());
            };
        }
    }

    @Override
    public int obtenerSiguienteId() throws SQLException {
        String sql = "SELECT COALESCE(MAX(id), 0) + 1 FROM producto";
        try (Connection conn = db.abrir();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 1;
    }

    @Override
    public boolean existePedidoDuplicado(Producto p) throws SQLException {
        String sql = """
            SELECT COUNT(*) FROM producto
            WHERE cliente_rut = ?
              AND tipo_producto = ?
              AND fecha = ?
              AND hora = ?
              AND unidades = ?
            """;
        try (Connection c = db.abrir();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getCliente().getRut());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getFecha());
            ps.setString(4, p.getHora());
            ps.setInt(5, p.getUnidades());

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}