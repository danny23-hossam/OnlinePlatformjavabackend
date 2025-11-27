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
public class Instructor extends User {
    String instructorid;
  List <Course> coursestaught= new ArrayList<>();
    public Instructor(String name, String email, LocalDate datecreated,String instructorid) {
        super(name, email, datecreated);
        this.instructorid=instructorid;
    }
    public String  getrole(){
        return "Instructor";
    }
 public String Displayinfo (){
        String display= name + " " + email + " " + String.valueOf(datecreated)+" "+String.valueOf(instructorid)+" ";
       
        for(int i=0;i<coursestaught.size();i++){
            display+=coursestaught.get(i).title;
            display+=" ";
        }
      return display;      
    }
 public void addcourse(Course c){
     coursestaught.add(c);
 }
 public int  getCourseCount(){

         return coursestaught.size();
     
 }

}
