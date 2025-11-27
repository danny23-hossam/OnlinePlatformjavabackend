package com.mycompany.onlinecourseplatform;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OnlineCoursePlatform {
    
    public static void getallstudents(Instructor inst1,List<Student> allstudents) {
     Set<String> printedStudents = new HashSet<>();
    
     for(int i=0;i<inst1.coursestaught.size();i++){
         Course Professorcourse=inst1.coursestaught.get(i);
         
         for(int j=0;j<allstudents.size();j++){
             Student s=allstudents.get(j);
            
             if(s.getenrolledcourses().contains(Professorcourse)&&!printedStudents.contains(s.name)){
                 System.out.println("Professor "+ inst1.name+" teaches "+s.name);
                  printedStudents.add(s.name);
                 break;
             }
         }
         
         
     }
        
}
    
    
     public static void getallinstructors(Student s1,List<Instructor> allinstructors) {
        Set<String> printedStudents = new HashSet<>();
     for(int i=0;i<s1.getenrolledcourses().size();i++){
         Course studentcourse=s1.getenrolledcourses().get(i);
         
         for(int j=0;j<allinstructors.size();j++){
             Instructor inst1=allinstructors.get(j);
             if(inst1.coursestaught.contains(studentcourse)&&!printedStudents.contains(inst1.name)){
                 System.out.println("instructor of  "+ s1.name+" is  "+inst1.name);
                  printedStudents.add(inst1.name);
                 break;
             }
         }
     }
        
}
    public static void main(String[] args) {
       
        SubscriptionTier tier1=SubscriptionTier.Free;
         SubscriptionTier tier2=SubscriptionTier.Premium;
          SubscriptionTier tier3=SubscriptionTier.Elite;
        
       List <Student> allstudents=new ArrayList<>();
        
        List<Instructor> allinstructors=new ArrayList<>();
        System.out.println("=== ONLINE COURSE PLATFORM TEST ===\n");
        
        // SECTION 1 - USERS TESTING
        System.out.println("=== USERS TESTING ===");
        
        // Create regular students
        Student student1 = new Student("Alice Johnson", "alice@email.com", 
                                     LocalDate.of(2023, 1, 15), "S1001");
        allstudents.add(student1);
        Student student2 = new Student("Bob Smith", "bob@email.com", 
                                     LocalDate.of(2023, 3, 20), "S1002");
        allstudents.add(student2);
        // Create premium student
        PremiumStudent premiumStudent = new PremiumStudent("Carol Davis", "carol@email.com", 
                                                         LocalDate.of(2023, 2, 10), "S1003", 
                                                         tier1, LocalDate.of(2024, 12, 31));
        allstudents.add(premiumStudent);
        
        // Create instructor
        Instructor instructor1 = new Instructor("Dr. John Wilson", "john.wilson@email.com", 
                                              LocalDate.of(2022, 5, 1), "I2001");
        
        allinstructors.add(instructor1);
        
        // Create professor
        Professor professor1 = new Professor("Dr. Sarah Miller", "sarah.miller@email.com", 
                                           LocalDate.of(2021, 8, 15), "P3001", 
                                           "Computer Science", "Artificial Intelligence");
        allinstructors.add(professor1);
        
        // Test user information display
        System.out.println("\n--- User Information ---");
         System.out.println( student1.Displayinfo());
        
        System.out.println();
           System.out.println( premiumStudent.Displayinfo());
       
        System.out.println();
         System.out.println( instructor1.Displayinfo());
        System.out.println();
         System.out.println( professor1.Displayinfo());
        
        // Test role methods
        System.out.println("\n--- User Roles ---");
        System.out.println("Student 1 role: " + student1.getrole());
        System.out.println("Premium Student role: " + premiumStudent.getrole());
        System.out.println("Instructor role: " + instructor1.getrole());
        System.out.println("Professor role: " + professor1.getrole());
        
        
        
        
        // Test email update
        System.out.println("\n--- Email Update Test ---");
        System.out.println("Before update: " + student1.email);
        student1.updateemail("alice.new@email.com");
        System.out.println("After update: " + student1.email);
        
        // Test subscription status
        System.out.println("\n--- Premium Student Subscription Test ---");
        System.out.println("Subscription active: " + premiumStudent.isSubscriptionActive());
        
        
        
        
        
        
        
        
        
       // SECTION 2 - COURSES TESTING
      System.out.println("\n\n=== COURSES TESTING ===");
       
        // Create courses
        Course generalCourse = new Course("CS101", "Introduction to Programming", 
                                        "Learn basic programming concepts", instructor1, 3);
        
    OnlineCourse onlineCourse = new OnlineCourse("CS201", "Web Development", 
                                                   "Learn HTML, CSS, JavaScript", instructor1, 4, 
                                                   "Zoom", true);
        
        RecordedCourse recordedCourse = new RecordedCourse("CS301", "Data Structures", 
                                                         "Advanced data structures course", professor1, 4,
                                                         "Udemy", false, 45, 20, LocalDate.of(2023, 9, 1));
        
        OfflineCourse offlineCourse = new OfflineCourse("PHY101", "Physics Lab", 
                                                      "Hands-on physics experiments", professor1, 2,
                                                      "Lab-205", "Science Building", "Mon 2:00-4:00 PM");
        
        // Test course information display
        System.out.println("\n--- Course Information ---");
        System.out.println(generalCourse.displayInfo());
        
        System.out.println();
        System.out.println(onlineCourse.displayInfo());
        System.out.println();
        System.out.println(recordedCourse.displayInfo());
        System.out.println();
     System.out.println(offlineCourse.displayInfo());
        
        
        
        
      // Test course types
        System.out.println("\n--- Course Types ---");
        System.out.println("General course type: " + generalCourse.getType());
        System.out.println("Online course type: " + onlineCourse.getType());
        System.out.println("Recorded course type: " + recordedCourse.getType());
        System.out.println("Offline course type: " + offlineCourse.getType());
        
        // Test course summaries
        System.out.println("\n--- Course Summaries ---");
        System.out.println("General course summary: " + generalCourse.getsummary());
        System.out.println("Online course summary: " + onlineCourse.getsummary());
        
        // Test online course specific methods
        System.out.println("\n--- Online Course Features ---");
        System.out.println("Online course platform: " + onlineCourse.getPlatformName());
        onlineCourse.generateAccessLink("www.thislink.com");
        System.out.println("Access link: " + onlineCourse.displayInfo());
        
        // Test recorded course specific methods
        System.out.println("\n--- Recorded Course Features ---");
        System.out.println("Total video hours: " + recordedCourse.getTotalContentLength());
        System.out.println("Number of lessons: " + recordedCourse.getLessonCount());
        
        // Test offline course specific methods
        System.out.println("\n--- Offline Course Features ---");
        System.out.println("Before location update:");
        System.out.println( offlineCourse.displayInfo());
        
       
        offlineCourse.updatelocation("Lab-305", "New Science Building");
        System.out.println("\nAfter location update:");
        System.out.println(  offlineCourse.displayInfo());
        





    



















        // SECTION 3 - ENROLLMENT AND TEACHING TEST
        System.out.println("\n\n=== ENROLLMENT AND TEACHING TEST ===");
        
        // Enroll students in courses
        student1.enrollinacourse(generalCourse);
        student1.enrollinacourse(onlineCourse);
        student2.enrollinacourse(recordedCourse);
        premiumStudent.enrollinacourse(offlineCourse);
        premiumStudent.enrollinacourse(recordedCourse);
        
        // Add courses to instructors
        instructor1.addcourse(generalCourse);
        instructor1.addcourse(onlineCourse);
        professor1.addcourse(recordedCourse);
        professor1.addcourse(offlineCourse);
        
        // Display enrollment information
        System.out.println("\n--- Student Enrollment ---");
        
        System.out.println(student1.Displayinfo());
        
        System.out.println();
          System.out.println(student2.Displayinfo());
      
        System.out.println();
         System.out.println(premiumStudent.Displayinfo());
        
        System.out.println("\n--- Instructor Courses ---");
        System.out.println(instructor1.Displayinfo());
      
        System.out.println();
          System.out.println(professor1.Displayinfo());
        
        // Test course counts
        System.out.println("\n--- Course Counts ---");
        System.out.println("Student 1 enrolled in " + student1.getEnrolledCourseCount() + " courses");
        System.out.println("Instructor 1 teaches " + instructor1.getCourseCount() + " courses");
        System.out.println("Professor 1 teaches " + professor1.getCourseCount() + " courses");
        
        System.out.println("\n=== TEST COMPLETED ===");
        
        
            getallstudents(professor1, allstudents);
            getallinstructors(premiumStudent,allinstructors);
            
    
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            // SECTION 4 - REVIEW SYSTEM TESTING
System.out.println("\n\n=== REVIEW SYSTEM TESTING ===");

// Create reviews for courses
ReviewRating rating1 = new ReviewRating(generalCourse, student1, ReviewEnum.Good, 5);
ReviewRating rating2 = new ReviewRating(generalCourse, student2, ReviewEnum.Medium, 3);
ReviewRating rating3 = new ReviewRating(onlineCourse, premiumStudent, ReviewEnum.Good, 4);
ReviewRating rating4 = new ReviewRating(recordedCourse, student1, ReviewEnum.Bad, 2);
ReviewRating rating5 = new ReviewRating(recordedCourse, premiumStudent, ReviewEnum.Good, 5);

TextReview textReview1 = new TextReview(generalCourse, student1, ReviewEnum.Good, 
                                      "Excellent introduction to programming! Very well structured.");
TextReview textReview2 = new TextReview(onlineCourse, student2, ReviewEnum.Medium, 
                                      "Good content but the platform had some technical issues.");
TextReview textReview3 = new TextReview(recordedCourse, premiumStudent, ReviewEnum.Good, 
                                      "Amazing course! The recorded lectures are very helpful for revision.");
TextReview textReview4 = new TextReview(offlineCourse, student1, ReviewEnum.Bad, 
                                      "The lab equipment was outdated and sessions were too crowded.");

// Add reviews to courses
generalCourse.addreview(rating1);
generalCourse.addreview(rating2);
generalCourse.addreview(textReview1);

onlineCourse.addreview(rating3);
onlineCourse.addreview(textReview2);

recordedCourse.addreview(rating4);
recordedCourse.addreview(rating5);
recordedCourse.addreview(textReview3);

offlineCourse.addreview(textReview4);

// Add reviews to students' personal review lists
student1.addreview(rating1);
student1.addreview(rating4);
student1.addreview(textReview1);
student1.addreview(textReview4);

student2.addreview(rating2);
student2.addreview(textReview2);

premiumStudent.addreview(rating3);
premiumStudent.addreview(rating5);
premiumStudent.addreview(textReview3);

// Display all reviews for each course
System.out.println("\n--- COURSE REVIEWS SUMMARY ---");

System.out.println("\n" + generalCourse.title + " Reviews:");
System.out.println("Total Reviews: " + generalCourse.getallcoursereviews().size());


for ( int i=0;i<generalCourse.getallcoursereviews().size();i++) {
    Review review=generalCourse.getallcoursereviews().get(i);
    System.out.println("Review number "+(i+1)+" is "+review.getreviewType()+" and student name is "+review.getstudent().name);
  
}




System.out.println("\n" + onlineCourse.title + " Reviews:");
System.out.println("Total Reviews: " + onlineCourse.getallcoursereviews().size());
for ( int i=0;i<onlineCourse.getallcoursereviews().size();i++) {
    Review review=onlineCourse.getallcoursereviews().get(i);
    System.out.println("Review number "+(i+1)+" is "+review.getreviewType()+" and student name is "+review.getstudent().name);
  
}

System.out.println("\n" + recordedCourse.title + " Reviews:");
System.out.println("Total Reviews: " + recordedCourse.getallcoursereviews().size());
for ( int i=0;i<recordedCourse.getallcoursereviews().size();i++) {
    Review review=recordedCourse.getallcoursereviews().get(i);
    System.out.println("Review number "+(i+1)+" is "+review.getreviewType()+" and student name is "+review.getstudent().name);
  
}

System.out.println("\n" + offlineCourse.title + " Reviews:");
System.out.println("Total Reviews: " + offlineCourse.getallcoursereviews().size());
for ( int i=0;i<offlineCourse.getallcoursereviews().size();i++) {
    Review review=offlineCourse.getallcoursereviews().get(i);
    System.out.println("Review number "+(i+1)+" is "+review.getreviewType()+" and student name is "+review.getstudent().name);
  
}
/// Display reviews by each student
System.out.println("\n--- STUDENT REVIEWS ---");

System.out.println("\n" + student1.name + "'s Reviews:");
for (int i=0;i<student1.getmyreviews().size();i++){
    Review review=student1.getmyreviews().get(i);
     System.out.println("Review number "+(i+1)+" is "+review.getreviewType()+" and course name is "+review.getcourse().title);
}

//System.out.println("\n" + student2.name + "'s Reviews:");
//for (Review review : student2.getmyreviews()) {
//    displayReviewDetails(review);
//}
//
//System.out.println("\n" + premiumStudent.name + "'s Reviews:");
//for (Review review : premiumStudent.getmyreviews()) {
//    displayReviewDetails(review);
//}
//
//// Test review updates
//System.out.println("\n--- REVIEW UPDATES TEST ---");
//System.out.println("Before update - Rating: " + rating2.getreviewrating());
//rating2.updatereviewrating(4);
//System.out.println("After update - Rating: " + rating2.getreviewrating());
//
//System.out.println("Before update - Comment: " + textReview2.gettextreview());
//textReview2.updatecomment("Good content! The technical issues were resolved quickly.");
//System.out.println("After update - Comment: " + textReview2.gettextreview());
//
//// Display review statistics
//System.out.println("\n--- REVIEW STATISTICS ---");
//displayCourseReviewStats(generalCourse);
//displayCourseReviewStats(onlineCourse);
//displayCourseReviewStats(recordedCourse);
//displayCourseReviewStats(offlineCourse);

System.out.println("\n=== REVIEW SYSTEM TEST COMPLETED ===");
          
     
    }
}