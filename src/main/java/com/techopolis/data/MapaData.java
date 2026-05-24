package com.techopolis.data;

import com.techopolis.model.Estacion;
import com.techopolis.model.Grafo;
import com.techopolis.model.LineaTransporte;
import com.techopolis.model.Ruta;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MapaData {

    public static Grafo crearMapa() {
        Grafo grafo = new Grafo();

        Estacion A = new Estacion("A", "Terminal Central", 375, 50);
        Estacion B = new Estacion("B", "Parque Norte", 200, 150);
        Estacion C = new Estacion("C", "Universidad", 550, 150);
        Estacion D = new Estacion("D", "Mercado Central", 100, 300);
        Estacion E = new Estacion("E", "Plaza Mayor", 300, 280);
        Estacion F = new Estacion("F", "Hospital General", 480, 280);
        Estacion G = new Estacion("G", "Estadio", 150, 430);
        Estacion H = new Estacion("H", "Centro Comercial", 400, 430);
        Estacion I = new Estacion("I", "Aeropuerto", 620, 380);
        Estacion J = new Estacion("J", "Zona Industrial", 250, 440);

        grafo.agregarEstacion(A);
        grafo.agregarEstacion(B);
        grafo.agregarEstacion(C);
        grafo.agregarEstacion(D);
        grafo.agregarEstacion(E);
        grafo.agregarEstacion(F);
        grafo.agregarEstacion(G);
        grafo.agregarEstacion(H);
        grafo.agregarEstacion(I);
        grafo.agregarEstacion(J);

        grafo.agregarRuta(A, B, 8);
        grafo.agregarRuta(A, C, 10);
        grafo.agregarRuta(B, D, 12);
        grafo.agregarRuta(B, E, 7);
        grafo.agregarRuta(C, E, 9);
        grafo.agregarRuta(C, F, 6);
        grafo.agregarRuta(D, G, 5);
        grafo.agregarRuta(D, E, 14);
        grafo.agregarRuta(E, F, 11);
        grafo.agregarRuta(E, H, 8);
        grafo.agregarRuta(E, J, 13);
        grafo.agregarRuta(F, I, 7);
        grafo.agregarRuta(G, J, 6);
        grafo.agregarRuta(H, I, 9);
        grafo.agregarRuta(H, J, 4);
        grafo.agregarRuta(I, C, 15);

        return grafo;
    }

    public static List<LineaTransporte> crearLineas(Grafo grafo) {
        List<LineaTransporte> lineas = new ArrayList<>();

        Estacion A = grafo.getEstacionPorId("A");
        Estacion B = grafo.getEstacionPorId("B");
        Estacion C = grafo.getEstacionPorId("C");
        Estacion D = grafo.getEstacionPorId("D");
        Estacion E = grafo.getEstacionPorId("E");
        Estacion F = grafo.getEstacionPorId("F");
        Estacion G = grafo.getEstacionPorId("G");
        Estacion H = grafo.getEstacionPorId("H");
        Estacion I = grafo.getEstacionPorId("I");
        Estacion J = grafo.getEstacionPorId("J");

        lineas.add(new LineaTransporte("Línea Norte-Sur", new Color(0xE3001B),
                Arrays.asList(A, B, D, G, J), "L1"));

        lineas.add(new LineaTransporte("Línea Universitaria", new Color(0x0067A5),
                Arrays.asList(A, C, F, I, C), "L2"));

        lineas.add(new LineaTransporte("Línea Circular", new Color(0x00A550),
                Arrays.asList(E, H, J, E, H, I), "L3"));

        lineas.add(new LineaTransporte("Línea Transversal", new Color(0xF7A800),
                Arrays.asList(D, E, F, C, E, B), "L4"));

        return lineas;
    }
}
