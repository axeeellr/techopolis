package com.techopolis.algorithm;

import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.Ruta;

import java.util.*;

public class DFS {

    public static ResultadoRecorrido ejecutar(Grafo grafo, Estacion origen) {
        List<Estacion> ordenVisita = new ArrayList<>();
        List<Ruta> aristasUsadas = new ArrayList<>();
        Set<Estacion> visitados = new HashSet<>();
        Stack<Estacion> pila = new Stack<>();

        pila.push(origen);

        while (!pila.isEmpty()) {
            Estacion actual = pila.pop();
            if (visitados.contains(actual)) continue;

            visitados.add(actual);
            ordenVisita.add(actual);

            List<Ruta> vecinos = grafo.getVecinos(actual);
            for (int i = vecinos.size() - 1; i >= 0; i--) {
                Ruta ruta = vecinos.get(i);
                Estacion vecino = ruta.getDestino();
                if (!visitados.contains(vecino)) {
                    aristasUsadas.add(ruta);
                    pila.push(vecino);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("DFS desde ").append(origen.getNombre()).append(": ");
        for (int i = 0; i < ordenVisita.size(); i++) {
            sb.append(ordenVisita.get(i).getNombre());
            if (i < ordenVisita.size() - 1) sb.append(" -> ");
        }
        sb.append(" (").append(ordenVisita.size()).append(" estaciones visitadas)");

        return new ResultadoRecorrido(ordenVisita, aristasUsadas, sb.toString());
    }
}
