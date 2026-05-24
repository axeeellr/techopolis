package com.techopolis.algorithm;

import com.techopolis.model.Estacion;
import com.techopolis.model.Ruta;

import java.util.List;

public class ResultadoDijkstra {

    private List<Estacion> camino;
    private int tiempoTotal;
    private List<Ruta> aristasDelCamino;
    private boolean encontrado;
    private String descripcion;

    public ResultadoDijkstra(List<Estacion> camino, int tiempoTotal, List<Ruta> aristasDelCamino, boolean encontrado, String descripcion) {
        this.camino = camino;
        this.tiempoTotal = tiempoTotal;
        this.aristasDelCamino = aristasDelCamino;
        this.encontrado = encontrado;
        this.descripcion = descripcion;
    }

    public List<Estacion> getCamino() {
        return camino;
    }

    public int getTiempoTotal() {
        return tiempoTotal;
    }

    public List<Ruta> getAristasDelCamino() {
        return aristasDelCamino;
    }

    public boolean isEncontrado() {
        return encontrado;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
