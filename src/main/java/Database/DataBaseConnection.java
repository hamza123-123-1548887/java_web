package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    public static Connection makeConnection(){
        try {
            Class.forName(DataBaseConfig.Nom_driver);
            System.out.println("Driver OK");
        } catch (ClassNotFoundException e) {
            System.out.println("erreur driver"+e.getMessage());
        }
        Connection con=null;
        try {
            con= DriverManager.getConnection(DataBaseConfig.URL_Data,DataBaseConfig.USERNAME,DataBaseConfig.PASSWORD);
            System.out.println("connecter");
        } catch (SQLException e) {
            System.out.println("errur de connection");
        }

        return con;
    }
}
