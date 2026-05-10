package org.example.graphs;

import java.util.ArrayList;
import java.util.List;

public class Experiment {
    private final List<ExperimentResult> results = new ArrayList<>();

    public void runTraversals(Graph graph) {
        int startVertex = 1;

        long bfsStart = System.nanoTime();
        List<Integer> bfsOrder = graph.bfs(startVertex);
        long bfsEnd = System.nanoTime();

        long dfsStart = System.nanoTime();
        List<Integer> dfsOrder = graph.dfs(startVertex);
        long dfsEnd = System.nanoTime();

        results.add(new ExperimentResult(
                graph.getVertexCount(),
                graph.getEdgeCount(),
                bfsEnd - bfsStart,
                dfsEnd - dfsStart
        ));

        if (graph.getVertexCount() == 10) {
            graph.printGraph();
            System.out.println();
            System.out.println("BFS traversal order: " + bfsOrder);
            System.out.println("DFS traversal order: " + dfsOrder);
            System.out.println();
        }
    }

    public void runMultipleTests() {
        runTraversals(createGraph(10));
        runTraversals(createGraph(30));
        runTraversals(createGraph(100));
    }

    public void printResults() {
        System.out.println("Performance results:");
        System.out.printf("%-12s %-10s %-18s %-18s%n", "Vertices", "Edges", "BFS Time (ns)", "DFS Time (ns)");
        for (ExperimentResult result : results) {
            System.out.printf(
                    "%-12d %-10d %-18d %-18d%n",
                    result.getVertexCount(),
                    result.getEdgeCount(),
                    result.getBfsTimeNanos(),
                    result.getDfsTimeNanos()
            );
        }
    }

    private Graph createGraph(int vertexCount) {
        Graph graph = new Graph();

        for (int id = 1; id <= vertexCount; id++) {
            graph.addVertex(new Vertex(id));
        }

        for (int id = 1; id < vertexCount; id++) {
            graph.addEdge(id, id + 1);
        }

        for (int id = 1; id <= vertexCount - 2; id += 2) {
            graph.addEdge(id, id + 2);
        }

        return graph;
    }
}
