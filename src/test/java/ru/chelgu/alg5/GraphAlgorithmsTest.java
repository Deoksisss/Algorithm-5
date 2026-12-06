package ru.chelgu.alg5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.chelgu.alg5.algorithms.MaxFlowAlgorithms;
import ru.chelgu.alg5.algorithms.MstAlgorithms;
import ru.chelgu.alg5.algorithms.ShortestPathAlgorithms;
import ru.chelgu.alg5.algorithms.TraversalAlgorithms;
import ru.chelgu.alg5.io.DemoData;
import ru.chelgu.alg5.io.GraphIO;
import ru.chelgu.alg5.model.AlgorithmRun;
import ru.chelgu.alg5.model.Edge;
import ru.chelgu.alg5.model.Graph;
import ru.chelgu.alg5.model.Step;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraphAlgorithmsTest {
    @Test
    void bfsAndDfsVisitAllVertices() {
        Graph graph = DemoData.traversal();
        AlgorithmRun bfs = TraversalAlgorithms.run(graph, "A", true);
        AlgorithmRun dfs = TraversalAlgorithms.run(graph, "A", false);

        assertEquals(7, bfs.getResultEdgeKeys().size());
        assertEquals(7, dfs.getResultEdgeKeys().size());
        assertTrue(bfs.getSummary().contains("Посещено 8 из 8"));
        assertTrue(dfs.getSummary().contains("Посещено 8 из 8"));
        assertTrue(bfs.getSummary().contains("A → B → C → D → E → F → G → H"));
        assertTrue(dfs.getSummary().contains("A → B → C → D → G → F → E → H"));
    }

    @Test
    void edmondsKarpFindsMaximumFlowAndMinimumCutValue() {
        AlgorithmRun run = MaxFlowAlgorithms.run(DemoData.transport(), "S", "T");
        assertEquals(19.0, run.getResultValue(), 1.0e-9);
        assertTrue(run.getSummary().contains("равен 19"));
        assertTrue(run.getSummary().contains("Насыщенных дуг: 4"));
    }

    @Test
    void kruskalBuildsMinimumSpanningTree() {
        AlgorithmRun run = MstAlgorithms.run(DemoData.spanningTree());
        assertEquals(16.0, run.getResultValue(), 1.0e-9);
        assertEquals(6, run.getResultEdgeKeys().size());

        Step last = run.getSteps().get(run.getSteps().size() - 1);
        String markedStatus = null;
        for (String[] row : last.getTableRows()) {
            if (row[3].startsWith("→")) {
                markedStatus = row[3];
            }
        }
        assertTrue(markedStatus != null && !markedStatus.contains("ожидает"),
                "final MST table must point at an edge that was actually examined");
    }

    @Test
    void dijkstraFindsShortestPath() {
        AlgorithmRun run = ShortestPathAlgorithms.run(DemoData.shortestPath(), "A", "G");
        assertEquals(14.0, run.getResultValue(), 1.0e-9);
        assertEquals(4, run.getResultEdgeKeys().size());
        assertTrue(run.getSummary().contains("A → B → D → E → G"));
    }

    @Test
    void invalidInputIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> MaxFlowAlgorithms.run(DemoData.transport(), "S", "S"));
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPathAlgorithms.run(DemoData.shortestPath(), "A", "A"));
        Graph negative = new Graph("negative", true);
        negative.addVertex("A", 0, 0);
        negative.addVertex("B", 10, 10);
        negative.addEdge("A", "B", -1, 1);
        assertThrows(IllegalArgumentException.class,
                () -> ShortestPathAlgorithms.run(negative, "A", "B"));
    }

    @Test
    void reverseEdgeRejectsDuplicate() {
        Graph graph = new Graph("reverse", true);
        graph.addVertex("A", 0, 0);
        graph.addVertex("B", 10, 10);
        Edge edge = graph.addEdge("A", "B", 1, 1);
        graph.addEdge("B", "A", 2, 2);

        assertFalse(graph.reverseEdge(edge));
        assertEquals("A", edge.getFrom());
        assertEquals("B", edge.getTo());

        graph.removeEdge(graph.findEdge("B", "A"));
        assertTrue(graph.reverseEdge(edge));
        assertEquals("B", edge.getFrom());
        assertEquals("A", edge.getTo());
    }

    @Test
    void cannotLoseAntiparallelEdgesWhenSwitchingToUndirected() {
        Graph graph = new Graph("orientation", true);
        graph.addVertex("A", 0, 0);
        graph.addVertex("B", 10, 10);
        graph.addEdge("A", "B", 1, 1);
        graph.addEdge("B", "A", 2, 2);

        assertFalse(graph.setDirected(false));
        assertTrue(graph.isDirected());
        assertEquals(2, graph.edgeCount());

        graph.removeEdge(graph.findEdge("B", "A"));
        assertTrue(graph.setDirected(false));
        assertFalse(graph.isDirected());
        assertEquals(1, graph.edgeCount());
    }

    @Test
    void graphAndMatrixRoundTrip(@TempDir Path temp) throws Exception {
        Graph graph = DemoData.transport();
        Path file = temp.resolve("network.graph");
        GraphIO.save(graph, file);
        Graph loaded = GraphIO.load(file);

        assertEquals(graph.vertexCount(), loaded.vertexCount());
        assertEquals(graph.edgeCount(), loaded.edgeCount());
        assertEquals(graph.isDirected(), loaded.isDirected());
        assertEquals(19.0, MaxFlowAlgorithms.run(loaded, "S", "T").getResultValue(), 1.0e-9);

        Path csv = temp.resolve("matrix.csv");
        GraphIO.exportAdjacencyCsv(DemoData.traversal(), csv, false);
        Graph imported = GraphIO.importAdjacencyCsv(csv, false);
        assertEquals(8, imported.vertexCount());
        assertEquals(12, imported.edgeCount());

        Graph capacities = GraphIO.importAdjacencyCsv(Path.of("samples/transport-capacities.csv"), true);
        assertEquals(4.0, capacities.findEdge("A", "C").getCapacity(), 1.0e-9);
        assertEquals(10.0, capacities.findEdge("S", "A").getCapacity(), 1.0e-9);
    }
}
