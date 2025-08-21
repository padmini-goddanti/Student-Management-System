package com.student.services;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuService {
    public static void displayMenu() 
    {
        Scanner sc=new Scanner(System.in);
        int a=0;
        try{
            System.out.println("*** STUDENT MANAGEMENT SYSTEM  ***");
            System.out.println("Press number to use student operations");
            System.out.println("----------------------------------------------------");
            System.out.println("1. Student Registration: ");
            System.out.println("2. View all the Students: ");
            System.out.println("3. Search Students");
            System.out.println("4. Delete Student");
            System.out.println("----------------------------------------------------");
            System.out.println("5. Course Registration");
            System.out.println("6. View all the courses");
            System.out.println("7. Search courses");
            System.out.println("8. Delete course");
            System.out.println("----------------------------------------------------");
            System.out.println("9. Branch Registration");
            System.out.println("10. View all the branches");
            System.out.println("11. Search Branch");
            System.out.println("12. Delete Branch");
            System.out.println("13. Exit");
            System.out.println("----------------------------------------------------");
            a=Integer.parseInt(sc.nextLine());
            switch(a){
                case 1:
                System.out.println("STUDENT REGISTRATION");
                StudentService.registerStudent();
                break;
                case 2:
                System.out.println("ALL STUDENTS DATA");
                StudentService.viewStudents();
                break;
                case 3:
                System.out.println("SEARCH STUDENTS");
                StudentService.searchStudent();
                break;
                case 4:
                System.out.println("DELETE STUDENT");
                StudentService.deleteStudent();
                break;
                case 5:
                System.out.println("COURSE REGISTRATION");
                CourseService.registerCourse();
                break;
                case 6:
                System.out.println("ALL COURSES DATA");
                CourseService.viewCourses();
                break;
                case 7:
                System.out.println("SEARCH COURSES");
                CourseService.searchCourse();
                break;
                case 8:
                System.out.println("DELETE COURSE");
                CourseService.deleteCourse();
                break;
                case 9:
                System.out.println("BRANCH REGISTRATION");
                BranchService.registerBranch();
                break;
                case 10:
                System.out.println("ALL BRANCHES DATA");
                BranchService.viewBranches();
                break;
                case 11:
                System.out.println("SEARCH BRANCH");
                BranchService.searchBranch();
                break;
                case 12:
                System.out.println("DELETE BRANCH");
                BranchService.deleteBranch();
                break;
                case 13:
                System.out.println("THANK YOU :-)");
                break;
                default:
                System.out.println("Invalid Choice, please try again");
                break;
            }
        
        }catch(InputMismatchException ie){
            System.out.println("ERROR: You have entered character other than numbers.");
        }
        
    sc.close();
    }
}
