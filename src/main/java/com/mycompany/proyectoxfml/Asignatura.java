/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoxfml;

/**
 *
 * @author Sala Sistemas
 */
public class Asignatura {
    
    private String codigo;
    private String nombre;
    private byte creditos;
    private byte intensidad;

    public Asignatura(String codigo, String nombre, byte creditos, byte intensidad) throws IllegalArgumentException{
        
        if(codigo == null || codigo.isEmpty()){
            throw new IllegalArgumentException("Se debe especificar el codigo de la asignatura");
        }
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("Se debe especificar el nombre de la asignatura");
        }
        if(creditos < 0){
            throw new IllegalArgumentException("Se debe especificar el numero de creditos");
        }
        if(intensidad < 0){
            throw new IllegalArgumentException("Se debe especificar la intensidad horaria de la asignatura");
        }
        if(!(codigo.length() == 7)){
            throw new IllegalArgumentException("El codigo debe ser de 7 caracteres");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.intensidad = intensidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public byte getCreditos() {
        return creditos;
    }

    public byte getIntensidad() {
        return intensidad;
    }
    
    
    
}
