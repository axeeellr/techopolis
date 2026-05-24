# Techópolis Transit System

A desktop application that simulates a public transport network using graph data structures. Built with Java Swing.

![Java](https://img.shields.io/badge/Java-17+-orange) ![Swing](https://img.shields.io/badge/UI-Java%20Swing-blue) ![Maven](https://img.shields.io/badge/Build-Maven-red)

---

## What it does

The app models a city called Techópolis with 10 stations connected by weighted routes (travel time in minutes). Users can explore the network visually and run graph algorithms directly on the map.

**Features:**
- **BFS** — explores all reachable stations from an origin in breadth-first order
- **DFS** — same but depth-first, producing a different traversal order
- **Dijkstra** — finds the shortest path (in time) between two stations
- **Live weight editing** — change any route's travel time and see results update instantly
- **Visual map** — color-coded transit lines with a city grid background, legends and route weights displayed on the map

---

## Tech stack

- Java 17
- Java Swing (UI)
- Maven (build)
- No external graph libraries — all data structures and algorithms implemented from scratch

---

## Project structure

```
src/main/java/com/techopolis/
├── Main.java
├── model/
│   ├── Estacion.java
│   ├── Ruta.java
│   ├── Grafo.java
│   └── LineaTransporte.java
├── algorithm/
│   ├── BFS.java
│   ├── DFS.java
│   ├── Dijkstra.java
│   ├── ResultadoRecorrido.java
│   └── ResultadoDijkstra.java
├── data/
│   └── MapaData.java
└── ui/
    ├── MainFrame.java
    ├── PanelGrafo.java
    └── PanelControles.java
```

---

## Running the app

**Option A — JAR file (recommended)**

Download `TechopolisTransit.jar` from the releases section and double-click it. Requires Java 17+.

**Option B — Build from source**

```bash
git clone https://github.com/YOUR_USERNAME/TechopolisTransit.git
cd TechopolisTransit
mvn clean package
java -jar target/TechopolisTransit.jar
```

---

## How to use

1. Select an origin station from the dropdown or click any node on the map
2. For Dijkstra, also select a destination station
3. Press BFS, DFS or Shortest Path to run the algorithm
4. Results are highlighted on the map and described in the result panel
5. Use the weight editor to simulate traffic changes on any route

---

## Transit lines

| Line | Color | Route |
|------|-------|-------|
| Norte-Sur | Red | Terminal Central → Parque Norte → Mercado Central → Estadio |
| Universitaria | Blue | Terminal Central → Universidad → Hospital General → Aeropuerto |
| Circular | Green | Plaza Mayor → Zona Industrial → Centro Comercial → Aeropuerto |
| Transversal | Yellow | Parque Norte → Plaza Mayor → Universidad → Centro Comercial |

---

## Academic context

This is a university project. All algorithms and data structures were implemented manually without relying on external libraries.

---

## License

MIT