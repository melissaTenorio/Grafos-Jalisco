package com.equipo1.gui;

import com.equipo1.util.UtilGUI;
import com.equipo1.modelo.Grafo;
import com.equipo1.modelo.Artista;
import com.equipo1.modelo.Localidad;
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
        for (Localidad l : grafo.getLocalidades()) {
            UtilGUI.modelo(nodos).addRow(new Object[]{
                l.getId(), l.getNombre(), l.getPoblacion(), grafo.getAdyacencia().get(l.getId()).size()});
        }
        nodos.getColumnModel().getColumn(0).setMaxWidth(50);
        nodos.getColumnModel().getColumn(3).setMaxWidth(70);

        JTable aristas = UtilGUI.crearTabla(
                new String[]{"#", "Origen", "Destino", "Km"},
                new Class<?>[]{Integer.class, String.class, String.class, Integer.class});
        int total = 0;
        for (int i = 0; i < grafo.getAristas().size(); i++) {
            Artista a = grafo.getAristas().get(i);
            UtilGUI.modelo(aristas).addRow(new Object[]{
                i + 1, grafo.getLocalidades().get(a.getOrigen()).getNombre(),
                grafo.getLocalidades().get(a.getDestino()).getNombre(), a.getKm()});
            total += a.getKm();
        }
        aristas.getColumnModel().getColumn(0).setMaxWidth(50);
        aristas.getColumnModel().getColumn(3).setMaxWidth(70);

        JPanel centro = new JPanel(new GridLayout(1, 2));
        centro.add(UtilGUI.conTitulo(nodos, "Nodos (" + grafo.getLocalidades().size() + " localidades)"));
        centro.add(UtilGUI.conTitulo(aristas, "Aristas (" + grafo.getAristas().size() + " carreteras)"));

        JLabel pie = UtilGUI.margen(new JLabel("Suma de todas las distancias: " + total
                + " km   ·   Grado = número de carreteras que salen de la localidad"), 8);

        add(UtilGUI.encabezado("Tabla de nodos y aristas"), BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(pie, BorderLayout.SOUTH);
    }
}
