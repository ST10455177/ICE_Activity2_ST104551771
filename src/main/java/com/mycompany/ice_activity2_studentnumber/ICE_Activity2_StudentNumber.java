package com.mycompany.ice_activity2_studentnumber;

import java.util.Scanner;

public class ICE_Activity2_StudentNumber {

    public static void main(String[] args) {
        //I used the scanner object to read the input from the keyboard
        
        Scanner scanner = new Scanner(System.in);
        
        //This is the first name input
        
        System.out.print("Enter your first name: ");
        
        //It reads the name input as a String varaible
        
        String studentName = scanner.nextLine();

        System.out.print("Enter your surname: ");
        
        String studentSurname = scanner.nextLine();
        
        // The multiples of five
        
        System.out.print("Enter first number to check if multiple of 5: ");
        
        int num1 = scanner.nextInt();
        
        if (num1 % 5 == 0) {
            
            //The output value will prompt as a multiple of 5 
            
            System.out.println(num1 + " is A multiple of 5.");
            
        } 
        else {
            
            //The output value will prompt as not multiple of 5
            
            System.out.println(num1 + " is NOT a multiple of 5.");
            
        }
        
        int num2 = scanner.nextInt();
        
        if (num2 % 5 == 0) {
            
            System.out.println(num2 + " is A multiple of 5.");
            
        } 
        else {
            
            System.out.println(num2 + " is NOT a multiple of 5.");
        }
        
        int num3 = scanner.nextInt();
        
        if (num3 % 5 == 0) {
            
            System.out.println(num3 + " is A multiple of 5.");
            
        } 
        else {
            
            System.out.println(num3 + " is NOT a multiple of 5.");
        }

        System.out.println("Enter 3 numbers to calculate the average:");
        
        //The four double values
        
        double avg1 = scanner.nextDouble();
        
        double avg2 = scanner.nextDouble();
        
        double avg3 = scanner.nextDouble();
        
        double avg4 = scanner.nextDouble();
        
        //This calculates the average sum of numbers divided by 4

        double average = (avg1 + avg2 + avg3 + avg4) / 4;
        
        System.out.println("The average is : " + average);

        System.out.print("Enter minutes to convert to seconds: ");
        
        int minutes = scanner.nextInt();
        
        //It converts minutes into seconds
        
        int seconds = minutes * 60;
        
        System.out.println(minutes + " minutes = " + seconds + " seconds");
        
    }
}

