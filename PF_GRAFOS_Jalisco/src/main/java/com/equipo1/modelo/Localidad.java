/* 
 * 
 */
package com.equipo1.modelo;

/**
 *esta clase representa a una localidad del estado de jalixo
 * @author melis y julian
 */
public class Localidad {
    private int id;
    private String nombre;
    private int poblacion;
    private int x;
    private int yy;

    public Localidad(int id, String nombre, int poblacion, int x, int yy) {
        this.id = id;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.x = x;
        this.yy = yy;
    }

    public Localidad() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(int poblacion) {
        this.poblacion = poblacion;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getYy() {
        return yy;
    }

    public void setYy(int yy) {
        this.yy = yy;
    }

    @Override
    public String toString() {
        return id + ". " + nombre;
    }
}
