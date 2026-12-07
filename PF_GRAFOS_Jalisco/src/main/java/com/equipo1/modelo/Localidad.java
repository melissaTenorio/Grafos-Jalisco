/* 
 * 
 */
package com.equipo1.modelo;

/**
 * Representa una localidad (vértice) del estado de Jalisco dentro del grafo.
 * Almacena sus datos demográficos y coordenadas para la representación gráfica.
 * @author melis y julian
 */
public class Localidad {
    //** Identificador numérico único de la localidad (índice en la lista).
    private int id;
    //** Nombre oficial de la localidad.
    private String nombre;
    //** Numero de habitantes registrado.
    private int poblacion;
    //** Coordenada horizontal en el lienzo de dibujo.
    private int x;
    //** Coordenada vertical en el lienzo de dibujo.
    private int yy;

    /**
     * Construye una localidad con todos sus atributos.
     *
     * @param id        identificador único de la localidad
     * @param nombre    nombre de la localidad
     * @param poblacion cantidad de habitantes
     * @param x         posición X en el plano gráfico
     * @param yy        posición Y en el plano gráfico
     */
    public Localidad(int id, String nombre, int poblacion, int x, int yy) {
        this.id = id;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.x = x;
        this.yy = yy;
    }

    /**
     * Constructor por defecto.
     */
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

    /**
     * Devuelve la representación textual de la localidad para componentes visuales.
     *
     * @return cadena con formato "id. nombre"
     */
    @Override
    public String toString() {
        return id + ". " + nombre;
    }
}
