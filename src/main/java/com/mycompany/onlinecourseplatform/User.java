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
public class User {
   String name;
   String email;
   LocalDate datecreated;
    
    public User(String name,String email, LocalDate datecreated){
        this.name=name;
        this.email=email;
        this.datecreated=datecreated;   
    }
    
    public String Displayinfo (){
        return name + " " + email + " " + datecreated.toString();
    }
    public String updateemail (String newemail){
        this.email=newemail;
        return this.email;
    }
    public double getaccountageindays(){
        return  (LocalDate.now().getDayOfYear() - datecreated.getDayOfYear());
    }
    
    public String getrole(){
        return "his role is User";
    } 
}
