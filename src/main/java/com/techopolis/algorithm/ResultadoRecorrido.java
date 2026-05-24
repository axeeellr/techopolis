package com.techopolis.algorithm;

import com.techopolis.model.Estacion;
import com.techopolis.model.Ruta;

import java.util.List;

public class ResultadoRecorrido {

    private List<Estacion> ordenVisita;
    private List<Ruta> aristasUsadas;
    private String descripcion;

    public ResultadoRecorrido(List<Estacion> ordenVisita, List<Ruta> aristasUsadas, String descripcion) {
        this.ordenVisita = ordenVisita;
        this.aristasUsadas = aristasUsadas;
        this.descripcion = descripcion;
    }

    public List<Estacion> getOrdenVisita() {
        return ordenVisita;
    }

    public List<Ruta> getAristasUsadas() {
        return aristasUsadas;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
