/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso45.persistencia;

import com.adso45.modelos.Persona;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;

/**
 *
 * @author Dario
 */
public class PersonaBD {
    private Connection laConexion;
    
    public PersonaBD () {
        try {
            this.laConexion = GestorBD.getConnection();
        }
        catch (SQLException e) {
            System.out.println("Sin conexion a BD. "+
                    e.getMessage());
        }
    }
    
    public boolean registrarPersona(Persona laPersona) {
        String sql = "INSERT INTO personas (" + 
                "indTipoDocumento," +
                "tipoDocumento," +
                "identificacion," +
                "nombres," +
                "apellidos," +
                "indGenero," +
                "txtGenero," +
                "fechaNacimiento) " + 
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = 
                    laConexion.prepareStatement(sql);
            
            pstmt.setInt(1, laPersona.getIndTipoDocumento());
            pstmt.setString(2, laPersona.getTipoDocumento());
            pstmt.setString(3, laPersona.getIdentificacion());
            pstmt.setString(4, laPersona.getNombres());
            pstmt.setString(5, laPersona.getApellidos());
            pstmt.setInt(6, laPersona.getIndGenero());
            pstmt.setString(7, laPersona.getTxtGenero());            
            pstmt.setDate(8, new java.sql.Date(
                    laPersona.getFechaNacimiento().getTime()));
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar la persona: " +
                    e.getMessage());
            // En una aplicación real, podrías registrar esto o mostrar un error más amigable.
            return false;
        }
    }      
    // Agregar: import java.util.ArrayList;
    public ArrayList<Persona> consultarPersonas() {
        ArrayList<Persona> lasPersonas = new ArrayList();
        String sql = "SELECT * FROM personas";
        try {
            PreparedStatement pstmt = 
                    laConexion.prepareStatement(sql);
            // Agregar: import java.sql.ResultSet;
            ResultSet resultadoConsulta = pstmt.executeQuery();
            while(resultadoConsulta.next()) {
                Persona laNuevaPersona = new Persona();
                laNuevaPersona.setIndTipoDocumento(
                        resultadoConsulta.getInt("indTipoDocumento"));
                laNuevaPersona.setTipoDocumento(
                        resultadoConsulta.getString("tipoDocumento"));
                laNuevaPersona.setIdentificacion(
                        resultadoConsulta.getString("identificacion"));
                laNuevaPersona.setNombres(
                        resultadoConsulta.getString("nombres"));
                laNuevaPersona.setApellidos(
                        resultadoConsulta.getString("apellidos"));
                laNuevaPersona.setIndGenero(
                        resultadoConsulta.getInt("indGenero"));
                laNuevaPersona.setTxtGenero(
                        resultadoConsulta.getString("txtGenero"));
                java.util.Date fechaNacimiento = new java.util.Date(
                        resultadoConsulta.getDate("fechaNacimiento")
                                .getTime());
                laNuevaPersona.setFechaNacimiento(fechaNacimiento);
                lasPersonas.add(laNuevaPersona);
                System.out.println(lasPersonas.toString());
            }
            
        }
        catch (SQLException e) {
            System.err.println("Error al leer la tabla:" +
                e.getMessage());
        }
        return lasPersonas;
    }
}
