package com.techopolis.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class LineaTransporte {

    private String nombre;
    private Color color;
    private List<Estacion> estaciones;
    private String codigo;

    public LineaTransporte(String nombre, Color color, List<Estacion> estaciones, String codigo) {
        this.nombre = nombre;
        this.color = color;
        this.estaciones = estaciones;
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Color getColor() {
        return color;
    }

    public List<Estacion> getEstaciones() {
        return estaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean contieneRuta(Estacion a, Estacion b) {
        for (int i = 0; i < estaciones.size() - 1; i++) {
            Estacion e1 = estaciones.get(i);
            Estacion e2 = estaciones.get(i + 1);
            if ((e1.equals(a) && e2.equals(b)) || (e1.equals(b) && e2.equals(a))) {
                return true;
            }
        }
        return false;
    }

    public List<Ruta> getRutasDeLinea(Grafo grafo) {
        List<Ruta> rutas = new ArrayList<>();
        for (int i = 0; i < estaciones.size() - 1; i++) {
            Estacion e1 = estaciones.get(i);
            Estacion e2 = estaciones.get(i + 1);
            for (Ruta r : grafo.getVecinos(e1)) {
                if (r.getDestino().equals(e2)) {
                    rutas.add(r);
                    break;
                }
            }
        }
        return rutas;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
