package com.twd.ims.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.twd.ims.DBConnectioin.DBConnection;

public class LoginDao {
	public boolean loginadmin(String username, String password) {
        boolean status = false;
        String sql = "SELECT * FROM admin WHERE adminname = ? AND password = ?";
        
        try (Connection con = DBConnection.dbconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1,username);
            ps.setString(2,password);
            ResultSet rs = ps.executeQuery();
            status = rs.next(); // If a row is found, user is valid
            
        } catch (Exception e) {
        	System.out.println(e);
            e.printStackTrace();
        }
        return status;
    }
}