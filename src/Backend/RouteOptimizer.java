package Backend;

import Backend.GraphData.*;
import java.util.*;

public class RouteOptimizer
{
    private static Map<String, List<Edge>> graph = GraphData.getgraph();  // graph will store the adjacency list from GraphData.java

    //Dijkstra Algorithm - Shortest Path from Source to Destination

    public static List<String> getShortestPath(String start, String end)
    {
        Map<String, Integer> distances = new HashMap<>(); // distances map keeps track of the shortest known distance from the start location to every other location on the map
        Map<String, String> previous = new HashMap<>(); // Remember how you got to each location

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances :: get)); //process the closest unvisited node first - make Dijkstra Efficient

        for(String node : graph.keySet()) // node variable fetches all the keys/ locations from graph
        {
            distances.put(node, Integer.MAX_VALUE); //Initialize all distances to infinity
            previous.put(node, null); // Initialize all previous nodes as null , nodes are not reachable
        }
        distances.put(start, 0); //put distance for starting location = 0
        pq.add(start); // add starting location in priority queue as the first location to be processed

        while(!pq.isEmpty()) //loop runs till queue not empty - process all nodes
        {
            String current = pq.poll(); // poll() = 1. Retrieve node with the shortest distance from distances map 2.Remove it from Priority queue, marking it as visited node

            //Core of Dijkstra
            for(Edge e : graph.getOrDefault(current,new ArrayList<>())) //Fetches Edges - neighbours of each node
            {
                int newDist = distances.get(current) + e.distance; // calculate new distance via neighbour

                if(newDist < distances.get(e.destination)) //compare newDist with Previous dist
                {
                    distances.put(e.destination, newDist); //update if newDist is smaller
                    previous.put(e.destination, current);  //Update its reaching node
                    pq.add(e.destination); //Add this neighbour in Priority Queue
                }
            }
        }

        LinkedList<String> path = new LinkedList<>(); //We use a LinkedList because it allows us to add elements at the front efficiently with addFirst()
        for(String at = end ; at != null ; at = previous.get(at))
        {
            path.addFirst(at);
        }
        return path; //LinkedList - String type
    }

    public static int getPathDistance(List<String> path) //Calculate Total Path Distance
    {
        int total = 0;
        for(int i = 0; i< path.size()-1 ; i++)
        {
            String from = path.get(i);
            String to = path.get(i+1);

            for(Edge e : graph.getOrDefault(from, new ArrayList<>()))
            {
                if(e.destination.equals(to))
                {
                    total += e.distance;
                    break;
                }
            }
        }

        return total;
    }


    // Greedy Dijkstra-based route through multiple destinations
    //function constructs a delivery path starting from a given location and visiting each destination once by always selecting the nearest next stop using Dijkstra’s algorithm.
    public static List<String> getOptimizedRoute(String start, List<String> stops)
    {
        List<String> route = new ArrayList<>();
        Set<String> remaining = new HashSet<>(stops);
        String current = start;
        route.add(current);

        while(!remaining.isEmpty())
        {
            String nearest = null;
            int minDist = Integer.MAX_VALUE;
            List<String> bestPath = null;

            //This block of code is the core of the greedy TSP approach inside your getOptimizedRoute() method.
            // It selects the nearest unvisited delivery location from the current location using Dijkstra’s algorithm.
            for(String dest : remaining)
            {
                List<String> path = getShortestPath(current, dest); //find the shortest path from the current location to this destination.
                int dist = getPathDistance(path); //Calculates the total distance of the path

                if(dist < minDist) //Compares this distance with the shortest distance found so far.
                {
                    minDist = dist; //Update minDistance
                    nearest = dest; //Mark this destination as the current nearest
                    bestPath = path; //Store this path as the bestPath so far
                }
            }

            if(nearest != null && bestPath != null)
            {
                bestPath.remove(0);
                route.addAll(bestPath);
                current = nearest;
                remaining.remove(nearest);
            }
        }

        return route;
    }

}
