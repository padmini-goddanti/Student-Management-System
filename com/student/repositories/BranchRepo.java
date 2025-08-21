package com.student.repositories;

import com.student.models.Branch;
import com.student.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BranchRepo{

    public boolean insertBranch(Branch b){
        String sql = "INSERT INTO branches(branch_name,course_id)" +
                     "VALUES (?, ?)" ;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getBranchName());
            ps.setInt(2, b.getCourseId());
        

            int rows = ps.executeUpdate();  // execute insert

            return rows > 0;  // true if at least 1 row inserted

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;  // insertion failed
    }

    public static void viewBranches() {
    String sql = "SELECT * FROM BRANCHES";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            int branch_id = rs.getInt("branch_id");
            String name = rs.getString("branch_name");
            int course_id = rs.getInt("course_id");
        
            System.out.println("Branch Id: " +branch_id+
                               ", Branch Name: " +name+
                               ", Course Id: " +course_id);
            System.out.println("--------------------------------------------------------");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }   
    }

    
    public static void searchBranchByBranchId(int branch_id) {
     String sql = "SELECT * FROM BRANCHES WHERE branch_id = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, branch_id);  // safer than string concatenation
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int id = rs.getInt("branch_id");
                String name = rs.getString("branch_name");
                int course_id = rs.getInt("course_id");
        
                System.out.println("Branch Id: " +id+
                               ", Branch Name: " +name+
                               ", Course Id: " +course_id);
                 } else {
                System.out.println("No data found for Branch Id: " + branch_id);
            }
             }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

     public static void deleteBranchByBranchId(int branch_id) {
     String sql = "DELETE FROM BRANCHES WHERE BRANCH_ID = ?";

     try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

     pstmt.setInt(1, branch_id);

        int rowsDeleted = pstmt.executeUpdate();

        if (rowsDeleted > 0) {
            System.out.println("Branch with Id " + branch_id + " deleted successfully.");
        } else {
            System.out.println("No branch found with Branch Id " + branch_id);
        }

         } catch (Exception e) {
        e.printStackTrace();
    }
}
}