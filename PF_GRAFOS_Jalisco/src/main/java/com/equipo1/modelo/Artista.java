/* 
 * 
 */
package com.equipo1.modelo;

/**
 * Representa una carretera (arista ponderada no dirigida) entre dos localidades.
 * El peso de la arista corresponde a la distancia en kilómetros.
 * @author melis y julian
 */
public class Artista implements Comparable<Artista>{
    //** Identificador de la localidad de origen.
    private int origen;
    //** Identificador de la localidad de destino.
    private int destino;
    //** Distancia en kilometros entre origen y destino.
    private int km;

    /**
     * Construye una arista ponderada entre dos localidades.
     *
     * @param origen  identificador de la localidad origen
     * @param destino identificador de la localidad destino
     * @param km      distancia en kilómetros
     */
    public Artista(int origen, int destino, int km) {
        this.origen = origen;
        this.destino = destino;
        this.km = km;
    }

    /**
     * Constructor por defecto.
     */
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
    
    /**
     * Compara esta carretera con otra según su distancia en kilómetros.
     *
     * @param otro otra instancia de {@link Artista} a comparar
     * @return valor negativo si esta arista es menor, cero si son iguales, o positivo si es mayor
     */
    @Override
    public int compareTo(Artista otro){
        return Integer.compare(this.km, otro.km);
    }
}
