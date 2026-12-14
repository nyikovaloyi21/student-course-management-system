package com.mycompany.programming;
public class Course{
    private String CourseName;
private String CourseCode;
private int MaxStudents;
private  Student[] enrolledStudents;
private int currentEnrolledCount;

public Course(String CourseName,String CourseCode, int MaxStudents){
    this.CourseName=CourseName;
    this.CourseCode=CourseCode;
    this.MaxStudents=MaxStudents;
    this.enrolledStudents=new Student[MaxStudents];
    this.currentEnrolledCount=0;
}public String getCourseName(){ return CourseName;}
public String getCourseCode(){return CourseCode;}
public int getMaxStudents(){return MaxStudents;}
public int getEnrolledStudentCount(){return currentEnrolledCount;
}
    public boolean enrolStudent(Student Student) throws Exception{
        if (currentEnrolledCount >=MaxStudents)
     throw new Exception("enrolment limit reached: "+ CourseName + " is at full capacity(" + MaxStudents + ").");
    for (int i=0; i < currentEnrolledCount; i++){
        if(enrolledStudents[i]!=null && enrolledStudents[i].getStudentId()!=null && Student.getStudentId()!=null){
    if (enrolledStudents[i].getStudentId().equalsIgnoreCase(Student.getStudentId())){
    System.out.println("duplicate Error: Student ID " +Student.getStudentId() + "is already enrolled in " + CourseName + ".");
    return false;
            }
      
    }
}enrolledStudents[currentEnrolledCount]= Student;
currentEnrolledCount++;
System.out.println("success: " + Student.getName() + " successfully enrolled in " + CourseName + ".");
return true;
    }}
    
    

 
    



   

