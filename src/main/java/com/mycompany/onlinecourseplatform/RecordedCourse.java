/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author DELL
 */
public class RecordedCourse extends OnlineCourse{
  private  int videohours;
  private int numberoflessons;
  private LocalDate releasedate;
    public RecordedCourse(String coursecode, String title, String description,Instructor inst1, int credithours,String platform,boolean islive,int videohours,int numberoflessons,LocalDate releaseDate) {
        super(coursecode, title, description,inst1, credithours,platform,islive);
        this.videohours=videohours;
        this.numberoflessons=numberoflessons;
        this.releasedate=releaseDate;
    }
    public String getType(){
        return "Recorded Course";
    }
   public String displayInfo(){
        return coursecode+" "+title+" "+description+" "+credithours+" "+instructor.name+" "+Platform+" "+accesslink+" "+islive+" "+videohours+"  "+numberoflessons+"  "+releasedate;
    }
   public int getTotalContentLength(){
       return videohours;
   }
   public int getLessonCount()
   {
       return numberoflessons;
   }
}
