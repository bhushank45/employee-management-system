package com.employee.dao_impl;

import com.employee.config.DBConnection;
import com.employee.dao.AdminDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAOImpl implements AdminDAO {

    @Override
    public boolean login(String email, String password) {
        String query = "SELECT * FROM admin WHERE email = ? AND password = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setString(1,email);
                ps.setString(2,password);

                try(ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
        } catch (SQLException e) {
            System.out.println("Error during admin login: "+e.getMessage());
        }
        return false;
    }
}
