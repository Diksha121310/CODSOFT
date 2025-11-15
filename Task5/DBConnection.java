import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection{
    private static final String database = "stdmg";
    private static final String url = "jdbc:mysql://localhost:3306/stdmg?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String user = "root";
    private static final String pass = "diksha121310";
    static{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(ClassNotFoundException e){
            System.out.println("MySQL JDBC Driver not found");
        }
    }
    public static Connection getConnection()throws SQLException{
        return DriverManager.getConnection(url,user,pass);
    }
}