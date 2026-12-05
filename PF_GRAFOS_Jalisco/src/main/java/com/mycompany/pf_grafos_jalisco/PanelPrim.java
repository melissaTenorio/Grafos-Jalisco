package com.mycompany.pf_grafos_jalisco;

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

        comboInicio = new JComboBox<>(grafo.localidades.toArray(new Localidad[0]));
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
        int inicio = ((Localidad) comboInicio.getSelectedItem()).id;
        ResultadoPrim r = grafo.prim(inicio);

        UtilGUI.modelo(tablaAristas).setRowCount(0);
        int acumulado = 0;
        for (int i = 0; i < r.arbol.size(); i++) {
            Artista a = r.arbol.get(i);
            acumulado += a.km;
            UtilGUI.modelo(tablaAristas).addRow(new Object[]{
                i + 1, nombre(a.origen), nombre(a.destino), a.km, acumulado});
        }

        pesoTotal.setText("Peso total del árbol: " + r.peso + " km   ·   Aristas: " + r.arbol.size());

        int[] paso = new int[grafo.localidades.size()];
        for (int i = 0; i < r.orden.size(); i++) {
            paso[r.orden.get(i)] = i + 1;
        }
        dibujo.resaltarArbol("Prim desde " + nombre(inicio) + ": peso total " + r.peso
                + " km   (#n = orden en que entra al árbol)", r.arbol, null, paso);
    }

    private String nombre(int id) {
        return grafo.localidades.get(id).nombre;
    }
}
