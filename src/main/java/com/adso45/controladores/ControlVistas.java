/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso45.controladores;

import com.adso45.vistas.FormularioPersona;
import com.adso45.vistas.MenuPrincipal;

/**
 *
 * @author Dario
 */
public class ControlVistas {
    private static MenuPrincipal elMenuPrincipal = new MenuPrincipal();
    private static FormularioPersona elFormularioPersona = new FormularioPersona();
    
    public static void mostrarMenuPrincipal(boolean estado) {
        elMenuPrincipal.setVisible(estado);
    }
    
    public static void mostrarFormularioPersona(boolean estado) {
        elFormularioPersona.setVisible(estado);
    }
    
    public static void limpiarFormularioPersona() {
        elFormularioPersona.limpiarFormulario();
    }
}
