package org.jithin;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;


public class VehicleAnimation  extends Application {
    public static final int CELL_SIZE=50;
    @Override
    public void start(Stage stage) throws Exception {

        List<Rectangle> grid = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
               Rectangle r= new Rectangle(i*CELL_SIZE, j*CELL_SIZE,CELL_SIZE,CELL_SIZE) ;
               r.setStroke(Color.BLACK);
               r.setStrokeWidth(2);
               r.setFill(Color.WHITE);
               grid.add(r);
            }
        }






        Pane root = new Pane();
        root.getChildren().addAll(grid);

        Scene scene = new Scene(root,800,800);
        stage.setScene(scene);
        stage.show();
    }
}
