package com.mycompany.ice_activity2_studentnumber;

import java.util.Scanner;

public class MultipleOfFive {

    public static boolean isMultipleOfFive(int number) {
        
        return number % 5 == 0;
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to check if it is a multiple of 5: ");
        
        int number = scanner.nextInt(); 

        boolean result = isMultipleOfFive(number);
        
        System.out.println(number + " is multiple of 5? " + result);

        if (number % 5 == 0) {
            
            assert result == true : "Error: number is multiple of 5, but method returned false";
        } 
        else {
            
            assert result == false : "Error: number is not multiple of 5, but method returned true";
        }

        System.out.println("Assertion passed!");

    }
}