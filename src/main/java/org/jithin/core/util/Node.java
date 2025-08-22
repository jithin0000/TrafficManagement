package org.jithin.core.util;

import lombok.Data;

import java.util.Objects;

@Data
public class Node {

    private int x, y;
    private double  G=Double.MAX_VALUE; // cost from start node to current Node
    private double H=0; // Cost from this node to End Node
    private double F = Double.MAX_VALUE ; // G+H;
    private Node parent; // for tracking purpose
    private boolean isObstacle = false;

    public Node(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return x == node.x && y == node.y && G == node.G && H == node.H && F == node.F && Objects.equals(parent, node.parent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, G, H, F, parent);
    }

    @Override
    public String toString() {
        return "Node{" +
                "x=" + x +
                ", y=" + y +
                ", G=" + G +
                ", H=" + H +
                ", F=" + F +
                ", parent=" + parent +
                '}';
    }

    public void calculateFCost() {
        F = G+H;
    }
}
