package com.assignment;

public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        // Populate the graph with sample data
        graph.addEdge("A", "B", 1.0);
        graph.addEdge("A", "C", 4.0);
        graph.addEdge("B", "C", 2.0);
        graph.addEdge("B", "D", 6.0);
        graph.addEdge("C", "D", 3.0);

        System.out.println("--- Testing BreadthFirstSearch (BFS) ---");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "A");
        Vertex<String> targetBfs = graph.getVertex("D");

        if (bfs.hasPathTo(targetBfs)) {
            System.out.print("BFS path from A to D: ");
            System.out.println(bfs.pathTo(targetBfs));
        } else {
            System.out.println("No path found using BFS.");
        }

        System.out.println("\n--- Testing DijkstraSearch ---");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "A");
        Vertex<String> targetDijkstra = graph.getVertex("D");

        if (dijkstra.hasPathTo(targetDijkstra)) {
            System.out.print("Shortest Dijkstra path from A to D: ");
            System.out.println(dijkstra.pathTo(targetDijkstra));
            System.out.println("Total path weight: " + dijkstra.getShortestDistance("D"));
        } else {
            System.out.println("No path found using Dijkstra algorithm.");
        }
    }
}
