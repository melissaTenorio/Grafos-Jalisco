package com.equipo1.gui;

import com.equipo1.modelo.Grafo;
import com.equipo1.util.UtilGUI;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.function.ToDoubleBiFunction;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

/**
 * Panel encargado de mostrar el análisis de complejidad temporal (conteo exacto de instrucciones
 * y notación asintótica Big O) para cada funcionalidad del sistema.
 *
 * @author melis, dario y julian
 */
public class PanelComplejidad extends JPanel {

    private static class Reporte {
        String opcion;
        String nombre;
        String formula;
        String bigO;
        String[][] lineas;
        ToDoubleBiFunction<Integer, Integer> valor;
        boolean cotaSuperior;

        Reporte(String opcion, String nombre, String formula, String bigO, String[][] lineas,
                ToDoubleBiFunction<Integer, Integer> valor, boolean cotaSuperior) {
            this.opcion = opcion;
            this.nombre = nombre;
            this.formula = formula;
            this.bigO = bigO;
            this.lineas = lineas;
            this.valor = valor;
            this.cotaSuperior = cotaSuperior;
        }
    }

    private static final Reporte[] REPORTES = {
        new Reporte("Inicio", "Carga del grafo", "4V + 4E + 3", "O(V + E)", new String[][]{
            {"localidades.clear();", "1"},
            {"aristas.clear();", "1"},
            {"adyacencia.clear();", "1"},
            {"agergarLocalidad(...);   (una línea por localidad)", "V"},
            {"    int id = localidades.size();", "V"},
            {"    localidades.add(new Localidad(id, nombre, poblacion, x, yy));", "V"},
            {"    adyacencia.add(new ArrayList<>());", "V"},
            {"agregarCarretera(...);   (una línea por carretera)", "E"},
            {"    aristas.add(new Artista(e, v, km));", "E"},
            {"    adyacencia.get(e).add(new Artista(e, v, km));", "E"},
            {"    adyacencia.get(v).add(new Artista(e, v, km));", "E"},
        }, (v, e) -> 4 * v + 4 * e + 3, false),

        new Reporte("1a", "Tabla de nodos y aristas", "2V + 4E + 17", "O(V + E)", new String[][]{
            {"super(new BorderLayout());", "1"},
            {"JTable nodos = UtilGUI.crearTabla(...);", "1"},
            {"for (Localidad l : grafo.localidades) {", "V + 1"},
            {"    UtilGUI.modelo(nodos).addRow(...);", "V"},
            {"nodos.getColumnModel()...setMaxWidth(...);   (2 líneas)", "2"},
            {"JTable aristas = UtilGUI.crearTabla(...);", "1"},
            {"int total = 0;", "1"},
            {"for (int i = 0; i < grafo.aristas.size(); i++) {", "E + 1"},
            {"    Artista a = grafo.aristas.get(i);", "E"},
            {"    UtilGUI.modelo(aristas).addRow(...);", "E"},
            {"    total += a.km;", "E"},
            {"aristas.getColumnModel()...setMaxWidth(...);   (2 líneas)", "2"},
            {"JPanel centro = new JPanel(new GridLayout(1, 2));", "1"},
            {"centro.add(...);   (2 líneas)", "2"},
            {"JLabel pie = ...;", "1"},
            {"add(...);   (3 líneas)", "3"},
        }, (v, e) -> 2 * v + 4 * e + 17, false),

        new Reporte("1b", "Grafo gráfico", "18V + 6E + 21", "O(V + E)", new String[][]{
            {"super.paintComponent(g); ... boolean hayArbol = arbol != null;   (11 líneas)", "11"},
            {"for (Artista a : grafo.aristas) {", "E + 1"},
            {"    if (hayArbol) {", "E"},
            {"    } else {  setColor, setStroke, dibujarLinea, dibujarPeso   (4 líneas)", "4E"},
            {"if (hayArbol) {   (árbol: no entra en el grafo normal)", "1"},
            {"g2.setStroke(new BasicStroke(1.5f));", "1"},
            {"for (Localidad l : grafo.localidades) {", "V + 1"},
            {"    Color relleno = ...; ... g2.drawString(etiqueta, ...);   (17 líneas)", "17V"},
            {"g2.setFont(...); int y = 470; 3 if de la leyenda; g2.dispose();   (6 líneas)", "6"},
        }, (v, e) -> 18 * v + 6 * e + 21, false),

        new Reporte("2a", "BFS", "12V + 6E + 2", "O(V + E)", new String[][]{
            {"int n = localidades.size();", "1"},
            {"ResultadoBFS r = new ResultadoBFS(n, semilla);   (crea nivel[] y padre[])", "2V"},
            {"Arrays.fill(r.nivel, -1);", "V"},
            {"Arrays.fill(r.padre, -1);", "V"},
            {"Queue<Integer> cola = new ArrayDeque<>();", "1"},
            {"r.nivel[semilla] = 0;", "1"},
            {"cola.add(semilla);", "1"},
            {"while (!cola.isEmpty()) {", "V + 1"},
            {"    int u = cola.poll();", "V"},
            {"    r.orden.add(u);", "V"},
            {"    for (Artista a : adyacencia.get(u)) {", "2E + V"},
            {"        int v = vecino(a, u);", "2E"},
            {"        if (r.nivel[v] == -1) {", "2E"},
            {"            r.nivel[v] = r.nivel[u] + 1;", "V - 1"},
            {"            r.padre[v] = u;", "V - 1"},
            {"            r.arbol.add(new Artista(u, v, a.km));", "V - 1"},
            {"            cola.add(v);", "V - 1"},
            {"return r;", "1"},
        }, (v, e) -> 12 * v + 6 * e + 2, false),

        new Reporte("2b", "DFS", "12V + 6E - 1", "O(V + E)", new String[][]{
            {"int n = localidades.size();", "1"},
            {"ResultadoDFS r = new ResultadoDFS(n, semilla);   (crea padre[] y profundidad[])", "2V"},
            {"boolean[] visitado = new boolean[n];", "V"},
            {"Arrays.fill(r.padre, -1);", "V"},
            {"Arrays.fill(r.profundidad, -1);", "V"},
            {"r.profundidad[semilla] = 0;", "1"},
            {"dfsRecursivo(semilla, visitado, r);   (llamada inicial)", "1"},
            {"    visitado[u] = true;   (en dfsRecursivo)", "V"},
            {"    r.orden.add(u);", "V"},
            {"    for (Artista a : adyacencia.get(u)) {", "2E + V"},
            {"        int v = vecino(a, u);", "2E"},
            {"        if (!visitado[v]) {", "2E"},
            {"            r.padre[v] = u;", "V - 1"},
            {"            r.profundidad[v] = r.profundidad[u] + 1;", "V - 1"},
            {"            r.arbol.add(new Artista(u, v, a.km));", "V - 1"},
            {"            dfsRecursivo(v, visitado, r);   (llamadas recursivas)", "V - 1"},
            {"return r;", "1"},
        }, (v, e) -> 12 * v + 6 * e - 1, false),

        new Reporte("3a", "Kruskal", "E·log₂E + 7E + 4V + 4", "O(E log E) = O(E log V)", new String[][]{
            {"int n = localidades.size();", "1"},
            {"ResultadoKruskal r = new ResultadoKruskal();", "1"},
            {"ArrayList<Artista> ordenadas = new ArrayList<>(aristas);", "E"},
            {"Collections.sort(ordenadas);", "≤ E · log E"},
            {"int[] padre = new int[n];", "V"},
            {"int[] rango = new int[n];", "V"},
            {"for (int i = 0; i < n; i++) {", "V + 1"},
            {"    padre[i] = i;", "V"},
            {"for (Artista a : ordenadas) {", "≤ E + 1"},
            {"    if (r.arbol.size() == n - 1) break;", "≤ E"},
            {"    int raizU = encontrar(padre, a.origen);", "≤ E"},
            {"    int raizV = encontrar(padre, a.destino);", "≤ E"},
            {"    if (raizU != raizV) {", "≤ E"},
            {"        unir(padre, rango, raizU, raizV);", "V - 1"},
            {"        r.arbol.add(a);", "V - 1"},
            {"        r.peso += a.km;", "V - 1"},
            {"    } else { r.aristasDescartadas++; }", "≤ E - V + 1"},
            {"return r;", "1"},
        }, (v, e) -> e * (Math.log(e) / Math.log(2)) + 7 * e + 4 * v + 4, true),

        new Reporte("3b", "Prim", "2E·log₂E + 7E + 7V + 2", "O(E log E) = O(E log V)", new String[][]{
            {"int n = localidades.size();", "1"},
            {"boolean[] enArbol = new boolean[n];", "V"},
            {"ResultadoPrim r = new ResultadoPrim(inicio);", "1"},
            {"PriorityQueue<Artista> cola = new PriorityQueue<>();", "1"},
            {"enArbol[inicio] = true;", "1"},
            {"r.orden.add(inicio);", "1"},
            {"for (Artista a : adyacencia.get(inicio)) {", "d + 1"},
            {"    cola.add(a);", "d · log E"},
            {"while (!cola.isEmpty() && r.arbol.size() < n - 1) {", "≤ E + 1"},
            {"    Artista a = cola.poll();", "≤ E · log E"},
            {"    int v = enArbol[a.origen] ? a.destino : a.origen;", "≤ E"},
            {"    if (enArbol[v]) continue;", "≤ E"},
            {"    int u = vecino(a, v);", "V - 1"},
            {"    enArbol[v] = true;", "V - 1"},
            {"    r.orden.add(v);", "V - 1"},
            {"    r.arbol.add(new Artista(u, v, a.km));", "V - 1"},
            {"    r.peso += a.km;", "V - 1"},
            {"    for (Artista b : adyacencia.get(v)) {", "2E - d + V - 1"},
            {"        if (!enArbol[vecino(b, v)]) cola.add(b);", "(2E - d) + (E - d) · log E"},
            {"return r;", "1"},
        }, (v, e) -> 2 * e * (Math.log(e) / Math.log(2)) + 7 * e + 7 * v + 2, true),

        new Reporte("4a", "Dijkstra", "2E·log₂V + 9E + 9V + 7", "O((V + E) log V)", new String[][]{
            {"int n = localidades.size();", "1"},
            {"ResultadoDijkstra r = new ResultadoDijkstra(n, origen, destino);", "2V"},
            {"Arrays.fill(r.distancias, Integer.MAX_VALUE);", "V"},
            {"Arrays.fill(r.padre, -1);", "V"},
            {"boolean[] visitado = new boolean[n];", "V"},
            {"r.distancias[origen] = 0;", "1"},
            {"r.evolucion.add(r.distancias.clone());", "V"},
            {"PriorityQueue<int[]> cola = new PriorityQueue<>(...);", "1"},
            {"cola.add(new int[]{origen, 0});", "1"},
            {"while (!cola.isEmpty()) {", "≤ E + 1"},
            {"    int[] actual = cola.poll();", "≤ E · log V"},
            {"    int u = actual[0];", "≤ E"},
            {"    if (visitado[u]) continue;", "≤ E"},
            {"    visitado[u] = true;", "V"},
            {"    r.ordenProcesado.add(u);", "V"},
            {"    for (Artista a : adyacencia.get(u)) {", "2E + V"},
            {"        int v = vecino(a, u);", "2E"},
            {"        if (!visitado[v] && r.distancias[u] != Integer.MAX_VALUE) {", "2E"},
            {"            int nuevaDist = r.distancias[u] + a.km;", "≤ 2E"},
            {"            if (nuevaDist < r.distancias[v]) {", "≤ 2E"},
            {"                r.distancias[v] = nuevaDist;", "≤ E"},
            {"                r.padre[v] = u;", "≤ E"},
            {"                cola.add(new int[]{v, nuevaDist});", "≤ E · log V"},
            {"    r.evolucion.add(r.distancias.clone());", "V²"},
            {"reconstruirCamino(r);   (bucle inverso y reverse)", "≤ 2V"},
        }, (v, e) -> 2 * e * (Math.log(v) / Math.log(2)) + 9 * e + 9 * v + 7, true),
    };

    private final JTable tablaLineas;
    private final JLabel tituloLineas = UtilGUI.encabezado("");
    private final JLabel totalLineas = new JLabel(" ");

    /**
     * Construye el panel de complejidad evaluando las fórmulas con los datos del grafo actual.
     *
     * @param grafo instancia del grafo de Jalisco
     */
    public PanelComplejidad(Grafo grafo) {
        super(new BorderLayout());
        int v = grafo.getLocalidades().size();
        int e = grafo.getAristas().size();

        JTable resumen = UtilGUI.crearTabla(
                new String[]{"Opción", "Algoritmo", "T(V, E)  (conteo de líneas)",
                    "T con V = " + v + ", E = " + e, "Big O"},
                new Class<?>[]{String.class, String.class, String.class, String.class, String.class});
        for (Reporte r : REPORTES) {
            String numero = "—";
            if (r.valor != null) {
                numero = (r.cotaSuperior ? "≤ " : "") + Math.round(r.valor.applyAsDouble(v, e));
            }
            UtilGUI.modelo(resumen).addRow(new Object[]{r.opcion, r.nombre, r.formula, numero, r.bigO});
        }
        resumen.setFont(resumen.getFont().deriveFont(13f));
        resumen.setRowHeight(24);
        resumen.setAutoCreateRowSorter(false);
        resumen.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resumen.getColumnModel().getColumn(0).setMaxWidth(60);
        resumen.getColumnModel().getColumn(2).setPreferredWidth(230);
        resumen.getColumnModel().getColumn(4).setPreferredWidth(200);

        tablaLineas = UtilGUI.crearTabla(
                new String[]{"#", "Línea de código", "Conteo"},
                new Class<?>[]{Integer.class, String.class, String.class});
        tablaLineas.setAutoCreateRowSorter(false);
        tablaLineas.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        tablaLineas.getColumnModel().getColumn(0).setMaxWidth(40);
        tablaLineas.getColumnModel().getColumn(1).setPreferredWidth(650);
        tablaLineas.getColumnModel().getColumn(2).setPreferredWidth(220);

        resumen.getSelectionModel().addListSelectionListener(ev -> {
            if (!ev.getValueIsAdjusting() && resumen.getSelectedRow() >= 0) {
                mostrarLineas(REPORTES[resumen.getSelectedRow()], v, e);
            }
        });

        JLabel nota = UtilGUI.margen(new JLabel("<html>Conteo = veces que se ejecuta cada línea "
                + "(la condición de un for/while se evalúa una vez más que su cuerpo). "
                + "V = localidades, E = carreteras, d = grado de la ciudad inicial. "
                + "En Prim cada add/poll de la cola de prioridad cuesta log E y como d ≥ 0 "
                + "el total es una cota superior.</html>"), 8);

        JPanel abajo = new JPanel(new BorderLayout());
        abajo.add(tituloLineas, BorderLayout.NORTH);
        abajo.add(UtilGUI.conTitulo(tablaLineas, "Conteo de líneas"), BorderLayout.CENTER);
        JPanel pie = new JPanel(new BorderLayout());
        pie.add(UtilGUI.margen(totalLineas, 8), BorderLayout.NORTH);
        pie.add(nota, BorderLayout.CENTER);
        abajo.add(pie, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                UtilGUI.conTitulo(resumen, "Resumen (elige un renglón para ver su conteo de líneas)"), abajo);
        split.setResizeWeight(0.3);
        split.setDividerLocation(270);
        split.setBorder(null);

        add(UtilGUI.encabezado("Complejidad"), BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        resumen.setRowSelectionInterval(4, 4);
    }

    /**
     * Despliega el desglose línea por línea del algoritmo seleccionado.
     *
     * @param r reporte seleccionado
     * @param v número de vértices del grafo
     * @param e número de aristas del grafo
     */
    private void mostrarLineas(Reporte r, int v, int e) {
        UtilGUI.modelo(tablaLineas).setRowCount(0);
        tituloLineas.setText("Conteo de líneas: " + r.nombre);
        if (r.lineas == null) {
            totalLineas.setText("Esta opción todavía no está implementada.");
            return;
        }
        for (int i = 0; i < r.lineas.length; i++) {
            UtilGUI.modelo(tablaLineas).addRow(new Object[]{i + 1, r.lineas[i][0], r.lineas[i][1]});
        }
        String numero = (r.cotaSuperior ? "≤ " : "= ") + Math.round(r.valor.applyAsDouble(v, e));
        totalLineas.setText("<html><b>T(V, E) = " + r.formula + "</b>   →   con V = " + v + ", E = " + e
                + ":  T " + numero + "   →   <b>" + r.bigO + "</b></html>");
    }
}
