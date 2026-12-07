package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

/**
 * Encapsula los resultados obtenidos tras ejecutar el recorrido en anchura (BFS).
 *
 * @author melis y julian
 */
public class ResultadoBFS {
    //** Identificador de la ciudad semilla.
    private int semilla;
    //** Secuencia de identificadores de localidades en el orden en que fueron visitadas.
    private ArrayList<Integer> orden = new ArrayList<>();
    //** Nivel o distancia en saltos desde la semilla para cada localidad.
    private int[] nivel;
    //** Predecesor inmediato de cada localidad en el árbol BFS.
    private int[] padre;
    //** Conjunto de aristas que conforman el árbol de expansión BFS.
    private ArrayList<Artista> arbol = new ArrayList<>();

    /**
     * Construye un contenedor de resultados BFS para un grafo de tamaño {@code n}.
     *
     * @param n       cantidad total de vértices
     * @param semilla vértice inicial del recorrido
     */
    public ResultadoBFS(int n, int semilla) {
        this.semilla = semilla;
        this.nivel = new int[n];
        this.padre = new int[n];
    }

    /**
     * Obtiene el nivel máximo alcanzado en el árbol BFS.
     *
     * @return profundidad máxima por niveles
     */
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
