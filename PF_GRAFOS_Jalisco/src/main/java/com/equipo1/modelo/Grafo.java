/* 
 * 
 */
package com.equipo1.modelo;

import com.equipo1.resultados.ResultadoBFS;
import com.equipo1.resultados.ResultadoPrim;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 *aqiu guarda las localidades y carrreteras de lalisco y permitira mostrar las tablas
 * @author melis y julian
 */
public class Grafo {
    ArrayList<Localidad> localidades = new ArrayList<>();
    ArrayList<Artista> aristas = new ArrayList<>();
    ArrayList<ArrayList<Artista>> adyacencia = new ArrayList<>();

    public void agergarLocalidad(String nombre, int poblacion, int x, int yy) {
        int id = localidades.size();
        localidades.add(new Localidad(id, nombre, poblacion, x, yy));
        adyacencia.add(new ArrayList<>());
    }

    public void agregarCarretera(int e, int v, int km) {
        aristas.add(new Artista(e, v, km));
        adyacencia.get(e).add(new Artista(e, v, km));
        adyacencia.get(v).add(new Artista(e, v, km));
    }

    public int vecino(Artista a, int actual) {
        return (a.getOrigen() == actual) ? a.getDestino() : a.getOrigen();
    }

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
