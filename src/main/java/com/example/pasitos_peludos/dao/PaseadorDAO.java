package com.example.pasitos_peludos.dao;

import com.example.pasitos_peludos.ConexionBD;
import com.example.pasitos_peludos.modelo.Paseador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaseadorDAO {

    // Registrar paseador
    public boolean insertar(Paseador paseador) {

        String sql = "INSERT INTO paseadores "
                + "(nombre, telefono, correo, disponible) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, paseador.getNombre());
            ps.setString(2, paseador.getTelefono());
            ps.setString(3, paseador.getCorreo());
            ps.setBoolean(4, paseador.isDisponible());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar paseador: "
                    + e.getMessage());
            return false;
        }
    }

    // Listar paseadores
    public List<Paseador> listar() {

        List<Paseador> lista = new ArrayList<>();

        String sql = "SELECT * FROM paseadores";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Paseador paseador = new Paseador();

                paseador.setIdPaseador(rs.getInt("id_paseador"));
                paseador.setNombre(rs.getString("nombre"));
                paseador.setTelefono(rs.getString("telefono"));
                paseador.setCorreo(rs.getString("correo"));
                paseador.setDisponible(rs.getBoolean("disponible"));

                lista.add(paseador);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar paseadores: "
                    + e.getMessage());
        }

        return lista;
    }

    // Actualizar paseador
    public boolean actualizar(Paseador paseador) {

        String sql = "UPDATE paseadores SET nombre = ?, "
                + "telefono = ?, correo = ?, disponible = ? "
                + "WHERE id_paseador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, paseador.getNombre());
            ps.setString(2, paseador.getTelefono());
            ps.setString(3, paseador.getCorreo());
            ps.setBoolean(4, paseador.isDisponible());
            ps.setInt(5, paseador.getIdPaseador());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar paseador: "
                    + e.getMessage());
            return false;
        }
    }

    // Eliminar paseador
    public boolean eliminar(int idPaseador) {

        String sql = "DELETE FROM paseadores WHERE id_paseador = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPaseador);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar paseador: "
                    + e.getMessage());
            return false;
        }
    }
}