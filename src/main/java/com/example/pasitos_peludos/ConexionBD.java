package com.example.pasitos_peludos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL =
            "jdbc:mysql://localhost:3014/pasitos_peludos";

    private static final String USER = "pasitos_user";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                URL, USER, System.getenv("MYSQL_PASSWORD")
        );
    }
}
