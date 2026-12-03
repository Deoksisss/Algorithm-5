package ru.chelgu.alg5.algorithms;

import ru.chelgu.alg5.model.Edge;
import ru.chelgu.alg5.model.EdgeVisual;
import ru.chelgu.alg5.model.Graph;
import ru.chelgu.alg5.model.NodeVisual;
import ru.chelgu.alg5.model.Step;
import ru.chelgu.alg5.model.Vertex;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Вспомогательные функции для построения пошаговых снимков алгоритмов. */
public final class StepSupport {
    private StepSupport() {
    }

    public static String num(double value) {
        if (Math.abs(value - Math.rint(value)) < 1.0e-9) {
            return Long.toString(Math.round(value));
        }
        return String.format(Locale.ROOT, "%.2f", value);
    }

    public static String edgeName(Edge edge) {
        return edge.getFrom() + " — " + edge.getTo();
    }

    public static String arrow(Edge edge) {
        return edge.getFrom() + " → " + edge.getTo();
    }

    public static Map<String, NodeVisual> nodes(Graph graph) {
        Map<String, NodeVisual> map = new LinkedHashMap<>();
        for (Vertex vertex : graph.getVertices()) {
            map.put(vertex.getId(), NodeVisual.NORMAL);
        }
        return map;
    }

    public static Map<String, EdgeVisual> edges(Graph graph) {
        Map<String, EdgeVisual> map = new LinkedHashMap<>();
        for (Edge edge : graph.getEdges()) {
            map.put(edge.key(), EdgeVisual.NORMAL);
        }
        return map;
    }

    public static List<Graph.Incident> neighbours(Graph graph, String id) {
        List<Graph.Incident> list = new ArrayList<>(graph.outgoing(id));
        list.sort(Comparator
                .comparing(Graph.Incident::neighbor)
                .thenComparing(incident -> incident.edge().key()));
        return list;
    }

    public static List<Graph.Incident> allNeighbours(Graph graph, String id) {
        List<Graph.Incident> list = new ArrayList<>(graph.incident(id));
        list.sort(Comparator
                .comparing(Graph.Incident::neighbor)
                .thenComparing(incident -> incident.edge().key()));
        return list;
    }

    public static String joined(Iterable<String> values) {
        StringBuilder builder = new StringBuilder();
        for (String value : values) {
            if (builder.length() > 0) {
                builder.append(" → ");
            }
            builder.append(value);
        }
        return builder.toString();
    }

    public static Step.Builder base(String title, String description, int codeLine) {
        return Step.builder()
                .title(title)
                .description(description)
                .codeLine(codeLine);
    }

    public static void apply(Map<String, NodeVisual> nodes, String id, NodeVisual visual) {
        if (id != null && nodes.containsKey(id)) {
            nodes.put(id, visual);
        }
    }

    public static void apply(Map<String, EdgeVisual> edges, String key, EdgeVisual visual) {
        if (key != null && edges.containsKey(key)) {
            edges.put(key, visual);
        }
    }

    public static String distances(Map<String, Double> distance) {
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, Double> entry : distance.entrySet()) {
            if (builder.length() > 0) {
                builder.append(" · ");
            }
            builder.append(entry.getKey()).append('=')
                    .append(entry.getValue().isInfinite() ? "∞" : num(entry.getValue()));
        }
        return builder.toString();
    }

    public static String queue(Iterable<String> values) {
        List<String> list = new ArrayList<>();
        values.forEach(list::add);
        return list.isEmpty() ? "∅" : "[" + String.join(", ", list) + "]";
    }
}
