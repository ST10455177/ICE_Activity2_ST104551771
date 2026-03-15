package com.mycompany.ice_activity2_studentnumber;

public class GetFullName {
    
    //It stores the student's na,e and surname
    
    private String studentName;
    
    private String studentSurname;
    
    //I used the getter method for the student name to retreive the student name  

    public String getStudentName() {
        return studentName;
    }
    
    //I used the setter method for the student surname to change student surname private field 

    public void setStudentName(String studentName) {

        this.studentName = studentName;
    }

    public String getStudentSurname() {
        return studentSurname;
    }

    public void setStudentSurname(String studentSurname) {
        this.studentSurname = studentSurname;
    }
    
    public GetFullName(String studentName,String studentSurname){
        
        this.studentName = studentName;
        
        this.studentSurname = studentSurname;
        
    }
    
    //This prints out the student's details as output
    
    public void printStudentDetails(){

        System.out.println("Student Name:" + studentName);
 
        System.out.println("Student Surname:" + studentSurname);

    }
    
}
