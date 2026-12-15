
package com.example.pasitos_peludos.dao;

import com.example.pasitos_peludos.ConexionBD;
import com.example.pasitos_peludos.modelo.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    // Registrar mascota
    public boolean registrar(Mascota mascota) {

        String sql = "INSERT INTO mascotas "
                + "(nombre, raza, edad, tamano, id_cliente) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getRaza());
            ps.setInt(3, mascota.getEdad());
            ps.setString(4, mascota.getTamano());
            ps.setInt(5, mascota.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar mascota: "
                    + e.getMessage());
            return false;
        }
    }

    // Listar mascotas
    public List<Mascota> listar() {

        List<Mascota> mascotas = new ArrayList<>();

        String sql = "SELECT * FROM mascotas";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mascota mascota = new Mascota();

                mascota.setIdMascota(rs.getInt("id_mascota"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setRaza(rs.getString("raza"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setTamano(rs.getString("tamano"));
                mascota.setIdCliente(rs.getInt("id_cliente"));

                mascotas.add(mascota);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar mascotas: "
                    + e.getMessage());
        }

        return mascotas;
    }

    // Actualizar mascota
    public boolean actualizar(Mascota mascota) {

        String sql = "UPDATE mascotas SET nombre = ?, "
                + "raza = ?, edad = ?, tamano = ?, "
                + "id_cliente = ? WHERE id_mascota = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getRaza());
            ps.setInt(3, mascota.getEdad());
            ps.setString(4, mascota.getTamano());
            ps.setInt(5, mascota.getIdCliente());
            ps.setInt(6, mascota.getIdMascota());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar mascota: "
                    + e.getMessage());
            return false;
        }
    }

    // Eliminar mascota
    public boolean eliminar(int idMascota) {

        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idMascota);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota: "
                    + e.getMessage());
            return false;
        }
    }
}
