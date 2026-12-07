package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

/**
 * Almacena el resultado del algoritmo de Prim para el Árbol de Expansión Mínima (MST).
 *
 * @author melis y julian
 */
public class ResultadoPrim {
    //** Identificador de la localidad inicial.
    private int inicio;
    //** Orden en que las localidades fueron incorporadas al árbol.
    private ArrayList<Integer> orden = new ArrayList<>();
    //** Aristas seleccionadas que forman el MST.
    private ArrayList<Artista> arbol = new ArrayList<>();
    //** Suma total de kilómetros de las aristas del árbol.
    private int peso;
    
    /**
     * Inicializa el resultado del algoritmo de Prim.
     *
     * @param inicio identificador de la ciudad de partida
     */
    public ResultadoPrim(int inicio) {
        this.inicio = inicio;
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public ArrayList<Integer> getOrden() {
        return orden;
    }

    public void setOrden(ArrayList<Integer> orden) {
        this.orden = orden;
    }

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
}
