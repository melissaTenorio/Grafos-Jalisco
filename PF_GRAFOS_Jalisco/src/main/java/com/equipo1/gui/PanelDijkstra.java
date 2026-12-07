package com.equipo1.gui;

import com.equipo1.modelo.Grafo;
import com.equipo1.modelo.Localidad;
import com.equipo1.resultados.ResultadoDijkstra;
import com.equipo1.util.UtilGUI;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

/**
 * Panel gráfico interactivo para calcular y visualizar rutas más cortas entre dos localidades
 * mediante el algoritmo de Dijkstra. Despliega la ruta óptima en el grafo, el desglose de
 * tramos y la tabla de evolución de distancias por iteración.
 *
 * @author julian
 */
public class PanelDijkstra extends JPanel {

    private final Grafo grafo;
    private final JComboBox<Localidad> comboOrigen;
    private final JComboBox<Localidad> comboDestino;
    private final PanelGrafo dibujo;
    private final JTextArea textoCamino = new JTextArea(6, 30);
    private final JTable tablaEvolucion;
    private final JLabel resumen = new JLabel(" ");

    /**
     * Construye la interfaz gráfica para el algoritmo de Dijkstra sobre el grafo proporcionado.
     *
     * @param grafo instancia del grafo de localidades de Jalisco
     */
    public PanelDijkstra(Grafo grafo) {
        super(new BorderLayout());
        this.grafo = grafo;

        comboOrigen = new JComboBox<>(grafo.getLocalidades().toArray(new Localidad[0]));
        comboOrigen.setMaximumRowCount(15);

        comboDestino = new JComboBox<>(grafo.getLocalidades().toArray(new Localidad[0]));
        comboDestino.setMaximumRowCount(15);
        if (grafo.getLocalidades().size() > 4) {
            comboDestino.setSelectedIndex(4); // Puerto Vallarta por defecto
        }

        JButton ejecutar = new JButton("Calcular ruta");
        ejecutar.addActionListener(e -> ejecutar());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controles.add(new JLabel("Origen:"));
        controles.add(comboOrigen);
        controles.add(new JLabel("Destino:"));
        controles.add(comboDestino);
        controles.add(ejecutar);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(UtilGUI.encabezado("Ruta más corta (Dijkstra)"), BorderLayout.NORTH);
        norte.add(UtilGUI.margen(controles, 6), BorderLayout.CENTER);

        dibujo = new PanelGrafo(grafo, "Elige origen y destino y presiona \"Calcular ruta\"");

        textoCamino.setEditable(false);
        textoCamino.setLineWrap(true);
        textoCamino.setWrapStyleWord(true);
        textoCamino.setFont(new Font("SansSerif", Font.PLAIN, 13));

        int n = grafo.getLocalidades().size();
        String[] columnas = new String[n + 2];
        columnas[0] = "Iter.";
        columnas[1] = "Nodo fijado";
        for (int i = 0; i < n; i++) {
            columnas[i + 2] = grafo.getLocalidades().get(i).getId() + ". " + abreviar(grafo.getLocalidades().get(i).getNombre());
        }

        DefaultTableModel modeloEv = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaEvolucion = new JTable(modeloEv);
        tablaEvolucion.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tablaEvolucion.setRowHeight(22);
        tablaEvolucion.getTableHeader().setFont(tablaEvolucion.getTableHeader().getFont().deriveFont(Font.BOLD));
        tablaEvolucion.getColumnModel().getColumn(0).setPreferredWidth(45);
        tablaEvolucion.getColumnModel().getColumn(1).setPreferredWidth(135);
        for (int i = 0; i < n; i++) {
            tablaEvolucion.getColumnModel().getColumn(i + 2).setPreferredWidth(85);
        }

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(UtilGUI.conTitulo(textoCamino, "Camino óptimo y tramos"), BorderLayout.NORTH);
        derecha.add(UtilGUI.conTitulo(tablaEvolucion, "Tabla de evolución de distancias (km)"), BorderLayout.CENTER);
        derecha.add(UtilGUI.margen(resumen, 8), BorderLayout.SOUTH);
        derecha.setPreferredSize(new Dimension(480, 0));

        add(norte, BorderLayout.NORTH);
        add(dibujo, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
    }

    /**
     * Ejecuta Dijkstra entre las localidades seleccionadas y actualiza el mapa,
     * el detalle del camino óptimo y la tabla de evolución de distancias.
     */
    private void ejecutar() {
        int origen = ((Localidad) comboOrigen.getSelectedItem()).getId();
        int destino = ((Localidad) comboDestino.getSelectedItem()).getId();

        if (origen == destino) {
            JOptionPane.showMessageDialog(this, "Selecciona localidades distintas para origen y destino.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ResultadoDijkstra r = grafo.dijkstra(origen, destino);

        if (r.getDistanciaTotal() < 0) {
            textoCamino.setText("No existe una ruta carretera entre " + nombre(origen) + " y " + nombre(destino) + ".");
            resumen.setText("Sin conexión");
            return;
        }

        ArrayList<String> pasos = new ArrayList<>();
        for (int i = 0; i < r.getCamino().size(); i++) {
            int u = r.getCamino().get(i);
            pasos.add((i + 1) + ". " + nombre(u) + " (" + r.getDistancias()[u] + " km)");
        }
        textoCamino.setText(String.join("  →  ", pasos));
        textoCamino.setCaretPosition(0);

        DefaultTableModel modelo = (DefaultTableModel) tablaEvolucion.getModel();
        modelo.setRowCount(0);
        int n = grafo.getLocalidades().size();
        for (int iter = 0; iter < r.getEvolucion().size(); iter++) {
            int[] dist = r.getEvolucion().get(iter);
            Object[] fila = new Object[n + 2];
            fila[0] = iter;
            fila[1] = (iter == 0) ? "Inicio" : nombre(r.getOrdenProcesado().get(iter - 1));
            for (int j = 0; j < n; j++) {
                fila[j + 2] = (dist[j] == Integer.MAX_VALUE) ? "∞" : dist[j];
            }
            modelo.addRow(fila);
        }

        resumen.setText("Distancia total: " + r.getDistanciaTotal() + " km   ·   Paradas: " + (r.getCamino().size() - 1));

        int[] pasoRuta = new int[n];
        for (int i = 0; i < r.getCamino().size(); i++) {
            pasoRuta[r.getCamino().get(i)] = i + 1;
        }
        dibujo.resaltarArbol("Ruta óptima: " + nombre(origen) + " → " + nombre(destino)
                + " (" + r.getDistanciaTotal() + " km)", r.getAristasCamino(), null, pasoRuta);
    }

    /**
     * Obtiene el nombre completo de una localidad a partir de su identificador.
     *
     * @param id identificador de la localidad
     * @return nombre de la localidad
     */
    private String nombre(int id) {
        return grafo.getLocalidades().get(id).getNombre();
    }

    /**
     * Acorta nombres largos para mantener legibles los encabezados de columna de la tabla.
     *
     * @param texto nombre original de la localidad
     * @return nombre abreviado a un máximo de 11 caracteres
     */
    private String abreviar(String texto) {
        return texto.length() <= 11 ? texto : texto.substring(0, 10) + ".";
    }
}
