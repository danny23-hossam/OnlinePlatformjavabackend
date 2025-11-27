/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

/**
 *
 * @author DELL
 */
public abstract class Review {
   private Course course;
  private  Student student;
   private ReviewEnum review;
    
    public Review(Course c ,Student s,ReviewEnum review){
        this.course=c;
        this.student=s;
        this.review=review;    
    }
    
    public Course getcourse(){
        return course;
        
    }
    public Student getstudent(){
        return student;
    }
    public ReviewEnum getreviewType(){
        return review;
    }
    
   
    
    
}
