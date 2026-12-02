/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pf_grafos_jalisco;

import java.util.ArrayList;

/**
 *aqiu guarda las localidades y carrreteras de lalisco y permitira mostrar las tablas
 * @author melis
 */
public class Grafo {
    ArrayList<Localidad> localidades = new ArrayList<>();
    ArrayList<Artista> aristas = new ArrayList<>();
    ArrayList<ArrayList<Artista>> adyacencia = new ArrayList<>();
    
    public void agergarLocalidad(String nombre,int poblacion,int x, int yy){
    int id= localidades.size();
    localidades.add(new Localidad(id,nombre,poblacion,x,yy));
    adyacencia.add(new ArrayList<>());
    
    }
    
    public void agregarCarretera(int e, int v , int km)
    {
    aristas.add(new Artista (e,v,km));
    adyacencia.get(e).add(new Artista(e,v,km));
    adyacencia.get(v).add(new Artista(e,v,km));
    
    }    
    
    
    public void cargarJalisco(){
    localidades.clear();
    aristas.clear();
    adyacencia.clear();
    
//        agergarLocalidad(nombre, 0, 0, 0);
//        agregarCarretera(0, 0, 0);

    agergarLocalidad("Guadalajara", 1385621, 450, 260);    
    agergarLocalidad("zapopan", 1257547, 370, 210);
        agergarLocalidad("tlaqueplaque", 650123, 500, 310);
    agergarLocalidad("tonala", 442440, 560, 270);
    agergarLocalidad("puerto vallarta", 224166, 90, 230);
    agergarLocalidad("hacienda santa fe", 139174, 430, 360);
    agergarLocalidad("Cuidad Guzman", 111975, 470, 520);
    agergarLocalidad("Lagos de moreno", 111569, 760, 110);
    agergarLocalidad("tepatitlan", 98842, 650, 210);
    agergarLocalidad("Ocotlan", 94978, 630, 340);
    agergarLocalidad("San Francisco Tesistan", 91631, 310, 170);
    agergarLocalidad("Coyula", 64886, 590, 250);
    agergarLocalidad("Arandas", 59648, 730, 230);
    agergarLocalidad("San Juan de los Lgos", 53539, 790, 160);
    agergarLocalidad("Autlan de Navarro", 52019, 230, 440);
    agergarLocalidad("San Agustin", 49402, 390, 330);
    agergarLocalidad("Tlajomulco", 44103, 410, 390);
    agergarLocalidad("Las pintas", 42576, 520, 350);
    agergarLocalidad("Tala", 40906, 270, 270);
    agergarLocalidad("Valle de molinos", 39327, 330, 220);
    agergarLocalidad("San jose del Castillo", 39246, 540, 380);
    agergarLocalidad("Ixtapa", 39083, 120, 190);
    agergarLocalidad("La barca", 38780, 680, 380);
    agergarLocalidad("Ameca", 37871, 210, 310);
    agergarLocalidad("Lomas del sur", 37146, 460, 340);
    agergarLocalidad("zapotlanejo", 33284, 550, 220);
    agergarLocalidad("Tequila", 31115,250,170);
    agergarLocalidad("Santa cruz del valle",30849,480,335);
    agergarLocalidad("Tuxpan", 30471, 500, 560);
    agergarLocalidad("Atotonilco el Alto", 28678, 690, 290);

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
}
