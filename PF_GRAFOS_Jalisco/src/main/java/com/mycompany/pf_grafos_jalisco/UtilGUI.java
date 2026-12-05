package com.mycompany.pf_grafos_jalisco;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class UtilGUI {
    public static final Color COLOR_TITULO = new Color(0x20, 0x20, 0x20);

    private UtilGUI() {
    }

    public static JTable crearTabla(String[] columnas, Class<?>[] tipos) {
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int col) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int col) {
                return tipos[col];
            }
        };
        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(22);
        tabla.setFillsViewportHeight(true);

        tabla.setDefaultRenderer(Integer.class, new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object valor) {
                setHorizontalAlignment(SwingConstants.RIGHT);
                setText(valor == null ? "" : String.format("%,d", (Integer) valor));
            }
        });
        tabla.getTableHeader().setFont(tabla.getTableHeader().getFont().deriveFont(Font.BOLD));
        return tabla;
    }

    public static DefaultTableModel modelo(JTable tabla) {
        return (DefaultTableModel) tabla.getModel();
    }

    public static JScrollPane conTitulo(Component c, String titulo) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(4, 4, 4, 4),
                BorderFactory.createTitledBorder(titulo)));
        return sp;
    }

    public static JLabel encabezado(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 20f));
        l.setForeground(COLOR_TITULO);
        l.setBorder(BorderFactory.createEmptyBorder(12, 14, 8, 14));
        return l;
    }

    public static <T extends JComponent> T margen(T c, int margen) {
        c.setBorder(BorderFactory.createEmptyBorder(margen, margen, margen, margen));
        return c;
    }
}
