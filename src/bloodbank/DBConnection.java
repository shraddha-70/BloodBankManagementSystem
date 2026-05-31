//package bloodbank;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//
//public class DBConnection 
//{
//    public static Connection getConnection()
//    {
//            Connection con = null;
//
//            try
//            {
//                String url="jdbc:mysql://localhost:3306/bloodbank_db";
//                String user="root";
//                String password="Shraddha22";
//
//                con = DriverManager.getConnection(url,user,password);
//                System.out.println("Database Connected");
//            }
//            catch(Exception e)
//            { 
//            	   e.printStackTrace();
//            }
//        return con;
//    }
//}



package bloodbank;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection 
{
    private static final String URL = "jdbc:mysql://localhost:3306/bloodbank_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Shraddha22";

    public static Connection getConnection()
    {
        try
        {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            return con;
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return null;
        }
    }
}
