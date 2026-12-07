package com.equipo1.gui;

import com.equipo1.modelo.Grafo;
import com.equipo1.util.UtilGUI;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Ventana principal de la aplicación con menú lateral y contenedor central de tarjetas (CardLayout)
 * para navegar entre las distintas operaciones sobre el grafo de Jalisco.
 *
 * @author melis
 */
public class VentanaPrincipal extends JFrame {
    private static final String TABLAS = "tablas";
    private static final String GRAFO = "grafo";
    private static final String BFS = "bfs";
    private static final String DFS = "dfs";
    private static final String PRIM = "prim";
    private static final String KRUSKAL = "kruskal";
    private static final String DIJKSTRA = "dijkstra";
    private static final String COMPLEJIDAD = "complejidad";
    private static final String PENDIENTE = "pendiente";

    private static final Color FONDO_MENU = new Color(0x20, 0x20, 0x20);
    private static final Color FONDO_HOVER = new Color(0x33, 0x33, 0x33);
    private static final Color FONDO_ACTIVO = new Color(0x75, 0x75, 0x75);

    private static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FUENTE_MENU = new Font("Segoe UI Semibold", Font.PLAIN, 15);

    private static final int SANGRIA_SECCION = 26;
    private static final int SANGRIA_OPCION = 48;

    private final CardLayout tarjetas = new CardLayout();
    private final JPanel centro = new JPanel(tarjetas);
    private final ArrayList<JButton> botonesMenu = new ArrayList<>();
    private final JLabel textoPendiente = UtilGUI.encabezado("");
    private JButton botonActivo;

    /**
     * Construye la ventana principal e inicializa todos los paneles de algoritmos y visualización.
     *
     * @param grafo instancia cargada del grafo de Jalisco
     */
    public VentanaPrincipal(Grafo grafo) {
        super("Menú de opciones - Estado de Jalisco");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                salir();
            }
        });

        PanelGrafo dibujo = new PanelGrafo(grafo, "Grafo de Jalisco: " + grafo.getLocalidades().size()
                + " localidades y " + grafo.getAristas().size() + " carreteras (distancias en km)");
        JPanel pantallaGrafo = new JPanel(new BorderLayout());
        pantallaGrafo.add(UtilGUI.encabezado("Grafo gráfico"), BorderLayout.NORTH);
        pantallaGrafo.add(dibujo, BorderLayout.CENTER);

        JPanel pantallaPendiente = new JPanel(new BorderLayout());
        pantallaPendiente.add(textoPendiente, BorderLayout.NORTH);
        JLabel aviso = new JLabel("Esta opción está en construcción.", SwingConstants.CENTER);
        aviso.setFont(aviso.getFont().deriveFont(16f));
        aviso.setForeground(Color.GRAY);
        pantallaPendiente.add(aviso, BorderLayout.CENTER);

        centro.setBackground(Color.WHITE);
        centro.add(new PanelTablas(grafo), TABLAS);
        centro.add(pantallaGrafo, GRAFO);
        centro.add(new PanelBFS(grafo), BFS);
        centro.add(new PanelDFS(grafo), DFS);
        centro.add(new PanelPrim(grafo), PRIM);
        centro.add(new PanelKruskal(grafo), KRUSKAL);
        centro.add(new PanelDijkstra(grafo), DIJKSTRA);
        centro.add(new PanelComplejidad(grafo), COMPLEJIDAD);
        centro.add(pantallaPendiente, PENDIENTE);

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(FONDO_MENU);
        menu.setBorder(BorderFactory.createEmptyBorder(16, 0, 10, 0));
        menu.setPreferredSize(new Dimension(300, 0));

        JLabel titulo = new JLabel("<html>Menú de opciones -<br>Estado de Jalisco</html>");
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 0));
        alinear(titulo);
        menu.add(titulo);

        menu.add(lineaBlanca());

        JLabel opciones = etiqueta("Opciones:", 20);
        opciones.setBorder(BorderFactory.createEmptyBorder(0, 20, 2, 0));
        menu.add(opciones);

        menu.add(etiqueta("1. Ver datos del grafo", SANGRIA_SECCION));
        menu.add(opcion("a. Tabla de nodos y aristas", TABLAS));
        JButton bGrafo = opcion("b. Grafo gráfico", GRAFO);
        menu.add(bGrafo);
        menu.add(Box.createVerticalStrut(14));

        menu.add(etiqueta("2. Recorridos", SANGRIA_SECCION));
        menu.add(opcion("a. BFS", BFS));
        menu.add(opcion("b. DFS", DFS));
        menu.add(Box.createVerticalStrut(14));

        menu.add(etiqueta("3. Árbol de Expansión Mínima", SANGRIA_SECCION));
        menu.add(opcion("a. Kruskal", KRUSKAL));
        menu.add(opcion("b. Prim", PRIM));
        menu.add(Box.createVerticalStrut(14));

        menu.add(etiqueta("4. Ruta más corta", SANGRIA_SECCION));
        menu.add(opcion("a. Dijkstra", DIJKSTRA));
        menu.add(Box.createVerticalStrut(14));

        JButton bComplejidad = opcion("5. Complejidad", COMPLEJIDAD);
        bComplejidad.setBorder(BorderFactory.createEmptyBorder(5, SANGRIA_SECCION, 5, 10));
        menu.add(bComplejidad);

        menu.add(Box.createVerticalGlue());
        JButton bSalir = boton("Salir");
        bSalir.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 10));
        bSalir.addActionListener(e -> salir());
        menu.add(bSalir);

        add(menu, BorderLayout.WEST);
        add(centro, BorderLayout.CENTER);

        mostrar(GRAFO, bGrafo);

        setMinimumSize(new Dimension(1100, 700));
        setSize(1400, 860);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private static void alinear(JLabel c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
    }

    private JPanel lineaBlanca() {
        JPanel linea = new JPanel();
        linea.setBackground(Color.WHITE);
        linea.setPreferredSize(new Dimension(145, 3));
        linea.setMaximumSize(new Dimension(145, 3));

        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.X_AXIS));
        contenedor.setOpaque(false);
        contenedor.setBorder(BorderFactory.createEmptyBorder(14, 46, 18, 0));
        contenedor.add(linea);
        contenedor.add(Box.createHorizontalGlue());
        contenedor.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenedor.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        return contenedor;
    }

    private JLabel etiqueta(String texto, int sangria) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_MENU);
        l.setForeground(Color.WHITE);
        l.setBorder(BorderFactory.createEmptyBorder(3, sangria, 3, 0));
        alinear(l);
        return l;
    }

    private JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        b.setFont(FUENTE_MENU);
        b.setForeground(Color.WHITE);
        b.setBackground(FONDO_MENU);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(4, SANGRIA_OPCION, 4, 10));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (b != botonActivo) b.setBackground(FONDO_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (b != botonActivo) b.setBackground(FONDO_MENU);
            }
        });
        botonesMenu.add(b);
        return b;
    }

    private JButton opcion(String texto, String pantalla) {
        JButton b = boton(texto);
        b.addActionListener(e -> mostrar(pantalla, b));
        return b;
    }

    private JButton pendiente(String texto) {
        JButton b = boton(texto);
        b.addActionListener(e -> {
            textoPendiente.setText(texto.substring(3));
            mostrar(PENDIENTE, b);
        });
        return b;
    }

    private void mostrar(String pantalla, JButton activo) {
        tarjetas.show(centro, pantalla);
        botonActivo = activo;
        for (JButton b : botonesMenu) {
            b.setBackground(b == activo ? FONDO_ACTIVO : FONDO_MENU);
        }
    }

    private void salir() {
        int r = JOptionPane.showConfirmDialog(this, "¿Deseas salir del sistema?",
                "Salir", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
}
