package com.student.services;

import java.util.Scanner;

import com.student.models.Course;
import com.student.repositories.CourseRepo;


public class CourseService {
    public static void registerCourse(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Course Name: ");
        String course_name= sc.next();
        System.out.println("Enter Duration: ");
        int duration=sc.nextInt();
       Course c=new Course(course_name,duration);
       CourseRepo cr=new CourseRepo();
        boolean inserted=cr.insertCourse(c);
        if(inserted)
       {
        System.out.println(course_name+" registered succesfully");
       }
       else{
        System.out.println("Registration failed.");
       }
sc.close();
}

    public static void viewCourses() {
        CourseRepo.viewCourses();
    }

    public static void searchCourse() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Course Id: ");
        int course_id=sc.nextInt();
        CourseRepo.searchCourseByCourseId(course_id);
        sc.close();
    }

    public static void deleteCourse() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Course Id: ");
        int course_id=sc.nextInt();
        CourseRepo.deleteCourseByCourseId(course_id);
        sc.close();
    }
}