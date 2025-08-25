package org.jithin.core;

import javafx.scene.shape.Rectangle;
import org.jithin.Point;

import java.util.List;


public class Vehicle {
    private Rectangle start;
    private static final double SLOW_RADIUS = 100.0;
    private static final double MAX_VELOCITY= 3.0;
    private double velocityX=0.0;
    private double velocityY=0.0;
    private double maxForce = 0.1;
    private int currentWayPointIndex = 0;


    public void moveToTarget(Point target){


        // displacement
        double dx = target.X()-this.velocityX ;
        double dy = target.Y()-this.velocityY;

        double distance = Math.sqrt(dx * dx + dy * dy);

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


        this.start.setX(this.start.getX() + this.velocityX);
        this.start.setY(this.start.getY() + this.velocityY);

        this.start.setRotate(Math.toDegrees(Math.atan2(this.velocityY,this.velocityX)));

        if(distance < 10)
            currentWayPointIndex++;



    }
}
