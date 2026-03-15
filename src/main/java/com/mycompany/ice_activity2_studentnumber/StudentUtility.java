package com.mycompany.ice_activity2_studentnumber;

public class StudentUtility {
    
     public void getFullName(String studentName,String studentSurname){

    System.out.println("Enter Your Name:" + studentName);
    
    System.out.println("Enter Your Surname:" + studentSurname);
    
    } 
    
    public void MultipleOfFive(int number){
        
        if (number % 5 == 0) {
            System.out.println(number + " is a multiple of 5.");
        } else {
            System.out.println(number + " is NOT a multiple of 5.");
        }
  
    }
    
    public void ConvertMinutes(int minutes){
        
        int seconds = minutes * 60;
        
        System.out.println(minutes + " minutes is = to " + seconds + " seconds");

    }
    
    public void CalculateAverage(double num1, double num2, double num3, double num4){
        
        double average = (num1 + num2 + num3 + num4) / 4;
        
        System.out.println("Average of numbers: " + average);
    }
    
}
