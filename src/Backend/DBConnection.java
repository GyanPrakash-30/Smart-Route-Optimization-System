package Backend;

import java.sql.*;

public class DBConnection {

    private static  Connection con = null;

    public static Connection getConnection()
    {
        if(con == null)
        {
            try
            {
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/smart_route","root","5077");

                System.out.println("Connection successful");
            }
            catch (Exception e)
            {
                System.out.println("Connection Failed: "+e.getMessage());
            }
        }
        return con;
    }
}
