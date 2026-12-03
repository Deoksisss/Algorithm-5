package ru.chelgu.alg5.io;

import ru.chelgu.alg5.model.Edge;
import ru.chelgu.alg5.model.Graph;

/** Демонстрационные графы, доступные из интерфейса одной кнопкой. */
public final class DemoData {
    private DemoData() {
    }

    public static Graph traversal() {
        Graph graph = new Graph("Обход взвешенного графа", false);
        add(graph, "A", 105, 115);
        add(graph, "B", 305, 72);
        add(graph, "C", 315, 285);
        add(graph, "D", 525, 118);
        add(graph, "E", 118, 405);
        add(graph, "F", 350, 490);
        add(graph, "G", 590, 420);
        add(graph, "H", 745, 225);
        edge(graph, "A", "B", 4);
        edge(graph, "A", "C", 7);
        edge(graph, "B", "C", 2);
        edge(graph, "B", "D", 5);
        edge(graph, "C", "D", 3);
        edge(graph, "C", "E", 6);
        edge(graph, "D", "H", 8);
        edge(graph, "E", "F", 3);
        edge(graph, "F", "G", 5);
        edge(graph, "G", "H", 4);
        edge(graph, "D", "G", 2);
        edge(graph, "C", "F", 9);
        return graph;
    }

    public static Graph transport() {
        Graph graph = new Graph("Транспортная сеть", true);
        add(graph, "S", 90, 280);
        add(graph, "A", 270, 120);
        add(graph, "B", 270, 435);
        add(graph, "C", 525, 105);
        add(graph, "D", 525, 325);
        add(graph, "T", 745, 280);
        capacity(graph, "S", "A", 10);
        capacity(graph, "S", "B", 10);
        capacity(graph, "A", "B", 2);
        capacity(graph, "A", "C", 4);
        capacity(graph, "A", "D", 8);
        capacity(graph, "B", "D", 9);
        capacity(graph, "C", "D", 3);
        capacity(graph, "C", "T", 10);
        capacity(graph, "D", "C", 6);
        capacity(graph, "D", "T", 10);
        return graph;
    }

    public static Graph spanningTree() {
        Graph graph = new Graph("Взвешенный граф для МСД", false);
        add(graph, "A", 115, 115);
        add(graph, "B", 320, 80);
        add(graph, "C", 510, 140);
        add(graph, "D", 730, 92);
        add(graph, "E", 195, 380);
        add(graph, "F", 430, 430);
        add(graph, "G", 700, 355);
        edge(graph, "A", "B", 4);
        edge(graph, "A", "C", 3);
        edge(graph, "B", "C", 1);
        edge(graph, "B", "D", 2);
        edge(graph, "C", "D", 4);
        edge(graph, "C", "E", 6);
        edge(graph, "D", "G", 7);
        edge(graph, "E", "F", 2);
        edge(graph, "E", "G", 8);
        edge(graph, "F", "G", 3);
        edge(graph, "C", "F", 5);
        return graph;
    }

    public static Graph shortestPath() {
        Graph graph = new Graph("Граф для поиска кратчайшего пути", true);
        add(graph, "A", 95, 285);
        add(graph, "B", 260, 105);
        add(graph, "C", 280, 425);
        add(graph, "D", 465, 250);
        add(graph, "E", 505, 475);
        add(graph, "F", 675, 135);
        add(graph, "G", 735, 370);
        edge(graph, "A", "B", 4);
        edge(graph, "A", "C", 2);
        edge(graph, "B", "C", 1);
        edge(graph, "B", "D", 5);
        edge(graph, "C", "D", 8);
        edge(graph, "C", "E", 11);
        edge(graph, "D", "E", 2);
        edge(graph, "D", "F", 6);
        edge(graph, "D", "G", 12);
        edge(graph, "E", "G", 3);
        edge(graph, "F", "G", 4);
        return graph;
    }

    private static void add(Graph graph, String id, double x, double y) {
        graph.addVertex(id, x, y);
    }

    private static Edge edge(Graph graph, String from, String to, double weight) {
        return graph.addEdge(from, to, weight, 1);
    }

    private static Edge capacity(Graph graph, String from, String to, double capacity) {
        Edge edge = graph.addEdge(from, to, 0, capacity);
        return edge;
    }
}
