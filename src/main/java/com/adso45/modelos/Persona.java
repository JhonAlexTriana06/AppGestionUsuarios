/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso45.modelos;

import java.util.Date;

/**
 *
 * @author Dario
 */
public class Persona {
    private int indTipoDocumento;
    private String tipoDocumento;
    private String identificacion;
    private String nombres;
    private String apellidos;    
    private int indGenero;
    private String txtGenero;
    private Date fechaNacimiento;
    
    public Persona(){
    }

    public Persona(int indTipoDocumento, 
            String tipoDocumento, 
            String identificacion, 
            String nombres, 
            String apellidos, 
            int indGenero, 
            String txtGenero, 
            Date fechaNacimiento) {
        this.indTipoDocumento = indTipoDocumento;
        this.tipoDocumento = tipoDocumento;
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.indGenero = indGenero;
        this.txtGenero = txtGenero;
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Persona{" + "indTipoDocumento=" + indTipoDocumento + 
                ", tipoDocumento=" + tipoDocumento + 
                ", identificacion=" + identificacion + 
                ", nombres=" + nombres + ", apellidos=" + apellidos + 
                ", indGenero=" + indGenero + ", txtGenero=" + txtGenero + 
                ", fechaNacimiento=" + this.mostrarFecha(fechaNacimiento) + '}';
    }
    
    private String mostrarFecha(Date fecha){
        return fecha.toLocaleString();
    }

 
    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getIndGenero() {
        return indGenero;
    }

    public void setIndGenero(int indGenero) {
        this.indGenero = indGenero;
    }

    public String getTxtGenero() {
        return txtGenero;
    }

    public void setTxtGenero(String txtGenero) {
        this.txtGenero = txtGenero;
    }

    public int getIndTipoDocumento() {
        return indTipoDocumento;
    }

    public void setIndTipoDocumento(int indTipoDocumento) {
        this.indTipoDocumento = indTipoDocumento;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
}
