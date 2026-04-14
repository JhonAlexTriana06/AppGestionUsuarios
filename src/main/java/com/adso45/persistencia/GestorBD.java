/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso45.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Dario
 */
public class GestorBD {
    private static final String JDBC_URL = 
            "jdbc:mariadb://localhost:3306/personas_db";
    private static final String USER = "root"; // Asegúrate de que sea un usuario válido en tu MariaDB
    private static final String PASSWORD = ""; // Tu contraseña
    
    public static Connection getConnection() throws SQLException {        
        return DriverManager.getConnection(JDBC_URL, 
                USER, 
                PASSWORD);
    }
}
