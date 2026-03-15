package com.mycompany.ice_activity2_studentnumber;

import java.util.Scanner; 

public class CalculateAverage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        
        double num2 = scanner.nextDouble();

        System.out.print("Enter third number: ");
        
        double num3 = scanner.nextDouble();

        double sum = num1 + num2 + num3;

        double average = sum / 3;

        System.out.println("The average is: " + average);

        scanner.close();
    }
}

