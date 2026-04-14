/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso45.controladores;

import com.adso45.modelos.Persona;
import com.adso45.persistencia.PersonaBD;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Dario
 */
public class ControlPersonas {
    private static ArrayList<Persona> lasPersonas = new ArrayList<>();
    
    /*public ControlPersonas() {
        this.laPersona = new Persona();
    }*/
    
    public static void registrarPersona(int indTipoDocumento, 
            String tipoDocumento, 
            String identificacion, 
            String nombres, 
            String apellidos, 
            int indGenero, 
            String txtGenero, 
            Date fechaNacimiento) {
        Persona laNuevaPersona = new Persona(indTipoDocumento, 
            tipoDocumento, 
            identificacion, 
            nombres, 
            apellidos, 
            indGenero, 
            txtGenero, 
            fechaNacimiento);
        
        try {
            PersonaBD laPersonaBD = new PersonaBD();
            if(laPersonaBD.registrarPersona(laNuevaPersona)) {
                lasPersonas.add(laNuevaPersona);
                System.out.println("Persona registrada.");
            } else {
                System.out.println("Persona no registrada.");
            }
        }
        catch (Exception e) {
            System.out.println("Error de base de datos.");
        }                
    }
    
    public static String consultarLasPersonas() {
        //return laPersona.toString();
        String texto = "";
        for (int i=0; i<lasPersonas.size(); i++) {
            texto += texto + 
                    lasPersonas.get(i).toString() +
                    "\n";
        }
        return texto;
    }
    
    public static ArrayList<Persona> listarLasPersonas() {
        try {
            PersonaBD laPersonaBD = new PersonaBD();
            lasPersonas = laPersonaBD.consultarPersonas();
            consultarLasPersonas();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return lasPersonas;
    }
}
