package com.equipo1.gui;

import com.equipo1.modelo.Artista;
import com.equipo1.modelo.Grafo;
import com.equipo1.resultados.ResultadoKruskal;
import com.equipo1.util.UtilGUI;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

/**
 * Panel gráfico interactivo para ejecutar y visualizar el Árbol de Expansión Mínima (MST)
 * mediante el algoritmo de Kruskal. Muestra las aristas seleccionadas por orden de peso,
 * el acumulado en kilómetros y la representación gráfica sobre el mapa de Jalisco.
 *
 * @author julian
 */
public class PanelKruskal extends JPanel {

    private final Grafo grafo;
    private final PanelGrafo dibujo;
    private final JTable tablaAristas;
    private final JLabel pesoTotal = new JLabel(" ");

    /**
     * Construye la interfaz gráfica para el algoritmo de Kruskal sobre el grafo proporcionado.
     *
     * @param grafo instancia del grafo de localidades de Jalisco
     */
    public PanelKruskal(Grafo grafo) {
        super(new BorderLayout());
        this.grafo = grafo;

        JButton ejecutar = new JButton("Ejecutar Kruskal");
        ejecutar.addActionListener(e -> ejecutar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controles.add(new JLabel("Ordena todas las carreteras por distancia (km) y evita ciclos:"));
        controles.add(ejecutar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(UtilGUI.encabezado("Árbol de expansión mínima (Kruskal)"), BorderLayout.NORTH);
        norte.add(UtilGUI.margen(controles, 6), BorderLayout.CENTER);

        dibujo = new PanelGrafo(grafo, "Presiona \"Ejecutar Kruskal\" para generar el MST");

        tablaAristas = UtilGUI.crearTabla(
                new String[]{"Paso", "Origen", "Destino", "Km", "Acumulado"},
                new Class<?>[]{Integer.class, String.class, String.class, Integer.class, Integer.class});
        tablaAristas.getColumnModel().getColumn(0).setMaxWidth(50);
        tablaAristas.getColumnModel().getColumn(3).setMaxWidth(50);
        tablaAristas.getColumnModel().getColumn(4).setMaxWidth(80);

        pesoTotal.setFont(pesoTotal.getFont().deriveFont(Font.BOLD, 15f));

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(UtilGUI.conTitulo(tablaAristas, "Aristas seleccionadas (menor a mayor km)"), BorderLayout.CENTER);
        derecha.add(UtilGUI.margen(pesoTotal, 8), BorderLayout.SOUTH);
        derecha.setPreferredSize(new Dimension(440, 0));

        add(norte, BorderLayout.NORTH);
        add(dibujo, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
    }

    /**
     * Ejecuta el algoritmo de Kruskal sobre el grafo y actualiza la tabla de aristas,
     * el resumen de peso total y el dibujo del árbol resultante.
     */
    private void ejecutar() {
        ResultadoKruskal r = grafo.kruskal();

        UtilGUI.modelo(tablaAristas).setRowCount(0);
        int acumulado = 0;
        for (int i = 0; i < r.getArbol().size(); i++) {
            Artista a = r.getArbol().get(i);
            acumulado += a.getKm();
            UtilGUI.modelo(tablaAristas).addRow(new Object[]{
                i + 1, nombre(a.getOrigen()), nombre(a.getDestino()), a.getKm(), acumulado});
        }

        pesoTotal.setText("<html>Peso total: " + r.getPeso() + " km   ·   Aristas: " + r.getArbol().size()
                + "   ·   Descartadas (ciclos): " + r.getAristasDescartadas() + "</html>");

        dibujo.resaltarArbol("MST con Kruskal: peso total " + r.getPeso() + " km", r.getArbol(), null, null);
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
