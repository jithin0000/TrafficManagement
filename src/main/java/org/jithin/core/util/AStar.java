package org.jithin.core.util;

import java.util.*;

public class AStar {


    public List<Node> findPath(Node[][] grid, Node startNode, Node endNode)
    {
        if(startNode==null || endNode==null)
        {
            System.out.println("No start node or End Node");
            return new ArrayList<>();
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(Node::getF));
        Set<Node> visited = new HashSet<>();

        startNode.setG(0);
        startNode.setF(calculateManhattanDistance(startNode,endNode));
        startNode.calculateFCost();
        pq.add(startNode);


        while (!pq.isEmpty())
        {
            Node currentNode = pq.poll();
            if(currentNode.equals(endNode))
            {
                System.out.println("Reached Destination "+endNode);
                return reconstructedPath(endNode);
            }

            visited.add(currentNode);

            List<Node> neighbours = getNeighbours(grid, currentNode);
            for (Node neighbour : neighbours) {

                if( neighbour.isObstacle() ||  visited.contains(neighbour))
                    continue;
                double tentativeGCost = currentNode.getG()+1;

                if(tentativeGCost < neighbour.getG())
                {
                    neighbour.setParent(currentNode);
                    neighbour.setG(tentativeGCost);
                    neighbour.setH(calculateManhattanDistance(neighbour,endNode));
                    neighbour.calculateFCost();

                    if(!pq.contains(neighbour))
                        pq.add(neighbour);

                }

            }
        }

     return new ArrayList<>();
    }

    private List<Node> reconstructedPath(Node endNode) {

        List<Node> path = new ArrayList<>();
        Node current = endNode;
        while (current!=null)
        {
            path.add(current);
            current = current.getParent();
        }
        Collections.reverse(path);
        return path;

    }

    private List<Node> getNeighbours(Node[][] grid, Node node) {

        List<Node> neighbhours = new ArrayList<>();

        int x = node.getX();
        int y = node.getY();

        int[] dx = {0, 0, 1, -1}; // Changes in x for Right, Left
        int[] dy = {1, -1, 0, 0};

        for (int i = 0; i <4; i++) {

            int nx = x + dx[i];
            int ny = y + dy[i];

            if(validCoordinates(grid, nx,ny)) {
                neighbhours.add(grid[nx][ny]);
            }
        }


        return neighbhours;
    }

    private boolean validCoordinates(Node[][] grid, int x, int y) {
        return x >=0 && x < grid.length && y>=0 && y<grid[0].length;
    }

    private int calculateManhattanDistance(Node a, Node b) {
        return Math.abs(a.getX()- b.getX())  + Math.abs(a.getY()-b.getY());
    }

}

















