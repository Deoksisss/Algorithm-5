package ru.chelgu.alg5.model;

import java.util.Objects;

/**
 * Ребро графа. Одно и то же ребро используется во всех заданиях:
 * weight — вес (обход, остовное дерево, кратчайший путь),
 * capacity — пропускная способность (транспортная сеть),
 * flow — текущий поток (транспортная сеть).
 */
public final class Edge {
    private String from;
    private String to;
    private double weight;
    private double capacity;
    private double flow;

    public Edge(String from, String to, double weight, double capacity) {
        this.from = Objects.requireNonNull(from, "from");
        this.to = Objects.requireNonNull(to, "to");
        this.weight = weight;
        this.capacity = capacity;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = Objects.requireNonNull(from, "from");
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = Objects.requireNonNull(to, "to");
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public double getFlow() {
        return flow;
    }

    public void setFlow(double flow) {
        this.flow = flow;
    }

    /** Уникальный ключ направленного ребра. */
    public String key() {
        return from + "\u0001" + to;
    }

    public static String key(String from, String to) {
        return from + "\u0001" + to;
    }

    /** Для неориентированного графа ребро соединяет вершины в любом порядке. */
    public boolean connects(String a, String b, boolean directed) {
        if (directed) {
            return from.equals(a) && to.equals(b);
        }
        return (from.equals(a) && to.equals(b)) || (from.equals(b) && to.equals(a));
    }

    public String other(String vertex) {
        if (from.equals(vertex)) {
            return to;
        }
        if (to.equals(vertex)) {
            return from;
        }
        return null;
    }

    public Edge copy() {
        Edge copy = new Edge(from, to, weight, capacity);
        copy.flow = flow;
        return copy;
    }

    @Override
    public String toString() {
        return from + " \u2192 " + to;
    }
}
