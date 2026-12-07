package com.equipo1.gui;

import com.equipo1.modelo.Grafo;
import com.equipo1.modelo.Artista;
import com.equipo1.modelo.Localidad;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.util.List;
import javax.swing.JPanel;

public class PanelGrafo extends JPanel {
    private static final int ANCHO_BASE = 1000;
    private static final int ALTO_BASE = 680;
    private static final int RADIO = 13;

    private static final Color AZUL_ARBOL = new Color(31, 119, 180);
    private static final Stroke PUNTEADA = new BasicStroke(1.2f, BasicStroke.CAP_ROUND,
            BasicStroke.JOIN_ROUND, 1f, new float[]{5f, 5f}, 0f);

    private static final Color[] COLORES_NIVEL = {
        new Color(214, 39, 40),
        new Color(255, 127, 14),
        new Color(44, 160, 44),
        new Color(31, 119, 180),
        new Color(148, 103, 189),
        new Color(140, 86, 75),
        new Color(227, 119, 194),
        new Color(23, 190, 207),
        new Color(188, 189, 34),
    };

    private final Grafo grafo;
    private String titulo;
    private List<Artista> arbol;
    private int[] nivel;
    private int[] ordenVisita;

    public PanelGrafo(Grafo grafo, String titulo) {
        this.grafo = grafo;
        this.titulo = titulo;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 545));
    }

    public void resaltarArbol(String titulo, List<Artista> arbol, int[] nivel, int[] ordenVisita) {
        this.titulo = titulo;
        this.arbol = arbol;
        this.nivel = nivel;
        this.ordenVisita = ordenVisita;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        double escala = Math.min(getWidth() / (double) ANCHO_BASE, getHeight() / (double) ALTO_BASE);
        g2.translate((getWidth() - ANCHO_BASE * escala) / 2, (getHeight() - ALTO_BASE * escala) / 2);
        g2.scale(escala, escala);

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.BOLD, 17));
        g2.drawString(titulo, 20, 30);

        boolean hayArbol = arbol != null;

        for (Artista a : grafo.getAristas()) {
            if (hayArbol) {
                if (!estaEnArbol(a)) {
                    g2.setColor(new Color(200, 200, 200));
                    g2.setStroke(PUNTEADA);
                    dibujarLinea(g2, a);
                    dibujarPeso(g2, a, new Color(170, 170, 170));
                }
            } else {
                g2.setColor(new Color(110, 110, 110));
                g2.setStroke(new BasicStroke(1.6f));
                dibujarLinea(g2, a);
                dibujarPeso(g2, a, new Color(60, 60, 60));
            }
        }

        if (hayArbol) {
            for (Artista a : arbol) {
                g2.setColor(AZUL_ARBOL);
                g2.setStroke(new BasicStroke(3.5f));
                dibujarLinea(g2, a);
                dibujarPeso(g2, a, new Color(20, 60, 140));
            }
        }

        g2.setStroke(new BasicStroke(1.5f));
        for (Localidad l : grafo.getLocalidades()) {
            Color relleno = new Color(255, 230, 150);
            if (nivel != null) {
                relleno = (nivel[l.getId()] < 0) ? Color.LIGHT_GRAY
                        : COLORES_NIVEL[nivel[l.getId()] % COLORES_NIVEL.length];
            }
            if (nivel == null && ordenVisita != null && ordenVisita[l.getId()] == 1) {
                relleno = COLORES_NIVEL[0];
            }
            g2.setColor(relleno);
            g2.fillOval(l.getX() - RADIO, l.getYy() - RADIO, RADIO * 2, RADIO * 2);
            g2.setColor(Color.BLACK);
            g2.drawOval(l.getX() - RADIO, l.getYy() - RADIO, RADIO * 2, RADIO * 2);

            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            String id = String.valueOf(l.getId());
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(nivel != null ? Color.WHITE : Color.BLACK);
            g2.drawString(id, l.getX() - fm.stringWidth(id) / 2, l.getYy() + fm.getAscent() / 2 - 1);

            String etiqueta = l.getNombre();
            if (ordenVisita != null && ordenVisita[l.getId()] > 0) {
                etiqueta = "#" + ordenVisita[l.getId()] + " " + etiqueta;
            }
            g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2.setColor(Color.BLACK);
            g2.drawString(etiqueta, l.getX() + RADIO + 3, l.getYy() - RADIO + 2);
        }

        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        int y = 470;
        if (nivel != null) {
            int max = 0;
            for (int x : nivel) max = Math.max(max, x);
            for (int i = 0; i <= max; i++) {
                g2.setColor(COLORES_NIVEL[i % COLORES_NIVEL.length]);
                g2.fillOval(870, y - 10, 12, 12);
                g2.setColor(Color.BLACK);
                g2.drawString("Nivel " + i, 888, y);
                y += 18;
            }
        } else if (hayArbol) {
            y = 600;
            g2.setColor(COLORES_NIVEL[0]);
            g2.fillOval(870, y - 10, 12, 12);
            g2.setColor(Color.BLACK);
            g2.drawString("Inicio", 888, y);
            y += 18;
        }
        if (hayArbol) {
            g2.setColor(AZUL_ARBOL);
            g2.setStroke(new BasicStroke(3.5f));
            g2.drawLine(860, y + 4, 885, y + 4);
            g2.setColor(Color.BLACK);
            g2.drawString("Árbol", 892, y + 8);
            g2.setColor(new Color(190, 190, 190));
            g2.setStroke(PUNTEADA);
            g2.drawLine(860, y + 22, 885, y + 22);
            g2.setColor(Color.BLACK);
            g2.drawString("No usada", 892, y + 26);
        }
        g2.dispose();
    }

    private void dibujarLinea(Graphics2D g2, Artista a) {
        Localidad p = grafo.getLocalidades().get(a.getOrigen());
        Localidad q = grafo.getLocalidades().get(a.getDestino());
        g2.drawLine(p.getX(), p.getYy(), q.getX(), q.getYy());
    }

    private void dibujarPeso(Graphics2D g2, Artista a, Color color) {
        Localidad p = grafo.getLocalidades().get(a.getOrigen());
        Localidad q = grafo.getLocalidades().get(a.getDestino());
        int mx = (p.getX() + q.getX()) / 2;
        int my = (p.getYy() + q.getYy()) / 2;
        String texto = String.valueOf(a.getKm());
        g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
        FontMetrics fm = g2.getFontMetrics();
        int w = fm.stringWidth(texto);
        g2.setColor(Color.WHITE);
        g2.fillRect(mx - w / 2 - 2, my - fm.getAscent() / 2 - 2, w + 4, fm.getAscent() + 2);
        g2.setColor(color);
        g2.drawString(texto, mx - w / 2, my + fm.getAscent() / 2 - 1);
    }

    private boolean estaEnArbol(Artista a) {
        for (Artista t : arbol) {
            if ((t.getOrigen() == a.getOrigen() && t.getDestino() == a.getDestino())
                    || (t.getOrigen() == a.getDestino() && t.getDestino() == a.getOrigen())) {
                return true;
            }
        }
        return false;
    }
}
