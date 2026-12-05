/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pf_grafos_jalisco;

/**
 *esta clase representa a una localidad del estado de jalixo
 * @author melis
 */
public class Localidad {
    int id;
    String nombre;
    int poblacion;
    int x;
    int yy;

    public Localidad(int id, String nombre, int poblacion, int x, int yy) {
        this.id = id;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.x = x;
        this.yy = yy;
    }

    public Localidad() {
    }

    @Override
    public String toString() {
        return id + ". " + nombre;
    }
    
    
    
}
