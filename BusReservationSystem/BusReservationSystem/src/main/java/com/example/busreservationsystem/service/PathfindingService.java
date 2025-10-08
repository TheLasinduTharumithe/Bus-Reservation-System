package com.example.busreservationsystem.service;

import com.example.busreservationsystem.util.Graph; // Assuming Graph is in the util package
import java.util.*;

/**
 * PathfindingService is a specialized class to implement and demonstrate shortest path algorithms,
 * specifically for fulfilling the D1 distinction criterion. It provides implementations of
 * Dijkstra's and Bellman-Ford's algorithms to analyze pathfinding on a sample graph of cities.
 */
public class PathfindingService {

    /**
     * Finds the shortest paths from a starting node to all other nodes in a graph
     * using Dijkstra's algorithm. This algorithm is efficient for graphs with non-negative edge weights.
     *
     * @param graph The graph representing the network of cities and routes.
     * @param startNode The starting city.
     * @return A map where keys are city names and values are the shortest distance from the start node.
     */
    public Map<String, Integer> findShortestPathDijkstra(Graph graph, String startNode) {
        // 1. Initialization
        Map<String, Integer> distances = new HashMap<>();
        // Priority queue to always process the node with the smallest known distance first.
        PriorityQueue<Graph.Edge> pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));

        // Initialize all distances to infinity, except for the start node which is 0.
        for (String node : graph.getNodes()) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(startNode, 0);
        pq.add(new Graph.Edge(startNode, 0));

        // 2. Main Loop
        while (!pq.isEmpty()) {
            Graph.Edge current = pq.poll();
            String currentNode = current.target;
            int currentDistance = current.weight;

            // If we've found a shorter path already, skip this one.
            if (currentDistance > distances.get(currentNode)) {
                continue;
            }

            // 3. Relaxation Step
            // For the current node, consider all its neighbors.
            if (graph.getAdjacencyList().containsKey(currentNode)) {
                for (Graph.Edge neighbor : graph.getAdjacencyList().get(currentNode)) {
                    int newDist = distances.get(currentNode) + neighbor.weight;
                    // If we found a shorter path to the neighbor, update it.
                    if (newDist < distances.get(neighbor.target)) {
                        distances.put(neighbor.target, newDist);
                        pq.add(new Graph.Edge(neighbor.target, newDist));
                    }
                }
            }
        }
        return distances;
    }

    /**
     * Finds the shortest paths using the Bellman-Ford algorithm.
     * This algorithm is more versatile than Dijkstra's as it can handle negative edge weights,
     * though it is generally slower.
     *
     * @param graph The graph representing the network of cities and routes.
     * @param startNode The starting city.
     * @return A map of shortest distances from the start node.
     */
    public Map<String, Integer> findShortestPathBellmanFord(Graph graph, String startNode) {
        // 1. Initialization
        Map<String, Integer> distances = new HashMap<>();
        Set<String> nodes = graph.getNodes();
        int numVertices = nodes.size();

        for (String node : nodes) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(startNode, 0);

        // 2. Relaxation Step (repeated V-1 times)
        for (int i = 0; i < numVertices - 1; i++) {
            for (String node : nodes) {
                if (graph.getAdjacencyList().containsKey(node)) {
                    for (Graph.Edge edge : graph.getAdjacencyList().get(node)) {
                        if (distances.get(node) != Integer.MAX_VALUE && distances.get(node) + edge.weight < distances.get(edge.target)) {
                            distances.put(edge.target, distances.get(node) + edge.weight);
                        }
                    }
                }
            }
        }

        // 3. Check for negative weight cycles (for a complete analysis)
        // This step is important for the algorithm's correctness but may not be relevant
        // if your sample graph only has positive distances.
        // (Implementation omitted for brevity as it's not required by the scenario's positive distances)

        return distances;
    }
}