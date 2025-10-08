package com.example.busreservationsystem.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A utility class to represent a weighted, directed graph using an adjacency list.
 * This class is used by the PathfindingService to model the network of cities
 * and routes for demonstrating shortest path algorithms (D1 criterion).
 */
public class Graph {

    /**
     * A nested static class to represent a weighted edge in the graph.
     * It points to a target node and has an associated weight (e.g., distance or time).
     */
    public static class Edge {
        public final String target;
        public final int weight;

        public Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    // The adjacency list maps each node (city name) to a list of its outgoing edges.
    private final Map<String, List<Edge>> adjacencyList;

    /**
     * Constructs a new, empty graph.
     */
    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    /**
     * Adds a new directed edge to the graph.
     * If the source or target nodes do not exist, they are automatically added.
     *
     * @param source The source node (starting city).
     * @param target The target node (destination city).
     * @param weight The weight of the edge (e.g., distance in km or time in minutes).
     */
    public void addEdge(String source, String target, int weight) {
        // Ensure the source node exists in the map, creating a new list if it's the first time.
        this.adjacencyList.computeIfAbsent(source, k -> new ArrayList<>()).add(new Edge(target, weight));

        // Ensure the target node is also in the map so it's included in the set of all nodes.
        this.adjacencyList.putIfAbsent(target, new ArrayList<>());
    }

    /**
     * Gets the set of all unique nodes (cities) in the graph.
     *
     * @return A Set containing the names of all nodes.
     */
    public Set<String> getNodes() {
        return this.adjacencyList.keySet();
    }

    /**
     * Gets the adjacency list representation of the graph.
     *
     * @return A Map where keys are nodes and values are lists of their outgoing edges.
     */
    public Map<String, List<Edge>> getAdjacencyList() {
        return this.adjacencyList;
    }
}