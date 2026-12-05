/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pf_grafos_jalisco;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author melis
 */
public class PF_GRAFOS_Jalisco {
    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.cargarJalisco();

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }

            UIManager.put("Panel.background", java.awt.Color.WHITE);
            new VentanaPrincipal(grafo).setVisible(true);
        });
    }
}
