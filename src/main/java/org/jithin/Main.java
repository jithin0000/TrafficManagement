package org.jithin;

import org.jithin.core.traffic.TrafficSignalController;
import org.jithin.core.util.AStar;
import org.jithin.core.util.Node;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        final long ticketCount=0;

//        Thread thread = new Thread(new SimpleSimulator(
//                new TrafficSignalController()
//        ));
//        thread.start();


        AStar astar = new AStar();
        Node[][] grid = new Node[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                grid[i][j] = new Node(i,j);
            }
        }
        Node node1 = grid[0][2];

        // Define start and end nodes from the grid
        Node startNode = grid[0][0];
        Node endNode = grid[8][8];

        // Add some obstacles to the grid
        System.out.println("Setting up obstacles...");
        grid[2][1].setObstacle(true);
        grid[2][2].setObstacle(true);
        grid[2][3].setObstacle(true);
        grid[2][4].setObstacle(true);
        grid[2][5].setObstacle(true);
        grid[3][5].setObstacle(true);
        grid[4][5].setObstacle(true);
        grid[5][5].setObstacle(true);
        grid[5][4].setObstacle(true);
        grid[5][3].setObstacle(true);

        System.out.println("Finding path from " + startNode + " to " + endNode);

        // Find the path
        List<Node> path = astar.findPath(grid, startNode, endNode);

        if (path != null) {
            System.out.println("Path found! 🎉");
            for (Node node : path) {
                System.out.println(node + " -> ");
            }
            System.out.println("END");
        } else {
            System.out.println("No path found. 😞");
        }



    }


}