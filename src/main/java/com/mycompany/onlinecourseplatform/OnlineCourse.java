/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

/**
 *
 * @author DELL
 */
public class OnlineCourse extends Course{
    String Platform;
    String accesslink;
    boolean islive;
    public OnlineCourse(String coursecode, String title, String description,Instructor inst1, int credithours,String platform,boolean islive) {
        super(coursecode, title, description,inst1, credithours);
        this.Platform=platform;
     
        this.islive=islive;
    }
    @Override
    public String getType(){
        return "Online Course";
    }
    @Override
     public String displayInfo(){
        return coursecode+" "+title+" "+description+" "+credithours+" "+instructor.name+" "+Platform+" "+accesslink+" "+islive;
    }
     public String getPlatformName(){
         return Platform;
     }
     
     public String generateAccessLink(String link){
         this.accesslink=link;
          return accesslink;
      }

}
