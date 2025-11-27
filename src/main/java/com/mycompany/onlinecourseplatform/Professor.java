/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Professor extends Instructor{
    private String Department;
    private String ResearchArea;
    
    public Professor(String name, String email, LocalDate datecreated, String instructorid,String department,String ResearchArea) {
        
        super(name, email, datecreated, instructorid);
        this.Department=department;
        this.ResearchArea=ResearchArea;
    }
      public String  getrole(){
        return "Professor";
    }
 public String Displayinfo (){
        String display= name + " " + email + " " + String.valueOf(datecreated)+" "+String.valueOf(instructorid)+" ";
       
        for(int i=0;i<coursestaught.size();i++){
            display=String.valueOf(coursestaught.get(i));
            display+=" ";
        }
      return display+" "+Department+" "+ResearchArea;      
    }
 public void assignResearchArea(String area){
     this.ResearchArea=area;
 }
 
 
     
 
}
