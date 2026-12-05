package com.mycompany.pf_grafos_jalisco;

import java.util.ArrayList;

public class ResultadoBFS {
    int semilla;
    ArrayList<Integer> orden = new ArrayList<>();
    int[] nivel;
    int[] padre;
    ArrayList<Artista> arbol = new ArrayList<>();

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
}
