package com.study.k8.practise.dsa.colllection.impl;

import java.util.*;
import java.util.LinkedList;

class Graph {
    private int vertices;
    private List<List<Integer>> adjList;

    public Graph(int v) {
        vertices = v;
        adjList = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest) {
        adjList.get(src).add(dest);
        // For undirected graph, add the reverse edge:
        // adjList.get(dest).add(src);
    }

    public List<List<Integer>> getAdjList() {
        return adjList;
    }

    public int getVertices() {
        return vertices;
    }
}


public class GraphExample {
    public static void main(String[] args) {
        Graph g = new Graph(5);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        // DFS
        System.out.print("DFS: ");
        boolean[] visited = new boolean[g.getVertices()];
        new GraphExample().dfs(0, visited, g.getAdjList());

        // BFS
        System.out.print("\nBFS: ");
        new GraphExample().bfs(0, g.getAdjList());
    }

    public void dfs(int start, boolean[] visited, List<List<Integer>> adjList) {
        visited[start] = true;
        System.out.print(start + " ");
        for (int neighbor : adjList.get(start)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adjList);
            }
        }
    }

    public void bfs(int start, List<List<Integer>> adjList) {
        boolean[] visited = new boolean[adjList.size()];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int neighbor : adjList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }
}
