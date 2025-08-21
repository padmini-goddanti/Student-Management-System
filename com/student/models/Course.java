package com.student.models;

public class Course {
    private int course_id;
    private String course_name;
    private int duration;
    public Course(int course_id, String course_name, int duration){
        this.course_id=course_id;
        this.course_name=course_name;
        this.duration=duration;
    }
    public Course( String course_name, int duration){
        this.course_name=course_name;
        this.duration=duration;
    }
    public int getCourseId(){
        return this.course_id;
    }
    public void setCourseId(int course_id){
        this.course_id=course_id;
    }
    public String getCourseName(){
        return this.course_name;
    }
    public void setCourseName(String course_name){
        this.course_name=course_name;
    }
    public int getDuration(){
        return this.duration;
    }
    public void setDuration(int duration){
        this.duration=duration;
    }
}
