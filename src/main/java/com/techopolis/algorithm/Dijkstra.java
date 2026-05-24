package com.techopolis.algorithm;

import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.Ruta;

import java.util.*;

public class Dijkstra {

    public static ResultadoDijkstra ejecutar(Grafo grafo, Estacion origen, Estacion destino) {
        Map<Estacion, Integer> distancias = new HashMap<>();
        Map<Estacion, Estacion> predecesores = new HashMap<>();
        Set<Estacion> visitados = new HashSet<>();

        for (Estacion e : grafo.getEstaciones()) {
            distancias.put(e, Integer.MAX_VALUE);
        }
        distancias.put(origen, 0);

        PriorityQueue<Map.Entry<Estacion, Integer>> cola = new PriorityQueue<>(
                Comparator.comparingInt(Map.Entry::getValue)
        );
        cola.add(Map.entry(origen, 0));

        while (!cola.isEmpty()) {
            Map.Entry<Estacion, Integer> actualEntry = cola.poll();
            Estacion actual = actualEntry.getKey();

            if (visitados.contains(actual)) continue;
            visitados.add(actual);

            if (actual.equals(destino)) break;

            for (Ruta ruta : grafo.getVecinos(actual)) {
                Estacion vecino = ruta.getDestino();
                if (visitados.contains(vecino)) continue;

                int nuevaDistancia = distancias.get(actual) + ruta.getPeso();
                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                    predecesores.put(vecino, actual);
                    cola.add(Map.entry(vecino, nuevaDistancia));
                }
            }
        }

        if (distancias.get(destino) == Integer.MAX_VALUE) {
            return new ResultadoDijkstra(new ArrayList<>(), 0, new ArrayList<>(), false,
                    "No existe camino desde " + origen.getNombre() + " hasta " + destino.getNombre());
        }

        List<Estacion> camino = new ArrayList<>();
        Estacion actual = destino;
        while (actual != null) {
            camino.add(0, actual);
            actual = predecesores.get(actual);
        }

        List<Ruta> aristasDelCamino = new ArrayList<>();
        for (int i = 0; i < camino.size() - 1; i++) {
            Estacion a = camino.get(i);
            Estacion b = camino.get(i + 1);
            for (Ruta r : grafo.getVecinos(a)) {
                if (r.getDestino().equals(b)) {
                    aristasDelCamino.add(r);
                    break;
                }
            }
        }

        int tiempoTotal = distancias.get(destino);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camino.size(); i++) {
            sb.append(camino.get(i).getId());
            if (i < camino.size() - 1) sb.append(" -> ");
        }
        sb.append(" (").append(tiempoTotal).append(" min)");

        return new ResultadoDijkstra(camino, tiempoTotal, aristasDelCamino, true, sb.toString());
    }
}
