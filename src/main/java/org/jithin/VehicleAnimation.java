package org.jithin;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class VehicleAnimation  extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        Pane root = new Pane();
        Scene scene = new Scene(root,800,800);
        stage.setScene(scene);
        stage.show();
    }
}
