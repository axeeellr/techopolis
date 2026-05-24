package com.techopolis.algorithm;

import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.Ruta;

import java.util.*;

public class BFS {

    public static ResultadoRecorrido ejecutar(Grafo grafo, Estacion origen) {
        List<Estacion> ordenVisita = new ArrayList<>();
        List<Ruta> aristasUsadas = new ArrayList<>();
        Set<Estacion> visitados = new HashSet<>();
        Queue<Estacion> cola = new LinkedList<>();

        cola.offer(origen);
        visitados.add(origen);
        ordenVisita.add(origen);

        while (!cola.isEmpty()) {
            Estacion actual = cola.poll();
            for (Ruta ruta : grafo.getVecinos(actual)) {
                Estacion vecino = ruta.getDestino();
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    ordenVisita.add(vecino);
                    aristasUsadas.add(ruta);
                    cola.offer(vecino);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("BFS desde ").append(origen.getNombre()).append(": ");
        for (int i = 0; i < ordenVisita.size(); i++) {
            sb.append(ordenVisita.get(i).getNombre());
            if (i < ordenVisita.size() - 1) sb.append(" -> ");
        }
        sb.append(" (").append(ordenVisita.size()).append(" estaciones visitadas)");

        return new ResultadoRecorrido(ordenVisita, aristasUsadas, sb.toString());
    }
}
