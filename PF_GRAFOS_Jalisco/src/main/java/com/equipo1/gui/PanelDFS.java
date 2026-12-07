package com.equipo1.gui;

import com.equipo1.modelo.Artista;
import com.equipo1.modelo.Grafo;
import com.equipo1.modelo.Localidad;
import com.equipo1.resultados.ResultadoDFS;
import com.equipo1.util.UtilGUI;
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

/**
 * Panel gráfico interactivo para ejecutar y visualizar el recorrido en profundidad (DFS).
 * Muestra la secuencia de descubrimiento, la tabla detallada de nodos y el árbol resultante.
 *
 * @author melis
 */
public class PanelDFS extends JPanel {
    private final Grafo grafo;
    private final JComboBox<Localidad> comboSemilla;
    private final PanelGrafo dibujo;
    private final JTextArea textoOrden = new JTextArea(11, 30);
    private final JTable tablaOrden;
    private final JLabel resumen = new JLabel(" ");

    /**
     * Construye la interfaz gráfica para el recorrido DFS sobre el grafo proporcionado.
     *
     * @param grafo instancia del grafo de localidades de Jalisco
     */
    public PanelDFS(Grafo grafo) {
        super(new BorderLayout());
        this.grafo = grafo;

        comboSemilla = new JComboBox<>(grafo.getLocalidades().toArray(new Localidad[0]));
        comboSemilla.setMaximumRowCount(15);
        JButton ejecutar = new JButton("Ejecutar DFS");
        ejecutar.addActionListener(e -> ejecutar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controles.add(new JLabel("Ciudad semilla:"));
        controles.add(comboSemilla);
        controles.add(ejecutar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(UtilGUI.encabezado("Recorrido en profundidad (DFS)"), BorderLayout.NORTH);
        norte.add(UtilGUI.margen(controles, 6), BorderLayout.CENTER);

        dibujo = new PanelGrafo(grafo, "Elige una ciudad semilla y presiona \"Ejecutar DFS\"");

        textoOrden.setEditable(false);
        textoOrden.setLineWrap(true);
        textoOrden.setWrapStyleWord(true);
        textoOrden.setFont(new Font("SansSerif", Font.PLAIN, 13));

        tablaOrden = UtilGUI.crearTabla(
                new String[]{"Orden", "Localidad", "Prof.", "Descubierta desde", "Km"},
                new Class<?>[]{Integer.class, String.class, Integer.class, String.class, Integer.class});
        tablaOrden.getColumnModel().getColumn(0).setMaxWidth(55);
        tablaOrden.getColumnModel().getColumn(2).setMaxWidth(50);
        tablaOrden.getColumnModel().getColumn(4).setMaxWidth(50);

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(UtilGUI.conTitulo(textoOrden, "Lista en orden de descubrimiento"), BorderLayout.NORTH);
        derecha.add(UtilGUI.conTitulo(tablaOrden, "Orden de visita y árbol DFS"), BorderLayout.CENTER);
        derecha.add(UtilGUI.margen(resumen, 6), BorderLayout.SOUTH);

        derecha.setPreferredSize(new Dimension(440, 0));

        add(norte, BorderLayout.NORTH);
        add(dibujo, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
    }

    /**
     * Ejecuta el algoritmo DFS desde la localidad seleccionada en el combo y actualiza
     * tanto el texto de secuencia como la tabla y el lienzo del árbol.
     */
    private void ejecutar() {
        int semilla = ((Localidad) comboSemilla.getSelectedItem()).getId();
        ResultadoDFS r = grafo.dfs(semilla);

        ArrayList<String> secuencia = new ArrayList<>();
        for (int i = 0; i < r.getOrden().size(); i++) {
            int u = r.getOrden().get(i);
            secuencia.add((i + 1) + ". " + nombre(u));
        }
        textoOrden.setText(String.join("  →  ", secuencia));
        textoOrden.setCaretPosition(0);

        UtilGUI.modelo(tablaOrden).setRowCount(0);
        int[] paso = new int[grafo.getLocalidades().size()];
        int total = 0;
        for (int i = 0; i < r.getOrden().size(); i++) {
            int u = r.getOrden().get(i);
            paso[u] = i + 1;
            String padre = (r.getPadre()[u] < 0) ? "— (semilla)" : nombre(r.getPadre()[u]);
            Integer km = null;
            for (Artista a : r.getArbol()) {
                if (a.getDestino() == u) km = a.getKm();
            }
            if (km != null) total += km;
            UtilGUI.modelo(tablaOrden).addRow(new Object[]{i + 1, nombre(u), r.getProfundidad()[u], padre, km});
        }

        resumen.setText("Visitadas: " + r.getOrden().size() + " de " + grafo.getLocalidades().size()
                + "   ·   Aristas del árbol: " + r.getArbol().size()
                + "   ·   Suma: " + total + " km");

        dibujo.resaltarArbol("Árbol DFS desde " + nombre(semilla)
                + "   (#n = orden de descubrimiento)", r.getArbol(), null, paso);
    }

    /**
     * Obtiene el nombre de una localidad a partir de su identificador.
     *
     * @param id identificador de la localidad
     * @return nombre de la localidad
     */
    private String nombre(int id) {
        return grafo.getLocalidades().get(id).getNombre();
    }
}
