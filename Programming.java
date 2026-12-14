/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programming;


import java.util.Scanner;
public class Programming {
   public static void main(String[]args){
       Scanner input= new Scanner(System.in);
     try {
         System.out.print("Enter Course name: ");
         String CourseName=input.nextLine();
         
         System.out.print("Enter Course code: ");
         String CourseCode=input.nextLine();
         
         System.out.print("Enter max students: ");
         int MaxStudents=input.nextInt();
         input.nextLine();
         
         Course course=new Course(CourseName, CourseCode, MaxStudents);
         while(true){
             System.out.print("\n enter student name(or type 'done' to finish): ");
      String name=input.nextLine();
      if (name.equalsIgnoreCase("done"))break;
         System.out.print("enter Student ID: ");
         String StudentId=input.nextLine();
         Student s1=new Student(name,StudentId);
         boolean ok=course.enrolStudent(s1);
         if(ok){
             System.out.println("success: "+ name+" is enrolled total: "+ course.getEnrolledStudentCount());
         }
         } System.out.println("\nFinal enrolled: "+ course.getEnrolledStudentCount()+"/"+course.getMaxStudents());
        
     }
     catch (Exception e){
         System.out.println(e.getMessage());
     }
     input.close();
   }
}
                      

