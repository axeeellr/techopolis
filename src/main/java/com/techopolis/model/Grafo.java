package com.techopolis.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {

    private List<Estacion> estaciones;
    private List<Ruta> rutas;
    private Map<Estacion, List<Ruta>> listaAdyacencia;

    public Grafo() {
        this.estaciones = new ArrayList<>();
        this.rutas = new ArrayList<>();
        this.listaAdyacencia = new HashMap<>();
    }

    public void agregarEstacion(Estacion e) {
        if (!estaciones.contains(e)) {
            estaciones.add(e);
            listaAdyacencia.put(e, new ArrayList<>());
        }
    }

    public void agregarRuta(Estacion origen, Estacion destino, int peso) {
        Ruta rutaAB = new Ruta(origen, destino, peso);
        Ruta rutaBA = new Ruta(destino, origen, peso);
        rutas.add(rutaAB);
        listaAdyacencia.get(origen).add(rutaAB);
        listaAdyacencia.get(destino).add(rutaBA);
    }

    public List<Ruta> getVecinos(Estacion e) {
        return listaAdyacencia.getOrDefault(e, new ArrayList<>());
    }

    public Estacion getEstacionPorId(String id) {
        for (Estacion e : estaciones) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    public Estacion getEstacionPorNombre(String nombre) {
        for (Estacion e : estaciones) {
            if (e.getNombre().equals(nombre)) {
                return e;
            }
        }
        return null;
    }

    public List<Estacion> getEstaciones() {
        return estaciones;
    }

    public List<Ruta> getRutas() {
        return rutas;
    }

    public boolean existeConexion(Estacion a, Estacion b) {
        for (Ruta r : listaAdyacencia.getOrDefault(a, new ArrayList<>())) {
            if (r.getDestino().equals(b)) {
                return true;
            }
        }
        return false;
    }

    public void actualizarPeso(Estacion origen, Estacion destino, int nuevoPeso) {
        for (Ruta r : listaAdyacencia.getOrDefault(origen, new ArrayList<>())) {
            if (r.getDestino().equals(destino)) {
                r.setPeso(nuevoPeso);
            }
        }
        for (Ruta r : listaAdyacencia.getOrDefault(destino, new ArrayList<>())) {
            if (r.getDestino().equals(origen)) {
                r.setPeso(nuevoPeso);
            }
        }
        for (Ruta r : rutas) {
            if ((r.getOrigen().equals(origen) && r.getDestino().equals(destino))
                    || (r.getOrigen().equals(destino) && r.getDestino().equals(origen))) {
                r.setPeso(nuevoPeso);
            }
        }
    }
}
