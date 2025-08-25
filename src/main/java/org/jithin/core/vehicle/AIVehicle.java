package org.jithin.core.vehicle;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.jithin.core.util.Node;

import java.util.ArrayList;
import java.util.List;


public class AIVehicle {
    private static final double ACCELERATION=0.3;
    private static final double FRICTION=0.98;
    private static final double MAX_VELOCITY=4.0;
    private static final double SLOW_RADIUS = 100;
    private final Rectangle node ;
    private double velocityY=0.0;
    private double velocityX=0.0;
    List<Node> path = new ArrayList<>();
    int currentWayPointIndex = 0;
    private double maxForce =0.1;

    public AIVehicle(double x, double y, double width, double height, Color color, List<Node> path) {
        this.path=path;
        this.node = new Rectangle(width,height,color);
        this.node.setX(x);
        this.node.setY(y);
    }


    public void moveToTarget(){

        if(path.isEmpty() || currentWayPointIndex >= path.size())
        {
            System.out.println("Reached destination");
            this.velocityX *= 0.95;
            this.velocityY *= 0.95;
            this.node.setX(this.node.getX() + this.velocityX);
            this.node.setY(this.node.getY() + this.velocityY);
            return;
        }
        Node target = path.get(currentWayPointIndex);

        double dx = convertToCoordPoint(target.getX())-this.node.getX() ;
        double dy = convertToCoordPoint(target.getY())-this.node.getY();

        double distance = Math.sqrt(dx * dx + dy * dy) + 0.1;

        if(distance < SLOW_RADIUS)
        {
            double speed = ( distance/SLOW_RADIUS )*MAX_VELOCITY;
            double scale = speed/distance;
            dx *=scale;
            dy *=scale;

        }else {

            double scale = MAX_VELOCITY/distance;
            dx *=scale;
            dy *=scale;

        }

        double ax = dx - velocityX;
        double ay = dy - velocityY;

        double magnitude = Math.sqrt(ax*ax + ay*ay);

        if(magnitude>maxForce)
        {
            double scale = maxForce/magnitude;
            ax *= scale;
            ay *= scale;
        }


        this.velocityX +=ax;
        this.velocityY +=ay;


        this.node.setX(this.node.getX() + this.velocityX);
        this.node.setY(this.node.getY() + this.velocityY);

        this.node.setRotate(Math.toDegrees(Math.atan2(this.velocityY,this.velocityX)));

        if(distance < 10)
            currentWayPointIndex++;


    }

    private static int convertToCoordPoint(int target) {
        return (target * 50 ) + 25;
    }

    public Rectangle getNode() {
        return node;
    }



}
