package com.student.models;

public class Student {
    private String roll_no;
    private String name;
    private int age;
    private String email_id;
    private String phone_no;
    private int branch_id;
    private int year_of_joining;
    public Student(String roll_no, String name, int age, String email_id, String phone_no, int branch_id, int year_of_joining){
        this.roll_no=roll_no;
        this.name=name;
        this.age=age;
        this.email_id=email_id;
        this.phone_no=phone_no;
        this.branch_id=branch_id;
        this.year_of_joining=year_of_joining;
    }
    public Student( String name, int age, String email_id, String phone_no, int branch_id, int year_of_joining){
        this.name=name;
        this.age=age;
        this.email_id=email_id;
        this.phone_no=phone_no;
        this.branch_id=branch_id;
        this.year_of_joining=year_of_joining;
    }
    public String getRollNo(){
        return this.roll_no;
    }
    public void setRollNo(String roll_no){
        this.roll_no=roll_no;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }
    public int getAge(){
        return this.age;
    }
    public void setAge(int age){
        this.age=age;
    }
    public String getEmailId(){
        return this.email_id;
    }
    public void setEmailId(String email_id){
        this.email_id=email_id;
    }
    public String getPhoneNo(){
        return this.phone_no;
    }
    public void setPhoneNo(String phone_no){
        this.phone_no=phone_no;
    }
    public int getBranch_id(){
        return this.branch_id;
    }
    public void setBranchId(int branch_id){
        this.branch_id=branch_id;
    }
    public int getYearOfJoining(){
        return this.year_of_joining;
    }
    public void setYearOfJoining(int year_of_joining){
        this.year_of_joining=year_of_joining;
    }
}
