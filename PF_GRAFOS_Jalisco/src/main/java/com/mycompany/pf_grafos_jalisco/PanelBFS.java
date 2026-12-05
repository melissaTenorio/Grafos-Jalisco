package com.mycompany.pf_grafos_jalisco;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextArea;

public class PanelBFS extends JPanel {
    private final Grafo grafo;
    private final JComboBox<Localidad> comboSemilla;
    private final PanelGrafo dibujo;
    private final JTextArea textoNiveles = new JTextArea(11, 30);
    private final JTable tablaOrden;
    private final JLabel resumen = new JLabel(" ");

    public PanelBFS(Grafo grafo) {
        super(new BorderLayout());
        this.grafo = grafo;

        comboSemilla = new JComboBox<>(grafo.localidades.toArray(new Localidad[0]));
        comboSemilla.setMaximumRowCount(15);
        JButton ejecutar = new JButton("Ejecutar BFS");
        ejecutar.addActionListener(e -> ejecutar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controles.add(new JLabel("Ciudad semilla:"));
        controles.add(comboSemilla);
        controles.add(ejecutar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(UtilGUI.encabezado("Recorrido por anchura (BFS)"), BorderLayout.NORTH);
        norte.add(UtilGUI.margen(controles, 6), BorderLayout.CENTER);

        dibujo = new PanelGrafo(grafo, "Elige una ciudad semilla y presiona \"Ejecutar BFS\"");

        textoNiveles.setEditable(false);
        textoNiveles.setLineWrap(true);
        textoNiveles.setWrapStyleWord(true);
        textoNiveles.setFont(new Font("SansSerif", Font.PLAIN, 13));

        tablaOrden = UtilGUI.crearTabla(
                new String[]{"Orden", "Localidad", "Nivel", "Descubierta desde", "Km"},
                new Class<?>[]{Integer.class, String.class, Integer.class, String.class, Integer.class});
        tablaOrden.getColumnModel().getColumn(0).setMaxWidth(55);
        tablaOrden.getColumnModel().getColumn(2).setMaxWidth(50);
        tablaOrden.getColumnModel().getColumn(4).setMaxWidth(50);

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(UtilGUI.conTitulo(textoNiveles, "Secuencia nivel por nivel"), BorderLayout.NORTH);
        derecha.add(UtilGUI.conTitulo(tablaOrden, "Orden de visita y árbol BFS"), BorderLayout.CENTER);
        derecha.add(UtilGUI.margen(resumen, 6), BorderLayout.SOUTH);

        derecha.setPreferredSize(new Dimension(440, 0));

        add(norte, BorderLayout.NORTH);
        add(dibujo, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
    }

    private void ejecutar() {
        int semilla = ((Localidad) comboSemilla.getSelectedItem()).id;
        ResultadoBFS r = grafo.bfs(semilla);

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k <= r.nivelMaximo(); k++) {
            ArrayList<String> enNivel = new ArrayList<>();
            for (int u : r.orden) {
                if (r.nivel[u] == k) enNivel.add(nombre(u));
            }
            sb.append("Nivel ").append(k).append(": ").append(String.join(", ", enNivel)).append("\n");
        }
        textoNiveles.setText(sb.toString().trim());
        textoNiveles.setCaretPosition(0);

        UtilGUI.modelo(tablaOrden).setRowCount(0);
        int[] paso = new int[grafo.localidades.size()];
        int total = 0;
        for (int i = 0; i < r.orden.size(); i++) {
            int u = r.orden.get(i);
            paso[u] = i + 1;
            String padre = (r.padre[u] < 0) ? "— (semilla)" : nombre(r.padre[u]);
            Integer km = null;
            for (Artista a : r.arbol) {
                if (a.destino == u) km = a.km;
            }
            if (km != null) total += km;
            UtilGUI.modelo(tablaOrden).addRow(new Object[]{i + 1, nombre(u), r.nivel[u], padre, km});
        }

        resumen.setText("Visitadas: " + r.orden.size() + " de " + grafo.localidades.size()
                + "   ·   Aristas del árbol: " + r.arbol.size()
                + "   ·   Suma: " + total + " km");

        dibujo.resaltarArbol("Árbol BFS desde " + nombre(semilla)
                + "   (#n = orden de visita, color = nivel)", r.arbol, r.nivel, paso);
    }

    private String nombre(int id) {
        return grafo.localidades.get(id).nombre;
    }
}
