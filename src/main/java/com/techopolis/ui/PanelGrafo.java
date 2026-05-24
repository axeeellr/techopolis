package com.techopolis.ui;

import com.techopolis.algorithm.ResultadoDijkstra;
import com.techopolis.algorithm.ResultadoRecorrido;
import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.LineaTransporte;
import com.techopolis.model.Ruta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class PanelGrafo extends JPanel {

    private static final Color COLOR_FONDO = new Color(0xe8, 0xe0, 0xd8);
    private static final Color COLOR_CALLE_BORDE = new Color(0xd4, 0xcc, 0xc4);
    private static final Color COLOR_CALLE = Color.WHITE;
    private static final Color COLOR_AVENIDA = new Color(0xf5, 0xf0, 0xe8);
    private static final Color COLOR_MANZANA = new Color(0xdd, 0xd5, 0xc8);
    private static final Color COLOR_MANZANA_VERDE = new Color(0xc8, 0xd4, 0xb8);
    private static final Color COLOR_INTERSECCION = new Color(0xcc, 0xcc, 0xcc);

    private static final Color COLOR_ARISTA_SIN_LINEA = new Color(0x88, 0x88, 0x88);

    private static final Color COLOR_ARISTA_RESALTADA = new Color(0xFF, 0xD7, 0x00);
    private static final Color COLOR_ESTADO_VISITADO = new Color(0x50, 0xC8, 0x78);
    private static final Color COLOR_ESTADO_DIJKSTRA = new Color(0xFF, 0x8C, 0x00);
    private static final Color COLOR_ESTADO_ORIGEN = new Color(0x00, 0xFF, 0xFF);
    private static final Color COLOR_ESTADO_DESTINO = new Color(0xFF, 0x44, 0x44);

    private static final int MAPA_ANCHO = 750;
    private static final int MAPA_ALTO = 550;
    private static final int RADIO_NODO_SIMPLE = 18;
    private static final int RADIO_NODO_INTERCAMBIO = 22;
    private static final int RADIO_INTERIOR = 13;
    private static final int GROSOR_ARISTA = 5;
    private static final int GROSOR_ARISTA_RESALTADA = 8;

    private final Grafo grafo;
    private final List<LineaTransporte> lineas;
    private MainFrame mainFrame;

    private ResultadoRecorrido resultadoRecorrido;
    private ResultadoDijkstra resultadoDijkstra;
    private Estacion estacionOrigen;
    private Estacion estacionDestino;

    private boolean seleccionandoOrigen = true;
    private float pulsePhase = 0f;
    private Timer pulseTimer;

    public PanelGrafo(Grafo grafo, List<LineaTransporte> lineas) {
        this.grafo = grafo;
        this.lineas = lineas;
        setPreferredSize(new Dimension(800, 550));
        setBackground(COLOR_FONDO);
        initListeners();
        initPulseTimer();
    }

    private void initPulseTimer() {
        pulseTimer = new Timer(50, e -> {
            pulsePhase += 0.3f;
            if (resultadoRecorrido == null && resultadoDijkstra == null) {
                repaint();
            }
        });
        pulseTimer.start();
    }

    public void setMainFrame(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    private void initListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Estacion clickeada = detectarNodo(e.getX(), e.getY());
                if (clickeada != null) {
                    if (seleccionandoOrigen) {
                        setEstacionOrigen(clickeada);
                        seleccionandoOrigen = false;
                        if (mainFrame != null) {
                            mainFrame.actualizarCombosDesdeMapa();
                            mainFrame.setEstado("Origen: " + clickeada.getNombre() + " - Selecciona destino en el mapa o combo");
                        }
                    } else {
                        setEstacionDestino(clickeada);
                        seleccionandoOrigen = true;
                        if (mainFrame != null) {
                            mainFrame.actualizarCombosDesdeMapa();
                            mainFrame.setEstado("Destino: " + clickeada.getNombre() + " - Listo para ejecutar algoritmo");
                        }
                    }
                    repaint();
                }
            }
        });
    }

    private Estacion detectarNodo(int mouseX, int mouseY) {
        int offsetX = (getWidth() - MAPA_ANCHO) / 2;
        int offsetY = (getHeight() - MAPA_ALTO) / 2;
        for (Estacion estacion : grafo.getEstaciones()) {
            Ellipse2D circulo = new Ellipse2D.Double(
                    estacion.getX() + offsetX - RADIO_NODO_INTERCAMBIO,
                    estacion.getY() + offsetY - RADIO_NODO_INTERCAMBIO,
                    RADIO_NODO_INTERCAMBIO * 2, RADIO_NODO_INTERCAMBIO * 2
            );
            if (circulo.contains(mouseX, mouseY)) {
                return estacion;
            }
        }
        return null;
    }

    private List<LineaTransporte> getLineasDeRuta(Estacion origen, Estacion destino) {
        List<LineaTransporte> resultado = new ArrayList<>();
        for (LineaTransporte linea : lineas) {
            if (linea.contieneRuta(origen, destino)) {
                resultado.add(linea);
            }
        }
        return resultado;
    }

    private List<Color> getLineasDeEstacion(Estacion estacion) {
        List<Color> resultado = new ArrayList<>();
        for (LineaTransporte linea : lineas) {
            for (int i = 0; i < linea.getEstaciones().size() - 1; i++) {
                Estacion e1 = linea.getEstaciones().get(i);
                Estacion e2 = linea.getEstaciones().get(i + 1);
                if (e1.equals(estacion) || e2.equals(estacion)) {
                    if (!resultado.contains(linea.getColor())) {
                        resultado.add(linea.getColor());
                    }
                    break;
                }
            }
        }
        return resultado;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        dibujarFondoMapa(g2d);

        int offsetX = (getWidth() - MAPA_ANCHO) / 2;
        int offsetY = (getHeight() - MAPA_ALTO) / 2;
        g2d.translate(offsetX, offsetY);

        dibujarAristas(g2d);
        dibujarNodos(g2d);
        g2d.translate(-offsetX, -offsetY);
        dibujarTitulo(g2d);
        dibujarLeyenda(g2d);
        dibujarEscala(g2d);
    }

    private void dibujarAristas(Graphics2D g2d) {
        List<Ruta> rutas = grafo.getRutas();

        for (Ruta ruta : rutas) {
            Estacion origen = ruta.getOrigen();
            Estacion destino = ruta.getDestino();

            boolean esResaltada = false;
            if (resultadoDijkstra != null && resultadoDijkstra.isEncontrado()) {
                for (Ruta r : resultadoDijkstra.getAristasDelCamino()) {
                    if (rutasCoinciden(ruta, r)) {
                        esResaltada = true;
                        break;
                    }
                }
            }
            if (!esResaltada && resultadoRecorrido != null) {
                for (Ruta r : resultadoRecorrido.getAristasUsadas()) {
                    if (rutasCoinciden(ruta, r)) {
                        esResaltada = true;
                        break;
                    }
                }
            }

            List<LineaTransporte> lineasRuta = getLineasDeRuta(origen, destino);
            int dx = destino.getX() - origen.getX();
            int dy = destino.getY() - origen.getY();
            double len = Math.sqrt(dx * dx + dy * dy);
            if (len == 0) continue;
            double nx = -dy / len;
            double ny = dx / len;

            if (lineasRuta.size() == 2) {
                double desplazamiento = 3;
                for (LineaTransporte linea : lineasRuta) {
                    int sign = lineasRuta.indexOf(linea) == 0 ? -1 : 1;
                    int x1 = origen.getX() + (int) (nx * desplazamiento * sign);
                    int y1 = origen.getY() + (int) (ny * desplazamiento * sign);
                    int x2 = destino.getX() + (int) (nx * desplazamiento * sign);
                    int y2 = destino.getY() + (int) (ny * desplazamiento * sign);
                    g2d.setColor(linea.getColor());
                    g2d.setStroke(new BasicStroke(GROSOR_ARISTA));
                    g2d.drawLine(x1, y1, x2, y2);
                    g2d.setColor(new Color(255, 255, 255, 180));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawLine(x1, y1, x2, y2);
                }
            } else if (lineasRuta.size() == 1) {
                Color lineaColor = lineasRuta.get(0).getColor();
                g2d.setColor(lineaColor);
                g2d.setStroke(new BasicStroke(GROSOR_ARISTA));
                g2d.drawLine(origen.getX(), origen.getY(), destino.getX(), destino.getY());
                g2d.setColor(new Color(255, 255, 255, 180));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawLine(origen.getX(), origen.getY(), destino.getX(), destino.getY());
            } else {
                g2d.setColor(COLOR_ARISTA_SIN_LINEA);
                g2d.setStroke(new BasicStroke(GROSOR_ARISTA));
                g2d.drawLine(origen.getX(), origen.getY(), destino.getX(), destino.getY());
                g2d.setColor(new Color(255, 255, 255, 180));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawLine(origen.getX(), origen.getY(), destino.getX(), destino.getY());
            }

            if (esResaltada) {
                g2d.setColor(COLOR_ARISTA_RESALTADA);
                g2d.setStroke(new BasicStroke(GROSOR_ARISTA_RESALTADA));
                g2d.drawLine(origen.getX(), origen.getY(), destino.getX(), destino.getY());
            }

            int puntoMedioX = (origen.getX() + destino.getX()) / 2;
            int puntoMedioY = (origen.getY() + destino.getY()) / 2;

            Font fontPeso = g2d.getFont().deriveFont(Font.BOLD, 10f);
            g2d.setFont(fontPeso);
            FontMetrics fm = g2d.getFontMetrics();
            String textoPeso = String.valueOf(ruta.getPeso());
            int anchoTexto = fm.stringWidth(textoPeso);
            int padX = 6, padY = 3;
            int rx = puntoMedioX - anchoTexto / 2 - padX;
            int ry = puntoMedioY - fm.getAscent() - padY;
            int rw = anchoTexto + padX * 2;
            int rh = fm.getHeight() + padY * 2;

            g2d.setColor(Color.WHITE);
            g2d.fillRoundRect(rx, ry, rw, rh, 8, 8);
            g2d.setColor(new Color(0x99, 0x99, 0x99));
            g2d.setStroke(new BasicStroke(1));
            g2d.drawRoundRect(rx, ry, rw, rh, 8, 8);
            g2d.setColor(Color.BLACK);
            g2d.drawString(textoPeso, puntoMedioX - anchoTexto / 2, puntoMedioY);
        }
    }

    private boolean rutasCoinciden(Ruta a, Ruta b) {
        return (a.getOrigen().equals(b.getOrigen()) && a.getDestino().equals(b.getDestino()))
                || (a.getOrigen().equals(b.getDestino()) && a.getDestino().equals(b.getOrigen()));
    }

    private void dibujarNodos(Graphics2D g2d) {
        Set<Estacion> visitadosBFS_DFS = new HashSet<>();
        if (resultadoRecorrido != null) {
            visitadosBFS_DFS.addAll(resultadoRecorrido.getOrdenVisita());
        }

        Set<Estacion> caminoDijkstra = new HashSet<>();
        if (resultadoDijkstra != null && resultadoDijkstra.isEncontrado()) {
            caminoDijkstra.addAll(resultadoDijkstra.getCamino());
        }

        boolean idle = resultadoRecorrido == null && resultadoDijkstra == null;
        float radioPulso = idle ? (float) (13 + 2 * Math.sin(pulsePhase)) : RADIO_INTERIOR;

        for (Estacion estacion : grafo.getEstaciones()) {
            int cx = estacion.getX();
            int cy = estacion.getY();

            List<Color> lineas = getLineasDeEstacion(estacion);
            boolean esIntercambio = lineas.size() > 1;
            int radioExt = esIntercambio ? RADIO_NODO_INTERCAMBIO : RADIO_NODO_SIMPLE;

            boolean esOrigen = estacionOrigen != null && estacion.equals(estacionOrigen);
            boolean esDestino = estacionDestino != null && estacion.equals(estacionDestino);
            boolean esDijkstra = caminoDijkstra.contains(estacion);
            boolean esVisitado = visitadosBFS_DFS.contains(estacion);

            Composite original = g2d.getComposite();
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
            g2d.setColor(new Color(0x88, 0x88, 0x88));
            g2d.fillOval(cx - radioExt + 2, cy - radioExt + 2, radioExt * 2, radioExt * 2);
            g2d.setComposite(original);

            if (esOrigen) {
                dibujarEstrella8(g2d, cx, cy, radioExt + 6, COLOR_ESTADO_ORIGEN);
            } else if (esDestino) {
                dibujarEstrella8(g2d, cx, cy, radioExt + 6, COLOR_ESTADO_DESTINO);
            }

            g2d.setColor(Color.WHITE);
            g2d.fillOval(cx - radioExt, cy - radioExt, radioExt * 2, radioExt * 2);

            int rInterior = idle ? (int) radioPulso : RADIO_INTERIOR;

            if (esIntercambio) {
                dibujarSectores(g2d, cx, cy, rInterior, lineas);
            } else if (!lineas.isEmpty()) {
                g2d.setColor(lineas.get(0));
                g2d.fillOval(cx - rInterior, cy - rInterior, rInterior * 2, rInterior * 2);
            }

            if (!esOrigen && !esDestino) {
                if (esDijkstra) {
                    g2d.setColor(COLOR_ESTADO_DIJKSTRA);
                    g2d.fillOval(cx - rInterior, cy - rInterior, rInterior * 2, rInterior * 2);
                } else if (esVisitado) {
                    g2d.setColor(COLOR_ESTADO_VISITADO);
                    g2d.fillOval(cx - rInterior, cy - rInterior, rInterior * 2, rInterior * 2);
                }
            }

            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawOval(cx - radioExt, cy - radioExt, radioExt * 2, radioExt * 2);

            Font fontNodo = g2d.getFont().deriveFont(Font.BOLD, 11f);
            g2d.setFont(fontNodo);
            FontMetrics fm = g2d.getFontMetrics();
            String texto = estacion.getNombre();
            int anchoTexto = fm.stringWidth(texto);
            int yTexto = cy + radioExt + fm.getAscent() + 4;
            int padX = 4, padY = 2;
            int bgW = anchoTexto + padX * 2;
            int bgH = fm.getHeight() + padY * 2;
            int bgX = cx - bgW / 2;
            int bgY = yTexto - fm.getAscent() - padY;

            g2d.setColor(new Color(255, 255, 255, 200));
            g2d.fillRect(bgX, bgY, bgW, bgH);
            g2d.setColor(new Color(0x33, 0x33, 0x33));
            g2d.drawString(texto, bgX + padX, yTexto);
        }
    }

    private void dibujarSectores(Graphics2D g2d, int cx, int cy, int radio, List<Color> colores) {
        int n = colores.size();
        double anguloSector = 2 * Math.PI / n;
        for (int i = 0; i < n; i++) {
            double startAngle = i * anguloSector - Math.PI / 2;
            double endAngle = (i + 1) * anguloSector - Math.PI / 2;
            GeneralPath sector = new GeneralPath();
            sector.moveTo(cx, cy);
            int res = 20;
            for (int s = 0; s <= res; s++) {
                double a = startAngle + (endAngle - startAngle) * s / res;
                sector.lineTo(cx + radio * Math.cos(a), cy + radio * Math.sin(a));
            }
            sector.closePath();
            g2d.setColor(colores.get(i));
            g2d.fill(sector);
        }
    }

    private void dibujarEstrella8(Graphics2D g2d, int cx, int cy, int radio, Color color) {
        GeneralPath estrella = new GeneralPath();
        for (int i = 0; i < 16; i++) {
            double angulo = i * Math.PI / 8 - Math.PI / 2;
            int r = i % 2 == 0 ? radio : radio / 2;
            double x = cx + r * Math.cos(angulo);
            double y = cy + r * Math.sin(angulo);
            if (i == 0) estrella.moveTo(x, y);
            else estrella.lineTo(x, y);
        }
        estrella.closePath();
        g2d.setColor(color);
        g2d.fill(estrella);
    }

    public void setResultadoRecorrido(ResultadoRecorrido r) {
        this.resultadoRecorrido = r;
        this.resultadoDijkstra = null;
    }

    public void setResultadoDijkstra(ResultadoDijkstra r) {
        this.resultadoDijkstra = r;
        this.resultadoRecorrido = null;
    }

    public void limpiarResultado() {
        this.resultadoRecorrido = null;
        this.resultadoDijkstra = null;
    }

    public void resetSeleccion() {
        this.estacionOrigen = null;
        this.estacionDestino = null;
        this.seleccionandoOrigen = true;
    }

    public void setEstacionOrigen(Estacion e) {
        this.estacionOrigen = e;
    }

    public void setEstacionDestino(Estacion e) {
        this.estacionDestino = e;
    }

    public Estacion getEstacionOrigen() {
        return estacionOrigen;
    }

    public Estacion getEstacionDestino() {
        return estacionDestino;
    }

    private void dibujarTitulo(Graphics2D g2d) {
        int x = 12, y = 18;
        Font fontTitulo = g2d.getFont().deriveFont(Font.BOLD, 16f);
        g2d.setFont(fontTitulo);
        FontMetrics fm = g2d.getFontMetrics();
        String titulo = "TECHOPOLIS TRANSIT";
        g2d.setColor(new Color(0xbb, 0xbb, 0xbb));
        g2d.drawString(titulo, x + 1, y + 1);
        g2d.setColor(new Color(0x33, 0x33, 0x33));
        g2d.drawString(titulo, x, y);

        Font fontSub = g2d.getFont().deriveFont(10f);
        g2d.setFont(fontSub);
        FontMetrics fm2 = g2d.getFontMetrics();
        String sub = "Sistema de Transporte Publico";
        g2d.setColor(new Color(0x77, 0x77, 0x77));
        g2d.drawString(sub, x, y + fm.getHeight() + 4);
    }

    private void dibujarLeyenda(Graphics2D g2d) {
        final int lx = 12, pad = 10, arc = 12;
        final int lineaBarW = 20;

        Font fontTitulo = g2d.getFont().deriveFont(Font.BOLD, 11f);
        g2d.setFont(fontTitulo);
        FontMetrics fmTitulo = g2d.getFontMetrics();

        Font fontNombre = g2d.getFont().deriveFont(Font.BOLD, 10f);
        g2d.setFont(fontNombre);
        FontMetrics fmNombre = g2d.getFontMetrics();

        int maxW = fmTitulo.stringWidth("Lineas de Transito");
        for (LineaTransporte linea : lineas) {
            int w = lineaBarW + 8 + fmNombre.stringWidth(linea.getNombre());
            maxW = Math.max(maxW, w);
        }
        int lw = maxW + pad * 2;
        int lh = fmTitulo.getHeight() + 8 + lineas.size() * (fmNombre.getHeight() + 2) + 10;

        final int ly = getHeight() - lh - 10;

        Composite original = g2d.getComposite();
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.92f));
        g2d.setColor(Color.WHITE);
        g2d.fillRoundRect(lx, ly, lw, lh, arc, arc);
        g2d.setComposite(original);
        g2d.setColor(new Color(0xbb, 0xbb, 0xbb));
        g2d.setStroke(new BasicStroke(1));
        g2d.drawRoundRect(lx, ly, lw, lh, arc, arc);

        int y = ly + pad;
        g2d.setFont(fontTitulo);
        g2d.setColor(new Color(0x33, 0x33, 0x33));
        g2d.drawString("Lineas de Transito", lx + pad, y + fmTitulo.getAscent());
        y += fmTitulo.getHeight() + 4;

        for (LineaTransporte linea : lineas) {
            g2d.setColor(linea.getColor());
            g2d.setStroke(new BasicStroke(4));
            g2d.drawLine(lx + pad, y + fmNombre.getAscent() - 2, lx + pad + lineaBarW, y + fmNombre.getAscent() - 2);

            g2d.setFont(fontNombre);
            g2d.setColor(new Color(0x33, 0x33, 0x33));
            g2d.drawString(linea.getNombre(), lx + pad + lineaBarW + 8, y + fmNombre.getAscent());
            y += fmNombre.getHeight() + 2;
        }
    }

    private void dibujarEscala(Graphics2D g2d) {
        int x = getWidth() - 200, y = getHeight() - 16;
        int scaleLen = 50;

        g2d.setColor(new Color(0x66, 0x66, 0x66));
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.drawLine(x, y, x + scaleLen, y);
        g2d.drawLine(x, y - 4, x, y + 4);
        g2d.drawLine(x + scaleLen, y - 4, x + scaleLen, y + 4);

        Font fontEsc = g2d.getFont().deriveFont(9f);
        g2d.setFont(fontEsc);
        FontMetrics fm = g2d.getFontMetrics();
        String texto = "1 min = 1 unidad de tiempo";
        g2d.setColor(new Color(0x77, 0x77, 0x77));
        int tw = fm.stringWidth(texto);
        g2d.drawString(texto, x + scaleLen + 8, y + fm.getAscent() - 2);
    }

    private void dibujarFondoMapa(Graphics2D g2d) {
        g2d.setColor(COLOR_FONDO);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        int offsetX = (getWidth() - MAPA_ANCHO) / 2;
        int offsetY = (getHeight() - MAPA_ALTO) / 2;

        g2d.translate(offsetX, offsetY);

        Random rng = new Random(42);
        final int STEP = 80;
        final int MARGIN = 40;

        int[] vStreets = new int[(MAPA_ANCHO - 2 * MARGIN) / STEP + 1];
        int vi = 0;
        for (int x = MARGIN; x <= MAPA_ANCHO - MARGIN; x += STEP) vStreets[vi++] = x;

        int[] hStreets = new int[(MAPA_ALTO - 2 * MARGIN) / STEP + 1];
        int hi = 0;
        for (int y = MARGIN; y <= MAPA_ALTO - MARGIN; y += STEP) hStreets[hi++] = y;

        for (int i = 0; i < vStreets.length - 1; i++) {
            for (int j = 0; j < hStreets.length - 1; j++) {
                int x1 = vStreets[i], x2 = vStreets[i + 1];
                int y1 = hStreets[j], y2 = hStreets[j + 1];
                g2d.setColor(rng.nextBoolean() && rng.nextInt(5) == 0 ? COLOR_MANZANA_VERDE : COLOR_MANZANA);
                g2d.fillRect(x1 + 4, y1 + 4, x2 - x1 - 8, y2 - y1 - 8);
            }
        }

        g2d.setColor(COLOR_CALLE_BORDE);
        g2d.setStroke(new BasicStroke(8));
        for (int x : vStreets) { g2d.drawLine(x, MARGIN - 4, x, MAPA_ALTO - MARGIN + 4); }
        for (int y : hStreets) { g2d.drawLine(MARGIN - 4, y, MAPA_ANCHO - MARGIN + 4, y); }

        g2d.setStroke(new BasicStroke(10));
        g2d.setColor(COLOR_AVENIDA);
        for (int i = 0; i < vStreets.length; i += 3) {
            g2d.drawLine(vStreets[i], MARGIN - 4, vStreets[i], MAPA_ALTO - MARGIN + 4);
        }
        for (int i = 0; i < hStreets.length; i += 3) {
            g2d.drawLine(MARGIN - 4, hStreets[i], MAPA_ANCHO - MARGIN + 4, hStreets[i]);
        }

        g2d.setStroke(new BasicStroke(6));
        g2d.setColor(COLOR_CALLE);
        for (int i = 0; i < vStreets.length; i++) {
            if (i % 3 != 0) g2d.drawLine(vStreets[i], MARGIN - 4, vStreets[i], MAPA_ALTO - MARGIN + 4);
        }
        for (int i = 0; i < hStreets.length; i++) {
            if (i % 3 != 0) g2d.drawLine(MARGIN - 4, hStreets[i], MAPA_ANCHO - MARGIN + 4, hStreets[i]);
        }

        g2d.setColor(COLOR_INTERSECCION);
        for (int i = 0; i < vStreets.length; i += 3) {
            for (int j = 0; j < hStreets.length; j += 3) {
                g2d.fillOval(vStreets[i] - 4, hStreets[j] - 4, 8, 8);
            }
        }

        g2d.translate(-offsetX, -offsetY);
    }
}
