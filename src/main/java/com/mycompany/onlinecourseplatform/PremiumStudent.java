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
public class PremiumStudent  extends Student {
    private SubscriptionTier subscriptiontier;
    private LocalDate subscriptionExpiryDate;
    
    public PremiumStudent(String name, String email, LocalDate datecreated, String studentid,SubscriptionTier subsScriptiontier,LocalDate subscriptionExpiryDate) {
        super(name, email, datecreated, studentid);
        this.subscriptiontier=subsScriptiontier;
        this.subscriptionExpiryDate=subscriptionExpiryDate;
        
    }
    public String getrole(){
        return " his role is Premium student";   
    }
      @Override
   public String Displayinfo (){
       String display= name + " " + email + " " + datecreated.toString()+" "+this.getstudentid()+" "+String.valueOf(getEnrolledCourseCount())+" "+subscriptiontier+" "+subscriptionExpiryDate.toString();
          for(int i=0;i<this.getenrolledcourses().size();i++){
            display+=" ";
            display+=this.getenrolledcourses().get(i).title;
            display+=" ";
        }
      return display;  
    }
   public void upgradTier(SubscriptionTier newtier){
       this.subscriptiontier=newtier; 
   }
   public boolean  isSubscriptionActive(){
     if( subscriptionExpiryDate.compareTo(datecreated)>0){
         return true;
     }
     return false;
   }

}
