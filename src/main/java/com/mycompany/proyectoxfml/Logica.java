/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoxfml;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sala Sistemas
 */
public class Logica {
    
    private List<Asignatura> asignaturas;

    public Logica() {
        this.asignaturas = new ArrayList<>();
    }
    
    public void ManejadorEventosGuardarAsignatura(Asignatura asignatura)throws IllegalArgumentException{
        for(Asignatura a : asignaturas){
            if(a.getCodigo().equals(asignatura.getCodigo())){
                throw new IllegalArgumentException("No deben existir dos asignaturas con igual codigo");
            }
        }
        this.asignaturas.add(asignatura);
    }
    
    public Asignatura ManejadorEventosBuscarAsignatura(String codigo)throws IllegalArgumentException{
        for(Asignatura a : asignaturas){
            if(a.getCodigo().equals(codigo)){
                return a;
            }
        }
        throw new IllegalArgumentException("Asignatura no enconmtrada");
    }
    
    
    
    
    
}
