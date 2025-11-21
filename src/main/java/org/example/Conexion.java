package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url="jdbc:sqlite:Reserva.db";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(url);
    }

}
