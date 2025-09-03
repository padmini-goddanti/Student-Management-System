/* 
package com.student.services;

import java.util.Scanner;

import com.student.constants.ErrorMessageConstants;
import com.student.constants.LoginConstants;

public class AuthService {
    public static void adminLogin(){
        Scanner sc=new Scanner(System.in);
        String fetched_username=LoginConstants.FETCH_USERNAME;
        String fetched_password=LoginConstants.FETCH_PASSWORD;
        System.out.println("Enter username: ");
        String username=sc.next();
        System.out.println("Enter password: ");
        String password=sc.next();
        if(username.equals(fetched_username)&&password.equals(fetched_password))
        {
                MenuService.displayMenu();       
        }
        else{
            if(!username.equals(fetched_username)){
                System.out.println(ErrorMessageConstants.ERROR_MESSAGE_USERNAME);
            }
            if(!password.equals(fetched_password)){
                 System.out.println(ErrorMessageConstants.ERROR_MESSAGE_PASSWORD);
            }
        }
        sc.close();
    }
}
*/

package com.student.services;

import java.sql.*;
import java.security.MessageDigest;
import java.util.Scanner;

import com.student.constants.ErrorMessageConstants;
import com.student.utils.DatabaseConnection;

public class AuthService {

    public static void adminLogin() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username: ");
        String username = sc.next();
        System.out.println("Enter password: ");
        String password = sc.next();

        if (validateUser(username, password)) {
            System.out.println("Login successful!");
            insertLoginHistory(username);
            MenuService.displayMenu();
        } else {
            System.out.println(ErrorMessageConstants.ERROR_MESSAGE_USERNAME + " or " + ErrorMessageConstants.ERROR_MESSAGE_PASSWORD);
        }

        sc.close();
    }

    
    private static boolean validateUser(String username, String password) {
        String sql = "SELECT password FROM login_users WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedHashedPassword = rs.getString("password");
                String enteredHashedPassword = hashPassword(password);

                return storedHashedPassword.equals(enteredHashedPassword);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

   
    private static void insertLoginHistory(String username) {
        String sql = "INSERT INTO login_history (username) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
