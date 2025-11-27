/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Student extends User {
    private List <Review> myreviews=new ArrayList<>();
  private  String studentid;
   private  List <Course> enrolledcourses= new ArrayList<>();
    
    public Student(String name, String email, LocalDate datecreated,String studentid) {
        super(name, email, datecreated);
        this.studentid=studentid;
    }
    @Override
    public String getrole(){
        return " his role is student";   
    }
     @Override
   public String Displayinfo (){
        String display= name + " " + email + " " + datecreated.toString()+" "+studentid+" "+String.valueOf(getEnrolledCourseCount());
        for(int i=0;i<enrolledcourses.size();i++){
            display+=" ";
            display+=enrolledcourses.get(i).title;
            display+=" ";
        }
      return display;  
    }
   
   public void enrollinacourse(Course c){
       enrolledcourses.add(c);
       
   }
   public int getEnrolledCourseCount(){
       return enrolledcourses.size();
   }
   
   public List<Course>getenrolledcourses(){
       return this.enrolledcourses;
   }
   
   public String getstudentid(){
       return this.studentid;
   }
   public void addreview(Review review){
       myreviews.add(review);
       
   }
   public List<Review> getmyreviews(){
       return myreviews;
   }
   
   
}
