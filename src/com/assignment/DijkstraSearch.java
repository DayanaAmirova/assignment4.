package com.assignment;

import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;
    private PriorityQueue<VertexNode<V>> pq;

    private static class VertexNode<V> implements Comparable<VertexNode<V>> {
        Vertex<V> vertex;
        double distance;

        VertexNode(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(VertexNode<V> other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(graph.getVertex(sourceData));
        this.distTo = new HashMap<>();
        this.pq = new PriorityQueue<>();

        if (this.source != null) {
            dijkstra(graph);
        }
    }

    private void dijkstra(WeightedGraph<V> graph) {
        for (Vertex<V> v : graph.getVertices().values()) {
            distTo.put(v, Double.POSITIVE_INFINITY);
        }
        distTo.put(source, 0.0);

        pq.add(new VertexNode<>(source, 0.0));

        while (!pq.isEmpty()) {
            VertexNode<V> node = pq.poll();
            Vertex<V> current = node.vertex;

            if (node.distance > distTo.get(current)) continue;

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDist = distTo.get(current) + weight;

                if (newDist < distTo.get(neighbor)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    pq.add(new VertexNode<>(neighbor, newDist));
                }
            }
        }
    }

    public double getShortestDistance(V targetData) {
        Vertex<V> target = edgeTo.keySet().stream()
                .filter(v -> v.getData().equals(targetData))
                .findFirst()
                .orElse(null);
        if (targetData.equals(source.getData())) return 0.0;
        return target != null ? distTo.get(target) : Double.POSITIVE_INFINITY;
    }
}