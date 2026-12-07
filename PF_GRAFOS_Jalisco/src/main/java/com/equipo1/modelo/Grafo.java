/* 
 * 
 */
package com.equipo1.modelo;

import com.equipo1.resultados.ResultadoBFS;
import com.equipo1.resultados.ResultadoDFS;
import com.equipo1.resultados.ResultadoKruskal;
import com.equipo1.resultados.ResultadoPrim;
import com.equipo1.resultados.ResultadoDijkstra;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Estructura de datos que modela la red carretera del estado de Jalisco mediante
 * listas de adyacencia. Implementa los algoritmos de recorrido y optimización.
 * @author melis y julian
 */
public class Grafo {
    //** Lista de vértices (localidades) del grafo.
    ArrayList<Localidad> localidades = new ArrayList<>();
    //** Lista global de aristas (carreteras) sin duplicar.
    ArrayList<Artista> aristas = new ArrayList<>();
    //** Lista de adyacencia indexada por el identificador de cada localidad.
    ArrayList<ArrayList<Artista>> adyacencia = new ArrayList<>();

    /**
     * Agrega una nueva localidad al grafo y crea su lista de adyacencia vacía.
     *
     * @param nombre    nombre de la localidad
     * @param poblacion población total
     * @param x         coordenada X para el gráfico
     * @param yy        coordenada Y para el gráfico
     */
    public void agergarLocalidad(String nombre, int poblacion, int x, int yy) {
        int id = localidades.size();
        localidades.add(new Localidad(id, nombre, poblacion, x, yy));
        adyacencia.add(new ArrayList<>());
    }

    /**
     * Registra una carretera bidireccional entre dos localidades.
     *
     * @param e  identificador de la primera localidad
     * @param v  identificador de la segunda localidad
     * @param km distancia en kilómetros
     */
    public void agregarCarretera(int e, int v, int km) {
        aristas.add(new Artista(e, v, km));
        adyacencia.get(e).add(new Artista(e, v, km));
        adyacencia.get(v).add(new Artista(e, v, km));
    }

    /**
     * Obtiene el identificador del vértice opuesto en una arista dado uno de sus extremos.
     *
     * @param a      arista evaluada
     * @param actual identificador del vértice conocido
     * @return identificador del vértice vecino
     */
    public int vecino(Artista a, int actual) {
        return (a.getOrigen() == actual) ? a.getDestino() : a.getOrigen();
    }

    /**
     * Inicializa el grafo con las 30 localidades principales de Jalisco y sus 32 carreteras.
     */
    public void cargarJalisco() {
        localidades.clear();
        aristas.clear();
        adyacencia.clear();

//        agergarLocalidad(nombre, 0, 0, 0);
//        agregarCarretera(0, 0, 0);

        agergarLocalidad("Guadalajara",             1385621, 450, 260);
        agergarLocalidad("Zapopan",                 1257547, 380, 200);
        agergarLocalidad("Tlaquepaque",              650123, 490, 330);
        agergarLocalidad("Tonalá",                   442440, 560, 290);
        agergarLocalidad("Puerto Vallarta",          224166,   90, 230);
        agergarLocalidad("Hacienda Santa Fe",        139174, 430, 430);
        agergarLocalidad("Ciudad Guzmán",            111975, 520, 560);
        agergarLocalidad("Lagos de Moreno",          111569, 790,  90);
        agergarLocalidad("Tepatitlán",                98842, 680, 190);
        agergarLocalidad("Ocotlán",                   94978, 700, 360);
        agergarLocalidad("San Francisco Tesistán",    91631, 330, 140);
        agergarLocalidad("Coyula",                    64886, 620, 245);
        agergarLocalidad("Arandas",                   59648, 760, 240);
        agergarLocalidad("San Juan de los Lagos",     53539, 830, 160);
        agergarLocalidad("Autlán de Navarro",         52019, 230, 440);
        agergarLocalidad("San Agustín",               49402, 360, 350);
        agergarLocalidad("Tlajomulco",                44103, 360, 420);
        agergarLocalidad("Las Pintas",                42576, 590, 340);
        agergarLocalidad("Tala",                      40906, 270, 270);
        agergarLocalidad("Valle de Molinos",          39327, 320, 245);
        agergarLocalidad("San José del Castillo",     39246, 620, 400);
        agergarLocalidad("Ixtapa",                    39083, 120, 170);
        agergarLocalidad("La Barca",                  38780, 770, 420);
        agergarLocalidad("Ameca",                     37871, 200, 320);
        agergarLocalidad("Lomas del Sur",             37146, 400, 490);
        agergarLocalidad("Zapotlanejo",               33284, 570, 180);
        agergarLocalidad("Tequila",                   31115, 230, 150);
        agergarLocalidad("Santa Cruz del Valle",      30849, 460, 520);
        agergarLocalidad("Tuxpan",                    30471, 580, 610);
        agergarLocalidad("Atotonilco el Alto",        28678, 730, 300);

        agregarCarretera(0, 1, 12);
        agregarCarretera(0, 2, 10);
        agregarCarretera(0, 3, 15);
        agregarCarretera(0, 25, 42);
        agregarCarretera(0, 18, 55);
        agregarCarretera(1, 10, 18);
        agregarCarretera(1, 19, 16);
        agregarCarretera(1, 26, 52);
        agregarCarretera(26, 23, 68);
        agregarCarretera(26, 4, 275);
        agregarCarretera(4, 21, 15);
        agregarCarretera(23, 18, 42);
        agregarCarretera(23, 14, 145);
        agregarCarretera(18, 15, 45);
        agregarCarretera(15, 16, 14);
        agregarCarretera(16, 5, 12);
        agregarCarretera(5, 24, 8);
        agregarCarretera(24, 27, 7);
        agregarCarretera(2, 17, 14);
        agregarCarretera(17, 20, 16);
        agregarCarretera(3, 11, 8);
        agregarCarretera(11, 25, 28);
        agregarCarretera(25, 8, 45);
        agregarCarretera(8, 12, 56);
        agregarCarretera(8, 13, 68);
        agregarCarretera(13, 7, 52);
        agregarCarretera(12, 29, 44);
        agregarCarretera(29, 9, 34);
        agregarCarretera(9, 22, 24);
        agregarCarretera(2, 6, 125);
        agregarCarretera(6, 14, 155);
        agregarCarretera(6, 28, 18);
    }

    /**
     * Ejecuta un recorrido en anchura (BFS) a partir de una ciudad semilla.
     *
     * @param semilla identificador de la localidad inicial
     * @return objeto {@link ResultadoBFS} con niveles, padres, orden de visita y árbol de expansión
     */
    public ResultadoBFS bfs(int semilla) {
        int n = localidades.size();
        ResultadoBFS r = new ResultadoBFS(n, semilla);
        Arrays.fill(r.getNivel(), -1);
        Arrays.fill(r.getPadre(), -1);

        Queue<Integer> cola = new ArrayDeque<>();
        r.getNivel()[semilla] = 0;
        cola.add(semilla);

        while (!cola.isEmpty()) {
            int u = cola.poll();
            r.getOrden().add(u);
            for (Artista a : adyacencia.get(u)) {
                int v = vecino(a, u);
                if (r.getNivel()[v] == -1) {
                    r.getNivel()[v] = r.getNivel()[u] + 1;
                    r.getNivel()[v] = u;
                    r.getArbol().add(new Artista(u, v, a.getKm()));
                    cola.add(v);
                }
            }
        }
        return r;
    }
    
    /**
     * Ejecuta un recorrido en profundidad (DFS) de forma recursiva a partir de una ciudad semilla.
     *
     * @param semilla identificador de la localidad inicial
     * @return objeto {@link ResultadoDFS} con el orden de descubrimiento, padres, profundidad y árbol DFS
     */
    public ResultadoDFS dfs(int semilla) {
        int n = localidades.size();
        ResultadoDFS r = new ResultadoDFS(n, semilla);
        boolean[] visitado = new boolean[n];
        Arrays.fill(r.getPadre(), -1);
        Arrays.fill(r.getProfundidad(), -1);

        r.getProfundidad()[semilla] = 0;
        dfsRecursivo(semilla, visitado, r);
        return r;
    }
    
    /**
     * Método auxiliar recursivo que explora en profundidad los vecinos no visitados de un vértice.
     *
     * @param u        identificador de la localidad actual
     * @param visitado arreglo de control de vértices ya descubiertos
     * @param r        estructura acumuladora de resultados del recorrido DFS
     */
    private void dfsRecursivo(int u, boolean[] visitado, ResultadoDFS r) {
        visitado[u] = true;
        r.getOrden().add(u);

        for (Artista a : adyacencia.get(u)) {
            int v = vecino(a, u);
            if (!visitado[v]) {
                r.getPadre()[v] = u;
                r.getProfundidad()[v] = r.getProfundidad()[u] + 1;
                r.getArbol().add(new Artista(u, v, a.getKm()));
                dfsRecursivo(v, visitado, r);
            }
        }
    }

    /**
     * Calcula el Árbol de Expansión Mínima (MST) utilizando el algoritmo de Prim.
     *
     * @param inicio identificador de la localidad inicial
     * @return objeto {@link ResultadoPrim} con las aristas seleccionadas y el peso total
     */
    public ResultadoPrim prim(int inicio) {
        int n = localidades.size();
        boolean[] enArbol = new boolean[n];
        ResultadoPrim r = new ResultadoPrim(inicio);
        PriorityQueue<Artista> cola = new PriorityQueue<>();
        enArbol[inicio] = true;
        r.getOrden().add(inicio);
        for (Artista a : adyacencia.get(inicio)) {
            cola.add(a);
        }
        while (!cola.isEmpty() && r.getArbol().size() < n - 1) {
            Artista a = cola.poll();
            int v = enArbol[a.getOrigen()] ? a.getDestino() : a.getOrigen();
            if (enArbol[v]) continue;
            int u = vecino(a, v);
            enArbol[v] = true;
            r.getOrden().add(v);
            r.getArbol().add(new Artista(u, v, a.getKm()));
            r.setPeso(a.getKm());
            for (Artista b : adyacencia.get(v)) {
                if (!enArbol[vecino(b, v)]) cola.add(b);
            }
        }
        return r;
    }
    
    /**
     * Calcula el Árbol de Expansión Mínima (MST) utilizando el algoritmo de Kruskal.
     * Ordena todas las carreteras por distancia ascendente y las incorpora siempre que
     * no formen ciclos, verificándolo mediante conjuntos disjuntos (Union-Find).
     *
     * @return objeto {@link ResultadoKruskal} con las aristas del MST y su peso total
     */
    public ResultadoKruskal kruskal() {
        int n = localidades.size();
        ResultadoKruskal r = new ResultadoKruskal();

        ArrayList<Artista> ordenadas = new ArrayList<>(aristas);
        Collections.sort(ordenadas);

        int[] padre = new int[n];
        int[] rango = new int[n];
        for (int i = 0; i < n; i++) {
            padre[i] = i;
        }

        for (Artista a : ordenadas) {
            if (r.getArbol().size() == n - 1) break;
            int raizU = encontrar(padre, a.getOrigen());
            int raizV = encontrar(padre, a.getDestino());
            if (raizU != raizV) {
                unir(padre, rango, raizU, raizV);
                r.getArbol().add(a);
                r.setPeso(a.getKm());
            } else {
                r.setAristasDescartadas(r.getAristasDescartadas() + 1);
            }
        }
        return r;
    }
    
    /**
     * Calcula la ruta más corta entre una localidad de origen y una de destino mediante
     * el algoritmo de Dijkstra con cola de prioridad, registrando la evolución de distancias
     * en cada paso.
     *
     * @param origen  identificador de la localidad inicial
     * @param destino identificador de la localidad destino
     * @return objeto {@link ResultadoDijkstra} con el camino óptimo, distancia total y tabla de evolución
     */
    public ResultadoDijkstra dijkstra(int origen, int destino) {
        int n = localidades.size();
        ResultadoDijkstra r = new ResultadoDijkstra(n, origen, destino);
        Arrays.fill(r.getDistancias(), Integer.MAX_VALUE);
        Arrays.fill(r.getPadre(), -1);
        boolean[] visitado = new boolean[n];

        r.getDistancias()[origen] = 0;
        r.getEvolucion().add(r.getDistancias().clone());

        PriorityQueue<int[]> cola = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        cola.add(new int[]{origen, 0});

        while (!cola.isEmpty()) {
            int[] actual = cola.poll();
            int u = actual[0];
            if (visitado[u]) continue;
            visitado[u] = true;
            r.getOrdenProcesado().add(u);

            for (Artista a : adyacencia.get(u)) {
                int v = vecino(a, u);
                if (!visitado[v] && r.getDistancias()[u] != Integer.MAX_VALUE) {
                    int nuevaDist = r.getDistancias()[u] + a.getKm();
                    if (nuevaDist < r.getDistancias()[v]) {
                        r.getDistancias()[v] = nuevaDist;
                        r.getPadre()[v] = u;
                        cola.add(new int[]{v, nuevaDist});
                    }
                }
            }
            r.getEvolucion().add(r.getDistancias().clone());
        }

        if (r.getDistancias()[destino] == Integer.MAX_VALUE) {
            r.setDistanciaTotal(-1);
            return r;
        }

        r.setDistanciaTotal(r.getDistancias()[destino]);
        int curr = destino;
        while (curr != -1) {
            r.getCamino().add(curr);
            int p = r.getPadre()[curr];
            if (p != -1) {
                int pesoTramo = r.getDistancias()[curr] - r.getDistancias()[p];
                r.getAristasCamino().add(new Artista(p, curr, pesoTramo));
            }
            curr = p;
        }
        Collections.reverse(r.getCamino());
        Collections.reverse(r.getAristasCamino());
        return r;
    }

    /**
     * Encuentra el representante (raíz) del conjunto al que pertenece un vértice
     * aplicando compresión de caminos.
     *
     * @param padre arreglo de padres de la estructura Union-Find
     * @param x     identificador del vértice a consultar
     * @return identificador de la raíz del conjunto
     */
    private int encontrar(int[] padre, int x) {
        if (padre[x] != x) {
            padre[x] = encontrar(padre, padre[x]);
        }
        return padre[x];
    }

    /**
     * Une dos conjuntos disjuntos mediante unión por rango para mantener el árbol balanceado.
     *
     * @param padre arreglo de padres de la estructura Union-Find
     * @param rango arreglo de alturas aproximadas de cada árbol
     * @param raizU raíz del primer conjunto
     * @param raizV raíz del segundo conjunto
     */
    private void unir(int[] padre, int[] rango, int raizU, int raizV) {
        if (rango[raizU] < rango[raizV]) {
            padre[raizU] = raizV;
        } else if (rango[raizU] > rango[raizV]) {
            padre[raizV] = raizU;
        } else {
            padre[raizV] = raizU;
            rango[raizU]++;
        }
    }

    public ArrayList<Localidad> getLocalidades() {
        return localidades;
    }

    public ArrayList<Artista> getAristas() {
        return aristas;
    }

    public ArrayList<ArrayList<Artista>> getAdyacencia() {
        return adyacencia;
    }
}
