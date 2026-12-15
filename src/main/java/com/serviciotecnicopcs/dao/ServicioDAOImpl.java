package com.serviciotecnicopcs.dao;

import com.serviciotecnicopcs.conexion.ConexionBD;
import com.serviciotecnicopcs.modelo.Equipo;
import com.serviciotecnicopcs.modelo.Notebook;
import com.serviciotecnicopcs.modelo.Ordenador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAOImpl implements ServicioDao {

    private static final int ID_TIPO_NOTEBOOK = 1;
    private static final int ID_TIPO_ORDENADOR = 2;

    @Override
    public void registrar(Equipo equipo) throws SQLException {
        String sql = """
            INSERT INTO servicios
            (fk_id_tipo, marca, almacenamiento_gb, meses_uso, costo_servicio, modelo, garantia_vigente, tiene_tarjeta_grafica)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(2, equipo.getMarca());
            ps.setInt(3, equipo.getAlmacenamientoGb());
            ps.setInt(4, equipo.getMesesUso());
            ps.setInt(5, equipo.getCostoServicio());

            if (equipo instanceof Notebook nb) {
                ps.setInt(1, ID_TIPO_NOTEBOOK);
                ps.setString(6, nb.getModelo());
                ps.setBoolean(7, nb.isGarantiaVigente());
                ps.setNull(8, Types.BOOLEAN);
            } else if (equipo instanceof Ordenador ord) {
                ps.setInt(1, ID_TIPO_ORDENADOR);
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BOOLEAN);
                ps.setBoolean(8, ord.isTieneTarjetaGrafica());
            }

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo registrar el servicio en la base de datos.");
            }

            try (ResultSet rsKeys = ps.getGeneratedKeys()) {
                if (rsKeys.next()) {
                    equipo.setId(rsKeys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el ID generado del servicio.");
                }
            }
        }
    }

    @Override
    public List<Equipo> listarTodos() throws SQLException {
        List<Equipo> lista = new ArrayList<>();
        String sql = """
            SELECT s.id_servicio, s.fk_id_tipo, s.marca, s.almacenamiento_gb, s.meses_uso,
                   s.modelo, s.garantia_vigente, s.tiene_tarjeta_grafica
            FROM servicios s
            INNER JOIN tipo_equipo t ON s.fk_id_tipo = t.id_tipo
            ORDER BY s.id_servicio DESC
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_servicio");
                int idTipo = rs.getInt("fk_id_tipo");
                String marca = rs.getString("marca");
                int almacenamiento = rs.getInt("almacenamiento_gb");
                int meses = rs.getInt("meses_uso");

                if (idTipo == ID_TIPO_NOTEBOOK) {
                    String modelo = rs.getString("modelo");
                    boolean garantia = rs.getBoolean("garantia_vigente");
                    lista.add(new Notebook(id, marca, almacenamiento, meses, modelo, garantia));
                } else if (idTipo == ID_TIPO_ORDENADOR) {
                    boolean tarjetaGrafica = rs.getBoolean("tiene_tarjeta_grafica");
                    lista.add(new Ordenador(id, marca, almacenamiento, meses, tarjetaGrafica));
                }
            }
        }
        return lista;
    }

    @Override
    public void actualizar(Equipo equipo) throws SQLException {
        String sql = """
            UPDATE servicios
            SET marca = ?, almacenamiento_gb = ?, meses_uso = ?, costo_servicio = ?,
                modelo = ?, garantia_vigente = ?, tiene_tarjeta_grafica = ?
            WHERE id_servicio = ?
            """;

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, equipo.getMarca());
            ps.setInt(2, equipo.getAlmacenamientoGb());
            ps.setInt(3, equipo.getMesesUso());
            ps.setInt(4, equipo.getCostoServicio());

            if (equipo instanceof Notebook nb) {
                ps.setString(5, nb.getModelo());
                ps.setBoolean(6, nb.isGarantiaVigente());
                ps.setNull(7, Types.BOOLEAN);
            } else if (equipo instanceof Ordenador ord) {
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.BOOLEAN);
                ps.setBoolean(7, ord.isTieneTarjetaGrafica());
            }

            ps.setInt(8, equipo.getId());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se encontró el servicio con ID " + equipo.getId() + " para actualizar.");
            }
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM servicios WHERE id_servicio = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new SQLException("No se pudo eliminar el servicio con ID: " + id);
            }
        }
    }
}
