/*
connects to database flight_tic
 */
package DBconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author hp
 */
public class dbconnection {
    public static Connection getConnectToflight_tic() throws SQLException, ClassNotFoundException
    {
        Class.forName("org.postgresql.Driver");
        Connection con=null;
        String url=System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:postgresql://localhost:5432/flight_tic";
        String userName=System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "postgres";
        String password=System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "your_password";
        con=DriverManager.getConnection(url,userName,password);
        return con;
    }
    
}
