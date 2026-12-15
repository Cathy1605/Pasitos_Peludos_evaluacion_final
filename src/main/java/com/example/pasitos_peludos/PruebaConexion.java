package com.example.pasitos_peludos;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            System.out.println("Conexion exitosa a MySQL");
            System.out.println("Pasitos Peludos conectado");

        } catch (SQLException e) {

            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
        }
    }
}