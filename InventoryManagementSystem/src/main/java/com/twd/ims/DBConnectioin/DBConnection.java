package com.twd.ims.DBConnectioin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection dbconnection() {
        Connection con = null;
        try {
            // Ensure the Driver JAR is in WEB-INF/lib
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Update DB Name, Username, and Password here
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/my_project_db", "root", "root");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Error: MySQL Driver not found. Check WEB-INF/lib.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error: Could not connect to Database. Check URL/User/Pass.");
            e.printStackTrace();
        }
        return con;
    }
}