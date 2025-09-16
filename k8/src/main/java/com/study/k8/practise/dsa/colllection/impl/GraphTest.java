package com.study.k8.practise.dsa.colllection.impl;

import java.util.*;
import java.util.LinkedList;

public class GraphTest {

    public static void main(String[] args) {

        MyGraph graph = new MyGraph();
//
//        graph.addEdges(3, 6);
//        graph.addEdges(6, 8);
//        graph.addEdges(8, 3);


        graph.addEdges(0, 1);
        graph.addEdges(0, 2);

        graph.addEdges(1, 0);
        graph.addEdges(1, 3);

        graph.addEdges(2, 0);
        graph.addEdges(2, 4);

        graph.addEdges(3, 1);
        graph.addEdges(3, 4);
        graph.addEdges(3, 5);

        graph.addEdges(4, 2);
        graph.addEdges(4, 3);
        graph.addEdges(4, 5);


        graph.addEdges(5, 3);
        graph.addEdges(5, 4);
        graph.addEdges(5, 6);

        graph.addEdges(6, 5);

        bfs(0, graph);
//
//        boolean[] visited=new boolean[graph.adjList.size()];
        Set<Integer> visited = new HashSet<>();
        dfs(graph.adjList, visited, 0);

//        String path="";
//        boolean[] vis=new boolean[graph.adjList.size()];
        Set<Integer> vis=new HashSet<>();
        int src = 0;
        int tar = 5;
        vis.add(src);
        allpossiblePath(src,tar,graph," "+src,vis);


        System.out.println(hasCycle(graph));
    }

    private static boolean hasCycle(MyGraph graph) {

        Set<Integer> visited = new HashSet<>();
        Set<Integer> recStack = new HashSet<>();
//        for (int i = 0; i < graph.vertices; i++) {
        for (Map.Entry entry : graph.adjList.entrySet()) {
            if (!visited.contains(entry.getKey()) && dfsCyclicMethod((Integer) entry.getKey(), visited, recStack, graph))
                return true;
        }
//        }
        return false;
    }

    private static boolean dfsCyclicMethod(int curr, Set<Integer> visited, Set<Integer> recStack, MyGraph graph) {
        visited.add(curr);
        recStack.add(curr);

        for (int neighbor : graph.adjList.getOrDefault(curr, new ArrayList<>())) {
            if (!visited.contains(neighbor) && dfsCyclicMethod(neighbor, visited, recStack, graph))
                return true;
            else if (recStack.contains(neighbor))
                return true;  // cycle found
        }
        recStack.remove(curr);
        return false;
    }

    private static void allpossiblePath(int src, int des, MyGraph graph, String path, Set<Integer> visited) {
        if (src == des) {
            System.out.println(path);
            return;
        }
        List<Integer> neighbours = graph.adjList.get(src);
        for (Integer neighbour : neighbours) {
            if (!visited.contains(neighbour)) {
                visited.add(neighbour);
                allpossiblePath(neighbour, des, graph, path + " " + neighbour, visited);
                visited.remove(neighbour);
            }
        }
    }

    private static void dfs(Map<Integer, List<Integer>> adjList, Set<Integer> visited, int curr) {
        System.out.println(curr);
        visited.add(curr);
        for (Integer i : adjList.get(curr)) {
            if (visited.contains(i) == false)
                    dfs(adjList, visited, i);
        }
    }

    private static void bfs(int start, MyGraph graph) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList();
        q.add(start);
        while (!q.isEmpty()) {
            int data = q.remove();
            if (visited.contains(data) == false) {
                System.out.println(data);
                visited.add(data);
                List<Integer> vertex = graph.adjList.get(data);
                for (Integer i : vertex) {
                    q.add(i);
                }
            }
        }
    }
}

class MyGraph {
    int vertices;
    //    List<List<Integer>> adjList;
    HashMap<Integer, List<Integer>> adjList;

    public MyGraph() {
//        this.vertices = vertices;
        adjList = new HashMap<>();
//        for(int i=0;i<vertices;i++){
//            adjList.add(new ArrayList<>());
//        }
    }

    public void addEdges(int src, int desc) {
        if (adjList.get(src) == null) {
            adjList.put(src, new ArrayList<>());
            adjList.get(src).add(desc);
        } else {
            adjList.get(src).add(desc);
        }

//        adjList.get(src).add(Integer.valueOf(desc));
    }
}
