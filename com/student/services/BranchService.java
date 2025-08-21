package com.student.services;

import java.util.Scanner;

import com.student.models.Branch;
import com.student.repositories.BranchRepo;

public class BranchService {
    public static void registerBranch(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Branch Name: ");
        String branch_name= sc.next();
        System.out.println("Enter Course-Id: ");
        int course_id=sc.nextInt();
        Branch b=new Branch(branch_name,course_id);
        BranchRepo br=new BranchRepo();
        boolean inserted=br.insertBranch(b);
        if(inserted)
       {
        System.out.println(branch_name+" registered succesfully");
       }
       else{
        System.out.println("Registration failed.");
       }
sc.close();
}

    public static void viewBranches() {
      BranchRepo.viewBranches();   
    }

    public static void searchBranch() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Branch Id: ");
        int branch_id=sc.nextInt();
        BranchRepo.searchBranchByBranchId(branch_id);
        sc.close();
    }

    public static void deleteBranch() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Branch Id: ");
        int branch_id=sc.nextInt();
        BranchRepo.deleteBranchByBranchId(branch_id);
        sc.close();
    }
}