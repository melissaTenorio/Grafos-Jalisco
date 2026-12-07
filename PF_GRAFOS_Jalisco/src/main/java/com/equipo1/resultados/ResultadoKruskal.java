package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

/**
 * Almacena el resultado del algoritmo de Kruskal para el Árbol de Expansión Mínima (MST):
 * aristas seleccionadas en orden creciente de peso, peso acumulado y aristas descartadas por ciclo.
 *
 * @author julian
 */
public class ResultadoKruskal {
    //** Lista de aristas seleccionadas que conforman el MST.
    private ArrayList<Artista> arbol = new ArrayList<>();
    //** Suma total de kilómetros de las aristas del árbol resultante.
    private int peso;
    //** Cantidad de aristas evaluadas que fueron descartadas por formar un ciclo.
    private int aristasDescartadas;

    /**
     * Construye un contenedor vacío para los resultados del algoritmo de Kruskal.
     */
    public ResultadoKruskal() {}

    public ArrayList<Artista> getArbol() {
        return arbol;
    }

    public void setArbol(ArrayList<Artista> arbol) {
        this.arbol = arbol;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getAristasDescartadas() {
        return aristasDescartadas;
    }

    public void setAristasDescartadas(int aristasDescartadas) {
        this.aristasDescartadas = aristasDescartadas;
    }
}
