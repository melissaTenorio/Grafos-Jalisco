package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

public class ResultadoBFS {
    private int semilla;
    private ArrayList<Integer> orden = new ArrayList<>();
    private int[] nivel;
    private int[] padre;
    private ArrayList<Artista> arbol = new ArrayList<>();

    public ResultadoBFS(int n, int semilla) {
        this.semilla = semilla;
        this.nivel = new int[n];
        this.padre = new int[n];
    }

    public int nivelMaximo() {
        int max = 0;
        for (int x : nivel) max = Math.max(max, x);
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

    public int[] getNivel() {
        return nivel;
    }

    public void setNivel(int[] nivel) {
        this.nivel = nivel;
    }

    public int[] getPadre() {
        return padre;
    }

    public void setPadre(int[] padre) {
        this.padre = padre;
    }

    public ArrayList<Artista> getArbol() {
        return arbol;
    }

    public void setArbol(ArrayList<Artista> arbol) {
        this.arbol = arbol;
    }
}
