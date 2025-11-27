/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

import java.time.LocalDate;

/**
 *
 * @author DELL
 */
public class OfflineCourse extends Course{
   private String roomnumber;
   private String building;
   private String scheduele;
    
    public OfflineCourse(String coursecode, String title, String description,Instructor inst1, int credithours,String roomnumber,String building,String scheduele) {
        super(coursecode, title, description,inst1, credithours);
        this.roomnumber=roomnumber;
        this.building=building;
        this.scheduele=scheduele;
    }
    
      public String displayInfo(){
        return coursecode+" "+title+" "+description+" "+credithours+" "+this.instructor.name+" "+roomnumber+" "+building+" "+scheduele;
    }
    public String getType(){
        return "Offline Course";
    }
    public void updatelocation(String room,String building){
        this.roomnumber=room;
        this.building=building;
    }
    public void updateSchedule(String newSchedule){
        this.scheduele=newSchedule;
        
    }
}
