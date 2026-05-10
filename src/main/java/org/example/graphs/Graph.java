package org.example.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph {
    private final Map<Integer, Vertex> vertices = new LinkedHashMap<>();
    private final Map<Integer, List<Integer>> adjacencyList = new LinkedHashMap<>();
    private final List<Edge> edges = new ArrayList<>();

    public void addVertex(Vertex vertex) {
        vertices.putIfAbsent(vertex.getId(), vertex);
        adjacencyList.putIfAbsent(vertex.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        Vertex source = requireVertex(from);
        Vertex destination = requireVertex(to);

        addNeighbor(from, to);
        addNeighbor(to, from);
        edges.add(new Edge(source, destination));
    }

    public void printGraph() {
        System.out.println("Graph adjacency list:");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public List<Integer> bfs(int start) {
        requireVertex(start);

        List<Integer> traversalOrder = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            traversalOrder.add(current);

            for (int neighbor : adjacencyList.getOrDefault(current, Collections.emptyList())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return traversalOrder;
    }

    public List<Integer> dfs(int start) {
        requireVertex(start);

        List<Integer> traversalOrder = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsRecursive(start, visited, traversalOrder);
        return traversalOrder;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edges.size();
    }

    private void dfsRecursive(int current, Set<Integer> visited, List<Integer> traversalOrder) {
        visited.add(current);
        traversalOrder.add(current);

        for (int neighbor : adjacencyList.getOrDefault(current, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, traversalOrder);
            }
        }
    }

    private void addNeighbor(int from, int to) {
        List<Integer> neighbors = adjacencyList.get(from);
        if (!neighbors.contains(to)) {
            neighbors.add(to);
        }
    }

    private Vertex requireVertex(int id) {
        Vertex vertex = vertices.get(id);
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex " + id + " does not exist.");
        }
        return vertex;
    }
}
