package com.equipo1.gui;

import com.equipo1.util.UtilGUI;
import com.equipo1.resultados.ResultadoPrim;
import com.equipo1.modelo.Grafo;
import com.equipo1.modelo.Artista;
import com.equipo1.modelo.Localidad;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

public class PanelPrim extends JPanel {

    private final Grafo grafo;
    private final JComboBox<Localidad> comboInicio;
    private final PanelGrafo dibujo;
    private final JTable tablaAristas;
    private final JLabel pesoTotal = new JLabel(" ");

    public PanelPrim(Grafo grafo) {
        super(new BorderLayout());
        this.grafo = grafo;

        comboInicio = new JComboBox<>(grafo.getLocalidades().toArray(new Localidad[0]));
        comboInicio.setMaximumRowCount(15);
        JButton ejecutar = new JButton("Ejecutar Prim");
        ejecutar.addActionListener(e -> ejecutar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controles.add(new JLabel("Ciudad inicial:"));
        controles.add(comboInicio);
        controles.add(ejecutar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(UtilGUI.encabezado("Árbol de expansión mínima (Prim)"), BorderLayout.NORTH);
        norte.add(UtilGUI.margen(controles, 6), BorderLayout.CENTER);

        dibujo = new PanelGrafo(grafo, "Elige una ciudad inicial y presiona \"Ejecutar Prim\"");

        tablaAristas = UtilGUI.crearTabla(
                new String[]{"Paso", "Desde", "Hacia", "Km", "Acumulado"},
                new Class<?>[]{Integer.class, String.class, String.class, Integer.class, Integer.class});
        tablaAristas.getColumnModel().getColumn(0).setMaxWidth(50);
        tablaAristas.getColumnModel().getColumn(3).setMaxWidth(50);
        tablaAristas.getColumnModel().getColumn(4).setMaxWidth(80);

        pesoTotal.setFont(pesoTotal.getFont().deriveFont(Font.BOLD, 15f));

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(UtilGUI.conTitulo(tablaAristas, "Aristas seleccionadas (en orden)"), BorderLayout.CENTER);
        derecha.add(UtilGUI.margen(pesoTotal, 8), BorderLayout.SOUTH);
        derecha.setPreferredSize(new Dimension(440, 0));

        add(norte, BorderLayout.NORTH);
        add(dibujo, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
    }

    private void ejecutar() {
        int inicio = ((Localidad) comboInicio.getSelectedItem()).getId();
        ResultadoPrim r = grafo.prim(inicio);

        UtilGUI.modelo(tablaAristas).setRowCount(0);
        int acumulado = 0;
        for (int i = 0; i < r.getArbol().size(); i++) {
            Artista a = r.getArbol().get(i);
            acumulado += a.getKm();
            UtilGUI.modelo(tablaAristas).addRow(new Object[]{
                i + 1, nombre(a.getOrigen()), nombre(a.getDestino()), a.getKm(), acumulado});
        }

        pesoTotal.setText("Peso total del árbol: " + r.getPeso() + " km   ·   Aristas: " + r.getArbol().size());

        int[] paso = new int[grafo.getLocalidades().size()];
        for (int i = 0; i < r.getOrden().size(); i++) {
            paso[r.getOrden().get(i)] = i + 1;
        }
        dibujo.resaltarArbol("Prim desde " + nombre(inicio) + ": peso total " + r.getPeso()
                + " km   (#n = orden en que entra al árbol)", r.getArbol(), null, paso);
    }

    private String nombre(int id) {
        return grafo.getLocalidades().get(id).getNombre();
    }
}
