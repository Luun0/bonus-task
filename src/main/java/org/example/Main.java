package org.example;

import java.util.*;
public class Main {

    static Graph demoGraph() {
        Graph g = new Graph(7);
        int id = 1;
        g.addEdge(new Edge(id++, 0,1,7));
        g.addEdge(new Edge(id++, 0,3,5));
        g.addEdge(new Edge(id++, 1,2,8));
        g.addEdge(new Edge(id++, 1,3,9));
        g.addEdge(new Edge(id++, 1,4,7));
        g.addEdge(new Edge(id++, 2,4,5));
        g.addEdge(new Edge(id++, 3,4,15));
        g.addEdge(new Edge(id++, 3,5,6));
        g.addEdge(new Edge(id++, 4,5,8));
        g.addEdge(new Edge(id++, 4,6,9));
        g.addEdge(new Edge(id++, 5,6,11));
        return g;
    }

    public static void main(String[] args) {
        System.out.println("=== Edge Removal from MST.===");

        Graph g = demoGraph();
        System.out.printf("Граф: n=%d, m=%d\n", g.n, g.edges.size());
        System.out.println("Все ребра:");
        for (Edge e : g.edges) System.out.println("  " + e);

        List<Edge> mst = g.kruskalMST();
        System.out.println("\nMST (Kruskal) — ребра:");
        int total = 0;
        for (Edge e : mst) { System.out.println("  " + e); total += e.w; }
        System.out.println("MST total weight = " + total);

        Edge toRemove = null;
        for (Edge e : mst) {
            if (toRemove == null || e.w > toRemove.w || (e.w == toRemove.w && e.id > toRemove.id)) {
                toRemove = e;
            }
        }
        System.out.println("\n will remove the rib from the mst: " + toRemove);

        int[] comp = g.componentsAfterRemovingEdge(mst, toRemove);
        System.out.println("\n Component labels after removal:");
        for (int v = 0; v < g.n; v++) System.out.printf("  %d: %d\n", v, comp[v]);

        Set<Integer> excluded = new HashSet<>();
        excluded.add(toRemove.id);
        Edge replacement = g.findMinCrossingEdge(comp, excluded);

        if (replacement == null) {
            System.out.println("\n Replacement not found - the graph is no longer connected without this edge.");
            return;
        } else {
            System.out.println("\n An edge has been found to restore the connection: " + replacement);
        }

        List<Edge> newMst = new ArrayList<>();
        for (Edge e : mst) if (e.id != toRemove.id) newMst.add(e);
        newMst.add(replacement);
        Collections.sort(newMst);

        System.out.println("\n New set of ribs after restoration:");
        int total2 = 0;
        for (Edge e : newMst) { System.out.println("  " + e); total2 += e.w; }
        System.out.println("New total weight  = " + total2);

        System.out.println("\n Edge added for restoration: " + replacement);
        System.out.println("=== End ===");
    }
}