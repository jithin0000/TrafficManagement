package org.jithin.core.ui;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.jithin.core.util.Node;

import java.util.ArrayList;
import java.util.List;

public class NodeToUiAdapter {
    public static final int CELL_WIDTH=50;
    public static final int CELL_HEIGHT=50;

    public List<Rectangle> toRectangles(Node[][] nodes)
    {
        List<Rectangle> rectangles = new ArrayList<>();
        for (Node[] value : nodes) {
            for (int y = 0; y < nodes[0].length; y++) {
                Node node = value[y];
                Rectangle rectangle = nodeToRectangle(node);
                rectangles.add(rectangle);
            }
        }
        return rectangles;

    }

    private Rectangle nodeToRectangle(Node node) {
        Color color = node.isObstacle() ? Color.RED : Color.WHITE;
        double x = node.getX() * CELL_WIDTH;
        double y = node.getY() * CELL_HEIGHT;
        Rectangle rect =  new Rectangle(x,y,CELL_WIDTH,CELL_HEIGHT);
        rect.setFill(color);
        rect.setStrokeWidth(2);
        rect.setStroke(Color.BLACK);
        return rect;
    }
}
