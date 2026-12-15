
package com.example.pasitos_peludos.dao;

import com.example.pasitos_peludos.ConexionBD;
import com.example.pasitos_peludos.modelo.Paseo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaseoDAO {

    // Registrar paseo
    public boolean insertar(Paseo paseo) {

        String sql = "INSERT INTO paseos "
                + "(id_mascota, id_paseador, fecha_hora, "
                + "duracion, tipo_paseo, descuento, precio, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, paseo.getIdMascota());
            ps.setInt(2, paseo.getIdPaseador());
            ps.setTimestamp(3, Timestamp.valueOf(paseo.getFechaHora()));
            ps.setInt(4, paseo.getDuracion());
            ps.setString(5, paseo.getTipoPaseo());
            ps.setBoolean(6, paseo.isDescuento());
            ps.setBigDecimal(7, paseo.getPrecio());
            ps.setString(8, paseo.getEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar paseo: "
                    + e.getMessage());
            return false;
        }
    }

    // Listar paseos
    public List<Paseo> listar() {

        List<Paseo> lista = new ArrayList<>();

        String sql = "SELECT * FROM paseos";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Paseo paseo = new Paseo();

                paseo.setIdPaseo(rs.getInt("id_paseo"));
                paseo.setIdMascota(rs.getInt("id_mascota"));
                paseo.setIdPaseador(rs.getInt("id_paseador"));

                paseo.setFechaHora(
                        rs.getTimestamp("fecha_hora").toLocalDateTime());

                paseo.setDuracion(rs.getInt("duracion"));
                paseo.setTipoPaseo(rs.getString("tipo_paseo"));
                paseo.setDescuento(rs.getBoolean("descuento"));
                paseo.setPrecio(rs.getBigDecimal("precio"));
                paseo.setEstado(rs.getString("estado"));

                lista.add(paseo);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar paseos: "
                    + e.getMessage());
        }

        return lista;
    }

    // Actualizar paseo
    public boolean actualizar(Paseo paseo) {

        String sql = "UPDATE paseos SET id_mascota = ?, "
                + "id_paseador = ?, fecha_hora = ?, "
                + "duracion = ?, tipo_paseo = ?, descuento = ?, "
                + "precio = ?, estado = ? "
                + "WHERE id_paseo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, paseo.getIdMascota());
            ps.setInt(2, paseo.getIdPaseador());
            ps.setTimestamp(3, Timestamp.valueOf(paseo.getFechaHora()));
            ps.setInt(4, paseo.getDuracion());
            ps.setString(5, paseo.getTipoPaseo());
            ps.setBoolean(6, paseo.isDescuento());
            ps.setBigDecimal(7, paseo.getPrecio());
            ps.setString(8, paseo.getEstado());
            ps.setInt(9, paseo.getIdPaseo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar paseo: "
                    + e.getMessage());
            return false;
        }
    }

    // Eliminar paseo
    public boolean eliminar(int idPaseo) {

        String sql = "DELETE FROM paseos WHERE id_paseo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPaseo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar paseo: "
                    + e.getMessage());
            return false;
        }
    }
}
