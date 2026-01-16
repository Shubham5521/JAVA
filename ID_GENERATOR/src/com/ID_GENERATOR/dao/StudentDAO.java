package com.ID_GENERATOR.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public static void saveStudent(int id, String name, String father, String dob, String program, String phone) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, father);
            ps.setString(4, dob);
            ps.setString(5, program);
            ps.setString(6, phone);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
