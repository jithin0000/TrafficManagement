package org.jithin;

import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import org.jithin.core.util.AStar;
import org.jithin.core.util.Node;
import org.jithin.core.vehicle.AIVehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SimpleSimulatorApplication extends Application {
    public static final int CELL_SIZE=50;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {


        List<Rectangle> grid = new ArrayList<>();
        Node[][] nodes = new Node[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Rectangle r= new Rectangle(i*CELL_SIZE, j*CELL_SIZE,CELL_SIZE,CELL_SIZE) ;
                r.setStroke(Color.BLACK);
                r.setStrokeWidth(2);
                r.setFill(Color.WHITE);
                grid.add(r);
                nodes[i][j]=new Node(i,j);
            }
        }

        Node startNode = nodes[0][0];
        Node endNode =  nodes[8][8];

        Circle s = new Circle();
        s.setCenterX((startNode.getX()*50 )+ CELL_SIZE/2.0);
        s.setCenterY((startNode.getY()*50 )+ CELL_SIZE/2.0);
        s.setRadius(10);
        s.setFill(Color.GREEN);

        Circle e = new Circle();
        e.setCenterX((endNode.getX()*50 )+ CELL_SIZE/2.0);
        e.setCenterY((endNode.getY()*50 )+ CELL_SIZE/2.0);
        e.setRadius(10);
        e.setFill(Color.BLUE);



        AStar aStar = new AStar();
        List<Node> path = aStar.findPath(nodes, startNode, endNode);
        List<Circle> pathPoints = pathPoints(path);


        AIVehicle vehicle = new AIVehicle(
                25,25,10,10,Color.RED,path
        );

        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                vehicle.moveToTarget();

            }
        };





        Pane root = new Pane();
        root.getChildren().addAll(grid);
        root.getChildren().addAll(pathPoints);
        root.getChildren().add(vehicle.getNode());
        root.getChildren().add(s);
        root.getChildren().add(e);

        Scene scene = new Scene(root,WIDTH,HEIGHT);
        scene.setFill(Color.LIGHTGRAY);
        primaryStage.setScene(scene);
        primaryStage.show();
        animationTimer.start();

    }

    private List<Circle> pathPoints(List<Node> path) {
        return path.stream().map(p-> {
        Circle circle = new Circle();
            circle.setCenterX((p.getX()*50 )+ CELL_SIZE/2.0);
            circle.setCenterY((p.getY()*50 )+ CELL_SIZE/2.0);
            circle.setRadius(10);
            circle.setFill(Color.LIGHTGREEN);
            return circle;
        }).collect(Collectors.toList());
    }

}
