package org.example;

import java.util.*;
public class Graph {
    public final int n;
    public final List<Edge> edges;
    public Graph(int n) {
        this.n = n;
        this.edges = new ArrayList<>();
    }
    public void addEdge(Edge e) {
        edges.add(e);
    }

    public List<Edge> kruskalMST() {
        List<Edge> sorted = new ArrayList<>(edges);
        Collections.sort(sorted);
        DSU dsu = new DSU(n);
        List<Edge> mst = new ArrayList<>();
        for (Edge e : sorted) {
            if (dsu.union(e.u, e.v)) {
                mst.add(e);
                if (mst.size() == n - 1) break;
            }
        }
        return mst;
    }

    public List<List<Integer>> buildAdjFromEdges(List<Edge> subset) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (Edge e : subset) {
            adj.get(e.u).add(e.v);
            adj.get(e.v).add(e.u);
        }
        return adj;
    }

    public int[] componentsAfterRemovingEdge(List<Edge> mst, Edge removedEdge) {
        List<Edge> remaining = new ArrayList<>();
        for (Edge e : mst) if (e.id != removedEdge.id) remaining.add(e);

        List<List<Integer>> adj = buildAdjFromEdges(remaining);
        int[] comp = new int[n];
        Arrays.fill(comp, -1);
        int cid = 0;
        for (int v = 0; v < n; v++) {
            if (comp[v] == -1) {
                ArrayDeque<Integer> dq = new ArrayDeque<>();
                dq.add(v);
                comp[v] = cid;
                while (!dq.isEmpty()) {
                    int x = dq.poll();
                    for (int y : adj.get(x)) {
                        if (comp[y] == -1) {
                            comp[y] = cid;
                            dq.add(y);
                        }
                    }
                }
                cid++;
            }
        }
        return comp;
    }

    public Edge findMinCrossingEdge(int[] comp, Set<Integer> excluded) {
        Edge best = null;
        for (Edge e : edges) {
            if (excluded != null && excluded.contains(e.id)) continue;
            if (comp[e.u] != comp[e.v]) {
                if (best == null || e.compareTo(best) < 0) best = e;
            }
        }
        return best;
    }
}