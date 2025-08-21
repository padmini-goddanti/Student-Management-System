package com.student.services;

import java.util.Scanner;

import com.student.models.Student;
import com.student.repositories.StudentRepo;

public class StudentService {
    public static void registerStudent(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student Name: ");
        String name=sc.next();
        System.out.println("Enter Student Age: ");
        int age=sc.nextInt();
        System.out.println("Enter Student Email-id:");
        String email_id=sc.next();
        System.out.println("Enter Student Phoneno ");
        String phone_no=sc.next();
        System.out.println("Enter Branch-id: ");
        int branch_id=sc.nextInt();
        System.out.println("Enter year of joining: ");
        int year_of_joining=sc.nextInt();
        sc.nextLine();
        Student s=new Student(name,age,email_id,phone_no,branch_id,year_of_joining);
        StudentRepo sr=new StudentRepo();
       boolean inserted=sr.insertStudent(s);
       if(inserted)
       {
        System.out.println(name+" registered succesfully");
       }
       else{
        System.out.println("Registration failed.");
       }
sc.close();
    }
    public static void viewStudents(){
        StudentRepo.viewStudents();
    }
    public static void searchStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll no: ");
        int roll_no=sc.nextInt();
        StudentRepo.searchStudentByRollNo(roll_no);
        sc.close();
    }
    public static void deleteStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll no: ");
        int roll_no=sc.nextInt();
        StudentRepo.deleteStudentByRollNo(roll_no);
        sc.close();
        
    }

}
