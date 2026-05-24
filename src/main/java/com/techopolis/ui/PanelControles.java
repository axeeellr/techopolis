package com.techopolis.ui;

import com.techopolis.algorithm.BFS;
import com.techopolis.algorithm.DFS;
import com.techopolis.algorithm.Dijkstra;
import com.techopolis.algorithm.ResultadoDijkstra;
import com.techopolis.algorithm.ResultadoRecorrido;
import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.LineaTransporte;
import com.techopolis.model.Ruta;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelControles extends JPanel {

    private static final Color COLOR_FONDO = new Color(0x2d, 0x2d, 0x2d);
    private static final Color COLOR_TEXTO = Color.WHITE;
    private static final Color COLOR_COMBO_FONDO = new Color(0x3d, 0x3d, 0x3d);
    private static final Color COLOR_COMBO_TEXTO = Color.WHITE;
    private static final Color COLOR_BOTON = new Color(0x4a, 0x90, 0xd9);
    private static final Color COLOR_BOTON_LIMPIAR = new Color(0xc0, 0x39, 0x2b);
    private static final Color COLOR_SECCION = new Color(0x40, 0x40, 0x40);

    private final Grafo grafo;
    private final List<LineaTransporte> lineas;
    private final PanelGrafo panelGrafo;
    private final MainFrame mainFrame;

    private JComboBox<Estacion> comboOrigen;
    private JComboBox<Estacion> comboDestino;
    private JTextArea textAreaResultado;
    private JComboBox<Ruta> comboRutas;
    private JTextField txtNuevoPeso;

    private String ultimoAlgoritmo = "";

    public PanelControles(Grafo grafo, List<LineaTransporte> lineas, PanelGrafo panelGrafo, MainFrame mainFrame) {
        this.grafo = grafo;
        this.lineas = lineas;
        this.panelGrafo = panelGrafo;
        this.mainFrame = mainFrame;
        panelGrafo.setMainFrame(mainFrame);
        initUI();
    }

    private void initUI() {
        setPreferredSize(new Dimension(320, 0));
        setMinimumSize(new Dimension(320, 0));
        setBackground(COLOR_FONDO);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearSeccionSeleccion());
        add(Box.createVerticalStrut(10));
        add(crearSeccionAlgoritmos());
        add(Box.createVerticalStrut(10));
        add(crearSeccionResultado());
        add(Box.createVerticalStrut(10));
        add(crearSeccionModificarPesos());
        add(Box.createVerticalGlue());
    }

    private JPanel crearSeccionSeleccion() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_FONDO);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel titulo = crearLabelSeccion("Seleccion de estaciones");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(5));

        JLabel labelOrigen = crearLabel("Estacion Origen:");
        labelOrigen.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelOrigen.setMaximumSize(new Dimension(Integer.MAX_VALUE, labelOrigen.getPreferredSize().height));
        panel.add(labelOrigen);
        panel.add(Box.createVerticalStrut(3));
        comboOrigen = crearComboEstaciones();
        comboOrigen.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(comboOrigen);
        panel.add(Box.createVerticalStrut(8));

        JLabel labelDestino = crearLabel("Estacion Destino:");
        labelDestino.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelDestino.setMaximumSize(new Dimension(Integer.MAX_VALUE, labelDestino.getPreferredSize().height));
        panel.add(labelDestino);
        panel.add(Box.createVerticalStrut(3));
        comboDestino = crearComboEstaciones();
        comboDestino.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(comboDestino);
        panel.add(Box.createVerticalStrut(3));

        JLabel hint = crearLabel("O haz click en el mapa");
        hint.setFont(hint.getFont().deriveFont(Font.ITALIC, 10f));
        hint.setForeground(new Color(0x88, 0x88, 0x88));
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        hint.setMaximumSize(new Dimension(Integer.MAX_VALUE, hint.getPreferredSize().height));
        panel.add(hint);

        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_SECCION));

        return panel;
    }

    private JPanel crearSeccionAlgoritmos() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_FONDO);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel titulo = crearLabelSeccion("Algoritmos");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(5));

        JButton btnBFS = crearBoton("Ejecutar BFS", COLOR_BOTON);
        btnBFS.addActionListener(e -> ejecutarBFS());
        btnBFS.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btnBFS);
        panel.add(Box.createVerticalStrut(5));

        JButton btnDFS = crearBoton("Ejecutar DFS", COLOR_BOTON);
        btnDFS.addActionListener(e -> ejecutarDFS());
        btnDFS.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btnDFS);
        panel.add(Box.createVerticalStrut(5));

        JButton btnDijkstra = crearBoton("Ruta Mas Corta (Dijkstra)", COLOR_BOTON);
        btnDijkstra.addActionListener(e -> ejecutarDijkstra());
        btnDijkstra.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btnDijkstra);
        panel.add(Box.createVerticalStrut(5));

        JButton btnLimpiar = crearBoton("Limpiar", COLOR_BOTON_LIMPIAR);
        btnLimpiar.addActionListener(e -> limpiar());
        btnLimpiar.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btnLimpiar);

        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_SECCION));

        return panel;
    }

    private JPanel crearSeccionResultado() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_FONDO);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel titulo = crearLabelSeccion("Resultado");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(5));

        textAreaResultado = new JTextArea();
        textAreaResultado.setEditable(false);
        textAreaResultado.setBackground(new Color(0x1a, 0x1a, 0x1a));
        textAreaResultado.setForeground(COLOR_TEXTO);
        textAreaResultado.setFont(new Font("Monospaced", Font.PLAIN, 11));
        textAreaResultado.setLineWrap(true);
        textAreaResultado.setWrapStyleWord(true);
        textAreaResultado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        textAreaResultado.setMinimumSize(new Dimension(100, 120));
        textAreaResultado.setPreferredSize(new Dimension(100, 120));

        JScrollPane scroll = new JScrollPane(textAreaResultado);
        scroll.setBorder(BorderFactory.createLineBorder(COLOR_SECCION));
        scroll.getViewport().setBackground(new Color(0x1a, 0x1a, 0x1a));
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        panel.add(scroll);

        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_SECCION));

        return panel;
    }

    private JPanel crearSeccionModificarPesos() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_FONDO);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel titulo = crearLabelSeccion("Modificar tiempo de ruta");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(5));

        comboRutas = crearComboRutas();
        comboRutas.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(comboRutas);
        panel.add(Box.createVerticalStrut(5));

        JLabel labelPeso = crearLabel("Nuevo tiempo (min):");
        labelPeso.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelPeso.setMaximumSize(new Dimension(Integer.MAX_VALUE, labelPeso.getPreferredSize().height));
        panel.add(labelPeso);
        panel.add(Box.createVerticalStrut(3));

        txtNuevoPeso = new JTextField(5);
        txtNuevoPeso.setBackground(COLOR_COMBO_FONDO);
        txtNuevoPeso.setForeground(COLOR_COMBO_TEXTO);
        txtNuevoPeso.setBorder(BorderFactory.createLineBorder(COLOR_SECCION));
        txtNuevoPeso.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtNuevoPeso.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtNuevoPeso.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        panel.add(txtNuevoPeso);
        panel.add(Box.createVerticalStrut(5));

        JButton btnActualizar = crearBoton("Actualizar Tiempo", new Color(0x27, 0xae, 0x60));
        btnActualizar.addActionListener(e -> actualizarPeso());
        btnActualizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(btnActualizar);

        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, COLOR_SECCION));

        return panel;
    }

    private void ejecutarBFS() {
        try {
            Estacion origen = getEstacionOrigenSeleccionada();
            if (origen == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una estacion de origen.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            panelGrafo.limpiarResultado();
            panelGrafo.setEstacionOrigen(origen);
            panelGrafo.setEstacionDestino(null);

            ResultadoRecorrido resultado = BFS.ejecutar(grafo, origen);
            panelGrafo.setResultadoRecorrido(resultado);
            panelGrafo.repaint();

            textAreaResultado.setText(resultado.getDescripcion());
            ultimoAlgoritmo = "BFS";
            mainFrame.setEstado("BFS ejecutado desde " + origen.getNombre());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al ejecutar BFS: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarDFS() {
        try {
            Estacion origen = getEstacionOrigenSeleccionada();
            if (origen == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una estacion de origen.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            panelGrafo.limpiarResultado();
            panelGrafo.setEstacionOrigen(origen);
            panelGrafo.setEstacionDestino(null);

            ResultadoRecorrido resultado = DFS.ejecutar(grafo, origen);
            panelGrafo.setResultadoRecorrido(resultado);
            panelGrafo.repaint();

            textAreaResultado.setText(resultado.getDescripcion());
            ultimoAlgoritmo = "DFS";
            mainFrame.setEstado("DFS ejecutado desde " + origen.getNombre());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al ejecutar DFS: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarDijkstra() {
        try {
            Estacion origen = getEstacionOrigenSeleccionada();
            if (origen == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una estacion de origen.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Estacion destino = getEstacionDestinoSeleccionada();
            if (destino == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una estacion de destino.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (origen.equals(destino)) {
                JOptionPane.showMessageDialog(this, "El origen y destino deben ser diferentes.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            panelGrafo.limpiarResultado();
            panelGrafo.setEstacionOrigen(origen);
            panelGrafo.setEstacionDestino(destino);

            ResultadoDijkstra resultado = Dijkstra.ejecutar(grafo, origen, destino);
            panelGrafo.setResultadoDijkstra(resultado);
            panelGrafo.repaint();

            textAreaResultado.setText(resultado.getDescripcion());
            ultimoAlgoritmo = "DIJKSTRA";

            if (resultado.isEncontrado()) {
                mainFrame.setEstado("Ruta optima: " + resultado.getDescripcion());
            } else {
                mainFrame.setEstado("No existe camino entre estas estaciones");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al ejecutar Dijkstra: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        panelGrafo.limpiarResultado();
        panelGrafo.setEstacionOrigen(null);
        panelGrafo.setEstacionDestino(null);
        panelGrafo.repaint();

        comboOrigen.setSelectedIndex(-1);
        comboDestino.setSelectedIndex(-1);
        textAreaResultado.setText("");
        ultimoAlgoritmo = "";
        mainFrame.setEstado("Limpiado - Selecciona un algoritmo para ejecutar");
    }

    private void actualizarPeso() {
        try {
            Ruta rutaSeleccionada = (Ruta) comboRutas.getSelectedItem();
            if (rutaSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una ruta para modificar.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String textoPeso = txtNuevoPeso.getText().trim();
            if (textoPeso.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa un nuevo tiempo valido.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int nuevoPeso;
            try {
                nuevoPeso = Integer.parseInt(textoPeso);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El tiempo debe ser un numero entero valido.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (nuevoPeso <= 0) {
                JOptionPane.showMessageDialog(this, "El tiempo debe ser mayor a 0.",
                        "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Estacion origen = rutaSeleccionada.getOrigen();
            Estacion destino = rutaSeleccionada.getDestino();
            grafo.actualizarPeso(origen, destino, nuevoPeso);

            actualizarComboRutas();
            panelGrafo.repaint();

            txtNuevoPeso.setText("");
            mainFrame.setEstado("Peso actualizado: " + origen.getNombre() + " -> " + destino.getNombre() + " = " + nuevoPeso + " min");

            if (!ultimoAlgoritmo.isEmpty()) {
                reEjecutarAlgoritmo();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar peso: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reEjecutarAlgoritmo() {
        try {
            Estacion origen = panelGrafo.getEstacionOrigen();
            Estacion destino = panelGrafo.getEstacionDestino();

            if (origen == null) return;

            if ("BFS".equals(ultimoAlgoritmo)) {
                ResultadoRecorrido resultado = BFS.ejecutar(grafo, origen);
                panelGrafo.setResultadoRecorrido(resultado);
                textAreaResultado.setText(resultado.getDescripcion());
            } else if ("DFS".equals(ultimoAlgoritmo)) {
                ResultadoRecorrido resultado = DFS.ejecutar(grafo, origen);
                panelGrafo.setResultadoRecorrido(resultado);
                textAreaResultado.setText(resultado.getDescripcion());
            } else if ("DIJKSTRA".equals(ultimoAlgoritmo) && destino != null) {
                ResultadoDijkstra resultado = Dijkstra.ejecutar(grafo, origen, destino);
                panelGrafo.setResultadoDijkstra(resultado);
                textAreaResultado.setText(resultado.getDescripcion());
            }

            panelGrafo.repaint();
        } catch (Exception ex) {
            mainFrame.setEstado("Error al re-ejecutar algoritmo: " + ex.getMessage());
        }
    }

    private Estacion getEstacionOrigenSeleccionada() {
        Estacion desdeCombo = (Estacion) comboOrigen.getSelectedItem();
        if (desdeCombo != null) return desdeCombo;
        return panelGrafo.getEstacionOrigen();
    }

    private Estacion getEstacionDestinoSeleccionada() {
        Estacion desdeCombo = (Estacion) comboDestino.getSelectedItem();
        if (desdeCombo != null) return desdeCombo;
        return panelGrafo.getEstacionDestino();
    }

    private JComboBox<Estacion> crearComboEstaciones() {
        JComboBox<Estacion> combo = new JComboBox<>();
        for (Estacion e : grafo.getEstaciones()) {
            combo.addItem(e);
        }
        combo.setBackground(Color.WHITE);
        combo.setForeground(Color.BLACK);
        combo.setBorder(BorderFactory.createLineBorder(COLOR_SECCION));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        combo.setRenderer(crearRenderer());
        return combo;
    }

    private JComboBox<Ruta> crearComboRutas() {
        JComboBox<Ruta> combo = new JComboBox<>();
        for (Ruta r : grafo.getRutas()) {
            combo.addItem(r);
        }
        combo.setBackground(Color.WHITE);
        combo.setForeground(Color.BLACK);
        combo.setBorder(BorderFactory.createLineBorder(COLOR_SECCION));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        combo.setRenderer(crearRenderer());
        return combo;
    }

    private void actualizarComboRutas() {
        comboRutas.removeAllItems();
        for (Ruta r : grafo.getRutas()) {
            comboRutas.addItem(r);
        }
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hoverColor = getColorHover(color);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });

        return btn;
    }

    private Color getColorHover(Color color) {
        return new Color(
                Math.min(255, color.getRed() + 20),
                Math.min(255, color.getGreen() + 20),
                Math.min(255, color.getBlue() + 20)
        );
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(COLOR_TEXTO);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, label.getPreferredSize().height));
        return label;
    }

    private JLabel crearLabelSeccion(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(0xcc, 0xcc, 0xcc));
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, label.getPreferredSize().height));
        return label;
    }

    public void sincronizarCombos(Estacion origen, Estacion destino) {
        if (origen != null) {
            comboOrigen.setSelectedItem(origen);
        }
        if (destino != null) {
            comboDestino.setSelectedItem(destino);
        }
    }

    private DefaultListCellRenderer crearRenderer() {
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (!isSelected) {
                    setBackground(Color.WHITE);
                    setForeground(Color.BLACK);
                }
                return this;
            }
        };
        renderer.setForeground(Color.BLACK);
        return renderer;
    }
}
