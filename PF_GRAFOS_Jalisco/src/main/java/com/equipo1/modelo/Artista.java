/* 
 * 
 */
package com.equipo1.modelo;

/**
 *esta clase representa a una carretera entre dos localidades
 * la distancia en en km
 * @author melis y julian
 */
public class Artista implements Comparable<Artista>{
    private int origen;
    private int destino;
    private int km;

    public Artista(int origen, int destino, int km) {
        this.origen = origen;
        this.destino = destino;
        this.km = km;
    }

    public Artista() {}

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

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }
    
    @Override
    public int compareTo(Artista otro){
        return Integer.compare(this.km, otro.km);
    }
}
