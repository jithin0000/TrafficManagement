package org.jithin;

import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.jithin.core.ui.NodeToUiAdapter;
import org.jithin.core.util.AStar;
import org.jithin.core.util.Node;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SimpleSimulatorApplication extends Application {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    private double velocityX = 0;
    private double velocityY = 0;
    private final double acceleration = 0.33;
    private final double friction = 0.98;
    private final double maxVelocity = 7;
    private Set<KeyCode> keyCodes = new HashSet<>();
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        Rectangle vehicle = new Rectangle(100, 40, Color.DEEPSKYBLUE);
        Pane root = new Pane();
        root.getChildren().add(vehicle);
        Scene scene = new Scene(root, WIDTH, HEIGHT);


        scene.setFill(Color.LIGHTGRAY);
        // Set its starting position.
        vehicle.setX(50); // 50 pixels from the left edge
        vehicle.setY(280);

        scene.setOnKeyPressed(keyEvent -> keyCodes.add(keyEvent.getCode()));
        scene.setOnKeyReleased(keyEvent -> keyCodes.remove(keyEvent.getCode()));




        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long l) {

                if(keyCodes.contains(KeyCode.W))
                    velocityY -=acceleration;
                if(keyCodes.contains(KeyCode.S))
                    velocityY += acceleration;
                if(keyCodes.contains(KeyCode.A))
                    velocityX -= acceleration;
                if(keyCodes.contains(KeyCode.D))
                    velocityX += acceleration;

                // apply speed limit
                if(velocityX > maxVelocity)velocityX=maxVelocity;
                if(velocityX < -maxVelocity)velocityX=-maxVelocity;

                if(velocityY > maxVelocity)velocityY=maxVelocity;
                if(velocityY < -maxVelocity)velocityY=-maxVelocity;

                velocityX *=friction;
                velocityY *=friction;

                vehicle.setX( vehicle.getX() +  velocityX);
                vehicle.setY( vehicle.getY() +  velocityY);



            }
        };
        timer.start();



        primaryStage.setTitle("JavaFX Demo");
        primaryStage.setScene(scene);
        primaryStage.show();

    }

}
