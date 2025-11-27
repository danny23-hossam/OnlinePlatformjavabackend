/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Course {
    List <Review> reviews=new ArrayList<>(); 
    String coursecode;
    String title;
    String description;
    int credithours;
    Instructor instructor;
    
    public Course(String coursecode,String title,String description,Instructor inst1,int credithours){
        this.coursecode=coursecode;
        this.title=title;
        this.description=description;
        this.credithours=credithours;
        this.instructor=inst1;
      
    }
    
    public String displayInfo(){
        return coursecode+" "+title+" "+description+" "+credithours+" "+instructor.name;
    }
    public String getType(){
        return "General Course";
    }
    public void assignInstructor(Instructor updateinstructor){
        this.instructor=updateinstructor;
        
    }
    public String getsummary(){
        return title+" "+instructor.name+" "+credithours;
    }
    
    public void addreview(Review review){
        reviews.add(review);
        
    }
    public List<Review> getallcoursereviews(){
        return reviews;
    }
}
