package com.mycompany.pf_grafos_jalisco;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

public class PanelTablas extends JPanel {
    public PanelTablas(Grafo grafo) {
        super(new BorderLayout());

        JTable nodos = UtilGUI.crearTabla(
                new String[]{"ID", "Localidad", "Población", "Grado"},
                new Class<?>[]{Integer.class, String.class, Integer.class, Integer.class});
        for (Localidad l : grafo.localidades) {
            UtilGUI.modelo(nodos).addRow(new Object[]{
                l.id, l.nombre, l.poblacion, grafo.adyacencia.get(l.id).size()});
        }
        nodos.getColumnModel().getColumn(0).setMaxWidth(50);
        nodos.getColumnModel().getColumn(3).setMaxWidth(70);

        JTable aristas = UtilGUI.crearTabla(
                new String[]{"#", "Origen", "Destino", "Km"},
                new Class<?>[]{Integer.class, String.class, String.class, Integer.class});
        int total = 0;
        for (int i = 0; i < grafo.aristas.size(); i++) {
            Artista a = grafo.aristas.get(i);
            UtilGUI.modelo(aristas).addRow(new Object[]{
                i + 1, grafo.localidades.get(a.origen).nombre,
                grafo.localidades.get(a.destino).nombre, a.km});
            total += a.km;
        }
        aristas.getColumnModel().getColumn(0).setMaxWidth(50);
        aristas.getColumnModel().getColumn(3).setMaxWidth(70);

        JPanel centro = new JPanel(new GridLayout(1, 2));
        centro.add(UtilGUI.conTitulo(nodos, "Nodos (" + grafo.localidades.size() + " localidades)"));
        centro.add(UtilGUI.conTitulo(aristas, "Aristas (" + grafo.aristas.size() + " carreteras)"));

        JLabel pie = UtilGUI.margen(new JLabel("Suma de todas las distancias: " + total
                + " km   ·   Grado = número de carreteras que salen de la localidad"), 8);

        add(UtilGUI.encabezado("Tabla de nodos y aristas"), BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(pie, BorderLayout.SOUTH);
    }
}
