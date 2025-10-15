package Backend;

import java.sql.*;
import java.util.*;

public class GraphData
{
    public static class Edge
    {
        public final String destination;
        public int distance;

        public Edge(String des, int dis)
        {
            this.destination=des;
            this.distance=dis;
        }
    }

    public static Map<String, List<Edge>> getgraph()
    {
        Map<String, List<Edge>> graph = new HashMap<>(); //create and store the adjacency List

        try
        {
            Connection conn = DBConnection.getConnection();

            String query = "SELECT * FROM edges";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            String src="",dest="";
            int dist=0;

            //Get Locations and Distances from Database
            while(rs.next())
            {
                src = rs.getString("source");
                dest = rs.getString("destination");
                dist = rs.getInt("distance");

                //Add edges in Graph - Bidirectionally
                graph.computeIfAbsent(src,k->new ArrayList<>()).add(new Edge(dest,dist));
                graph.computeIfAbsent(dest,k->new ArrayList<>()).add(new Edge(src,dist));
            }
        }
        catch (Exception e)
        {
            System.out.println("Error Loading graph : "+e.getMessage());
        }

        return graph; // returns Adjacency List as Graph
    }

    public static List<String> getAllLocationsFromDB()
    {
        Set<String> locations = new HashSet<>();

        try
        {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT source, destination FROM edges";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next())
            {
                locations.add(rs.getString("source"));
                locations.add(rs.getString("destination"));
            }
        }
        catch (Exception e)
        {
            System.out.println("Error fetching locations: " + e.getMessage());
        }

        return new ArrayList<>(locations);
    }

}