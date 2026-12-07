package com.equipo1.resultados;

import com.equipo1.modelo.Artista;
import java.util.ArrayList;

/**
 * Almacena los resultados obtenidos al ejecutar el algoritmo de Dijkstra:
 * camino óptimo entre origen y destino, distancia total mínima, historial de distancias
 * por iteración y orden de procesamiento de los vértices.
 *
 * @author julian
 */
public class ResultadoDijkstra {
    //** Identificador de la localidad de origen.
    private int origen;
    //** Identificador de la localidad de destino.
    private int destino;
    //** Distancia mínima acumulada desde el origen hacia cada localidad.
    private int[] distancias;
    //** Predecesor inmediato de cada localidad en el árbol de caminos más cortos.
    private int[] padre;
    //** Secuencia ordenada de identificadores de localidades que conforman la ruta óptima.
    private ArrayList<Integer> camino = new ArrayList<>();
    //** Aristas que integran exclusivamente la ruta más corta entre origen y destino.
    private ArrayList<Artista> aristasCamino = new ArrayList<>();
    //** Registro de los estados del arreglo de distancias en cada paso de relajación.
    private ArrayList<int[]> evolucion = new ArrayList<>();
    //** Orden en que cada localidad fue extraída como definitiva de la cola de prioridad.
    private ArrayList<Integer> ordenProcesado = new ArrayList<>();
    //** Distancia total en kilómetros desde el origen hasta el destino (-1 si no hay ruta).
    private int distanciaTotal;

    /**
     * Inicializa las estructuras de almacenamiento para el algoritmo de Dijkstra.
     *
     * @param n       cantidad total de localidades en el grafo
     * @param origen  identificador de la localidad de partida
     * @param destino identificador de la localidad de llegada
     */
    public ResultadoDijkstra(int n, int origen, int destino) {
        this.origen = origen;
        this.destino = destino;
        this.distancias = new int[n];
        this.padre = new int[n];
    }

    public int getOrigen() {
        return origen;
    }

    public void setOrigen(int origen) {
        this.origen = origen;
    }

    public int getDestino() {
        return destino;
    }

    public void setDestino(int destino) {
        this.destino = destino;
    }

    public int[] getDistancias() {
        return distancias;
    }

    public void setDistancias(int[] distancias) {
        this.distancias = distancias;
    }

    public int[] getPadre() {
        return padre;
    }

    public void setPadre(int[] padre) {
        this.padre = padre;
    }

    public ArrayList<Integer> getCamino() {
        return camino;
    }

    public void setCamino(ArrayList<Integer> camino) {
        this.camino = camino;
    }

    public ArrayList<Artista> getAristasCamino() {
        return aristasCamino;
    }

    public void setAristasCamino(ArrayList<Artista> aristasCamino) {
        this.aristasCamino = aristasCamino;
    }

    public ArrayList<int[]> getEvolucion() {
        return evolucion;
    }

    public void setEvolucion(ArrayList<int[]> evolucion) {
        this.evolucion = evolucion;
    }

    public ArrayList<Integer> getOrdenProcesado() {
        return ordenProcesado;
    }

    public void setOrdenProcesado(ArrayList<Integer> ordenProcesado) {
        this.ordenProcesado = ordenProcesado;
    }

    public int getDistanciaTotal() {
        return distanciaTotal;
    }

    public void setDistanciaTotal(int distanciaTotal) {
        this.distanciaTotal = distanciaTotal;
    }
}
