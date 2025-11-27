/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.onlinecourseplatform;

/**
 *
 * @author DELL
 */
public class ReviewRating extends Review{
    int rating;
    
    public ReviewRating(Course c, Student s, ReviewEnum review,int number) {
        super(c, s, review);
        this.rating=number;
    }
    public int getreviewrating(){
        return rating;
    }
    public void updatereviewrating(int rating){
        this.rating=rating;
        
    }
}
