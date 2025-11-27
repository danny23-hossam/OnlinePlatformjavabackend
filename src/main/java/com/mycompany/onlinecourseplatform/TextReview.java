/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

/**
 *
 * @author DELL
 */
public class TextReview extends  Review{
    String comment;
   
    public TextReview(Course c,Student s,ReviewEnum Enum,String comment ){
        super(c,s,Enum);
        this.comment=comment;
    }
    public String gettextreview(){
        return comment;
    }
    public void updatecomment(String comment){
        this.comment=comment;
    }
}
