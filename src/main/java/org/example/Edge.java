package org.example;


public class Edge implements Comparable<Edge> {
    public final int id;
    public final int u;
    public final int v;
    public final int w;

    public Edge(int id, int u, int v, int w) {
        this.id = id;
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public int compareTo(Edge other) {
        if (this.w != other.w) return Integer.compare(this.w, other.w);
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("id=%d (%d-%d) w=%d", id, u, v, w);
    }

    public boolean connects(int a, int b) {
        return (u == a && v == b) || (u == b && v == a);
    }
}