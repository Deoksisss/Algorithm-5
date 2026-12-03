package ru.chelgu.alg5.model;

import java.util.Objects;

/** Вершина графа. Координаты задаются в пикселях холста. */
public final class Vertex {
    private String id;
    private double x;
    private double y;

    public Vertex(String id, double x, double y) {
        this.id = Objects.requireNonNull(id, "id");
        this.x = x;
        this.y = y;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = Objects.requireNonNull(id, "id");
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public Vertex copy() {
        return new Vertex(id, x, y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vertex vertex)) {
            return false;
        }
        return id.equals(vertex.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id;
    }
}
