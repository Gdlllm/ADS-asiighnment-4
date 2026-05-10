package org.example.graphs;

public class ExperimentResult {
    private final int vertexCount;
    private final int edgeCount;
    private final long bfsTimeNanos;
    private final long dfsTimeNanos;

    public ExperimentResult(int vertexCount, int edgeCount, long bfsTimeNanos, long dfsTimeNanos) {
        this.vertexCount = vertexCount;
        this.edgeCount = edgeCount;
        this.bfsTimeNanos = bfsTimeNanos;
        this.dfsTimeNanos = dfsTimeNanos;
    }

    public int getVertexCount() {
        return vertexCount;
    }

    public int getEdgeCount() {
        return edgeCount;
    }

    public long getBfsTimeNanos() {
        return bfsTimeNanos;
    }

    public long getDfsTimeNanos() {
        return dfsTimeNanos;
    }
}
