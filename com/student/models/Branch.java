package com.student.models;

public class Branch {
    private int branch_id;
    private String branch_name;
    private int course_id;
    public Branch(int branch_id, String branch_name, int course_id){
        this.branch_id=branch_id;
        this.branch_name=branch_name;
        this.course_id=course_id;
    }
    public Branch(String branch_name, int course_id){        
        this.branch_name=branch_name;
        this.course_id=course_id;
    }
    public int getBranchId(){
        return this.branch_id;
    }
    public void setBranchId(int branch_id){
        this.branch_id=branch_id;
    }
     public String getBranchName(){
        return this.branch_name;
    }
    public void setBranchName(String branch_name){
        this.branch_name=branch_name;
    }
    public int getCourseId(){
        return this.course_id;
    }
    public void setCourseId(int course_id){
        this.course_id=course_id;
    }
}
