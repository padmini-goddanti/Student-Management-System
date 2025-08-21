package com.student.repositories;

import com.student.models.Course;
import com.student.utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CourseRepo{

    public boolean insertCourse(Course c){
        String sql = "INSERT INTO courses(course_name, duration) " +
                     "VALUES (?, ?)" ;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getDuration());
        

            int rows = ps.executeUpdate();  // execute insert

            return rows > 0;  // true if at least 1 row inserted

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;  // insertion failed
    }
    public static void viewCourses() {
    String sql = "SELECT * FROM COURSES";

    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            int id = rs.getInt("course_id");
            String name = rs.getString("course_name");
            int duration = rs.getInt("duration");
        
            System.out.println("Course Id: " +id+
                               ", Course Name: " +name+
                               ", Duration: " +duration);
            System.out.println("--------------------------------------------------------");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
     public static void searchCourseByCourseId(int course_id) {
     String sql = "SELECT * FROM COURSES WHERE course_id = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, course_id);  // safer than string concatenation
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int id = rs.getInt("course_id");
                String name = rs.getString("course_name");
                int duration = rs.getInt("duration");
        
                  System.out.println("Course Id: " +id+
                               ", Course Name: " +name+
                               ", Duration: " +duration);
                 } else {
                System.out.println("No data found for Course Id: " + course_id);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public static void deleteCourseByCourseId(int course_id) {
    String sql = "DELETE FROM COURSES WHERE COURSE_ID = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

     pstmt.setInt(1, course_id);

        int rowsDeleted = pstmt.executeUpdate();

        if (rowsDeleted > 0) {
            System.out.println("Course with Id " + course_id + " deleted successfully.");
        } else {
            System.out.println("No course found with Course Id " + course_id);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
