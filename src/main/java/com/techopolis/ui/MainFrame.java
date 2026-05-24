package com.techopolis.ui;

import com.techopolis.data.MapaData;
import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.LineaTransporte;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private Grafo grafo;
    private List<LineaTransporte> lineas;
    private PanelGrafo panelGrafo;
    private PanelControles panelControles;
    private JLabel labelEstado;

    public MainFrame() {
        initGrafo();
        initUI();
    }

    private void initGrafo() {
        this.grafo = MapaData.crearMapa();
        this.lineas = MapaData.crearLineas(grafo);
    }

    private void initUI() {
        setTitle("Techopolis Transit System");
        setSize(1100, 650);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panelGrafo = new PanelGrafo(grafo, lineas);
        panelControles = new PanelControles(grafo, lineas, panelGrafo, this);
        panelGrafo.setMainFrame(this);

        labelEstado = new JLabel("  Listo - Selecciona un algoritmo para ejecutar", SwingConstants.LEFT);
        labelEstado.setPreferredSize(new Dimension(1100, 25));
        labelEstado.setBackground(new Color(0x2d, 0x2d, 0x2d));
        labelEstado.setForeground(Color.WHITE);
        labelEstado.setOpaque(true);

        setLayout(new BorderLayout());
        add(panelGrafo, BorderLayout.CENTER);
        add(panelControles, BorderLayout.EAST);
        add(labelEstado, BorderLayout.SOUTH);
    }

    public void setEstado(String mensaje) {
        labelEstado.setText("  " + mensaje);
    }

    public void actualizarCombosDesdeMapa() {
        panelControles.sincronizarCombos(panelGrafo.getEstacionOrigen(), panelGrafo.getEstacionDestino());
    }

    public PanelGrafo getPanelGrafo() {
        return panelGrafo;
    }

    public Grafo getGrafo() {
        return grafo;
    }
}
