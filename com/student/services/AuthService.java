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
