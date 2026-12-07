package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

public class ResultadoPrim {
    private int inicio;
    private ArrayList<Integer> orden = new ArrayList<>();
    private ArrayList<Artista> arbol = new ArrayList<>();
    private int peso;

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
