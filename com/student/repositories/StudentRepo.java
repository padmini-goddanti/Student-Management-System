package com.student.repositories;

import com.student.models.Student;
import com.student.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentRepo {

    public boolean insertStudent(Student s) {
        String sql = "INSERT INTO students (name, age, email_id, phone_no, branch_id, year_of_joining) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
            
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getEmailId());
            ps.setString(4, s.getPhoneNo());
            ps.setInt(5, s.getBranch_id());
            ps.setInt(6, s.getYearOfJoining());

            int rows = ps.executeUpdate();  // execute insert

            return rows > 0;  

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;  
    }

    public static void viewStudents() {
    String sql = "SELECT * FROM STUDENTS";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            int id = rs.getInt("roll_no");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            String email = rs.getString("email_id");
            String phone = rs.getString("phone_no");
            int branchId = rs.getInt("branch_id");
            int yearOfJoining = rs.getInt("year_of_joining");

            System.out.println("Roll No: "+id+
                               ", Name: " + name +
                               ", Age: " + age +
                               ", Email: " + email +
                               ", Phone: " + phone +
                               ", Branch: " + branchId +
                               ", Year of Joining: " + yearOfJoining);
            System.out.println("--------------------------------------------------------");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public static void searchStudentByRollNo(int roll_no) {
    String sql = "SELECT * FROM STUDENTS WHERE roll_no = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, roll_no);  
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int id = rs.getInt("roll_no");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String email = rs.getString("email_id");
                String phone = rs.getString("phone_no");
                int branchId = rs.getInt("branch_id");
                int yearOfJoining = rs.getInt("year_of_joining");

                System.out.println("Roll No: " + id +
                                   ", Name: " + name +
                                   ", Age: " + age +
                                   ", Email: " + email +
                                   ", Phone: " + phone +
                                   ", Branch: " + branchId +
                                   ", Year of Joining: " + yearOfJoining);
            } else {
                System.out.println("No data found for Roll No: " + roll_no);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public static void deleteStudentByRollNo(int roll_no) {
    String selectSQL = "SELECT * FROM STUDENTS WHERE roll_no = ?";
    String insertDeletedSQL = "INSERT INTO DELETED_STUDENTS (roll_no, name, age, email_id, phone_no, branch_id, year_of_joining) VALUES (?, ?, ?, ?, ?, ?, ?)";
    String deleteSQL = "DELETE FROM STUDENTS WHERE roll_no = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement selectStmt = conn.prepareStatement(selectSQL);
         PreparedStatement insertStmt = conn.prepareStatement(insertDeletedSQL);
         PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL)) {

        // Step 1: Get student details before deleting
        selectStmt.setInt(1, roll_no);
        ResultSet rs = selectStmt.executeQuery();

        if (!rs.next()) {
            System.out.println("No student found with Roll No " + roll_no);
            return;
        }

        // Step 2: Insert into DELETED_STUDENTS
        insertStmt.setInt(1, rs.getInt("roll_no"));
        insertStmt.setString(2, rs.getString("name"));
        insertStmt.setInt(3, rs.getInt("age"));
        insertStmt.setString(4, rs.getString("email_id"));
        insertStmt.setString(5, rs.getString("phone_no"));
        insertStmt.setInt(6, rs.getInt("branch_id"));
        insertStmt.setInt(7, rs.getInt("year_of_joining"));
        insertStmt.executeUpdate();

        // Step 3: Delete from STUDENTS
        deleteStmt.setInt(1, roll_no);
        deleteStmt.executeUpdate();

        System.out.println("Student with Roll No " + roll_no + " moved to DELETED_STUDENTS and deleted from STUDENTS.");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

/* 
    public static void deleteStudentByRollNo(int roll_no) {
    String sql = "DELETE FROM STUDENTS WHERE ROLL_NO = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, roll_no);

        int rowsDeleted = pstmt.executeUpdate();

        if (rowsDeleted > 0) {
            System.out.println("Student with Roll No " + roll_no + " deleted successfully.");
        } else {
            System.out.println("No student found with Roll No " + roll_no);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
*/

}
