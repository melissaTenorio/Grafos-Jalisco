package com.mycompany.pf_grafos_jalisco;

import java.util.ArrayList;

public class ResultadoPrim {
    int inicio;
    ArrayList<Integer> orden = new ArrayList<>();
    ArrayList<Artista> arbol = new ArrayList<>();
    int peso;

    public ResultadoPrim(int inicio) {
        this.inicio = inicio;
    }
}
