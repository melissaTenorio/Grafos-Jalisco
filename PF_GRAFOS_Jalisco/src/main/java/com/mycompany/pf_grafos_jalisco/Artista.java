/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pf_grafos_jalisco;

/**
 *esta clase representa a una carretera entre dos localidades
 * la distancia en en km
 * @author melis
 */
public class Artista implements Comparable<Artista>{
    int origen;
    int destino;
    int km;

    public Artista(int origen, int destino, int km) {
        this.origen = origen;
        this.destino = destino;
        this.km = km;
    }

    public Artista() {
    }
    
    @Override
    public int compareTo(Artista otro){
    return Integer.compare(this.km, otro.km);
    }
    
}
