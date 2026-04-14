/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.adso45.appgestionusuarios;

import com.adso45.controladores.ControlVistas;

/**
 *
 * @author Dario
 */
public class AppGestionUsuarios {

    public static void main(String[] args) {
        try {
            ControlVistas.mostrarMenuPrincipal(true);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
