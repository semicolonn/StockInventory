package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class databaseDetails {

    public databaseDetails() {
    }
    public static Connection conDB() {
        try {
            String db_name = "invetorymis";
            String user = "root";
            String password = "";

            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/"
                    + db_name, user, password);


        //System.out.println("Connection built!");
            return con;
        } catch (ClassNotFoundException | SQLException ex) {
            
            JOptionPane.showMessageDialog(null, "Database connection failed!");
            System.out.println("Database details: Error in database connection! ");

            System.err.println("Database details: Error in database connection! " + ex.getMessage());
            return null;
        }
    }

}
