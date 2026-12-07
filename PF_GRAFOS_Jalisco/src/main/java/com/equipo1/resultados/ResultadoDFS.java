/* 
 * 
 */
package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

/**
 * Encapsula los resultados generados por el recorrido en profundidad (DFS):
 * orden de descubrimiento, arreglo de predecesores, profundidad alcanzada y aristas del árbol.
 *
 * @author julian
 */
public class ResultadoDFS {
    /** Identificador de la localidad semilla donde inició el recorrido. */
    private int semilla;
    /** Lista de identificadores de localidades en orden de descubrimiento. */
    private ArrayList<Integer> orden = new ArrayList<>();
    /** Arreglo donde padre[v] indica desde qué localidad se descubrió v (-1 si es semilla o no visitado). */
    private int[] padre;
    /** Arreglo con la profundidad de cada nodo en el árbol DFS. */
    private int[] profundidad;
    /** Lista de aristas que conforman el árbol de expansión generado por DFS. */
    private ArrayList<Artista> arbol = new ArrayList<>();

    /**
     * Inicializa las estructuras de almacenamiento para el recorrido DFS.
     *
     * @param n       número total de localidades en el grafo
     * @param semilla identificador de la localidad de inicio
     */
    public ResultadoDFS(int n, int semilla) {
        this.semilla = semilla;
        this.padre = new int[n];
        this.profundidad = new int[n];
    }

    /**
     * Calcula la profundidad máxima alcanzada durante la exploración DFS.
     *
     * @return valor máximo de profundidad registrado
     */
    public int profundidadMaxima() {
        int max = 0;
        for (int p : profundidad) {
            max = Math.max(max, p);
        }
        return max;
    }

    public int getSemilla() {
        return semilla;
    }

    public void setSemilla(int semilla) {
        this.semilla = semilla;
    }

    public ArrayList<Integer> getOrden() {
        return orden;
    }

    public void setOrden(ArrayList<Integer> orden) {
        this.orden = orden;
    }

    public int[] getPadre() {
        return padre;
    }

    public void setPadre(int[] padre) {
        this.padre = padre;
    }

    public int[] getProfundidad() {
        return profundidad;
    }

    public void setProfundidad(int[] profundidad) {
        this.profundidad = profundidad;
    }

    public ArrayList<Artista> getArbol() {
        return arbol;
    }

    public void setArbol(ArrayList<Artista> arbol) {
        this.arbol = arbol;
    }
}
