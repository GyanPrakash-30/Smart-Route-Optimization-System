package Backend;

import Backend.model.User;
import Backend.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class UserDAO
{
    public static boolean registerUser(User  u1)
    {
        boolean isRegistered = false;
        try
        {
            //Connection class Object conn of UserDAO class getting connection con from getConnection  method
            Connection conn =  DBConnection.getConnection();

            //Insert Data
            String query ="INSERT INTO user (email,name,password) VALUES (?,?,?)" ;
            PreparedStatement ps = conn.prepareStatement(query);

            //Using Getter from User Class
            //Fills in the ? placeholder in order
            ps.setString(1, u1.getEmail());
            ps.setString(2,u1.getName());
            ps.setString(3, u1.getPassword());

            //Execute Insert Query
            int rows = ps.executeUpdate(); //used to INSERT,UPDATE,DELETE SQL Command - Return the number of rows

            if(rows > 0)
            {
                isRegistered = true;
            }
        }
        catch (Exception e)
        {
            System.out.println("Registration Failed"+e.getMessage());
        }
        //Return true or false depending on if data
        return isRegistered;
    }

    public static boolean validateLogin(String email,String pass)
    {
        try
        {
            Connection conn = DBConnection.getConnection();

            String query = "SELECT *FROM user WHERE email = ? AND password = ?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1,email);
            ps.setString(2,pass);

            ResultSet rs = ps.executeQuery();
             if(rs.next())
             {
                 return true;
             }
        } catch (Exception e)
        {
            System.out.println("Error:"+e.getMessage());
            return false;
        }
        return false;
    }
}