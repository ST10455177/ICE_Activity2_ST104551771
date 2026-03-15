package com.mycompany.ice_activity2_studentnumber;

import java.util.Scanner;

public class ConvertMinutes {

    public static int convertMinutesToSeconds(int minutes) {
        
        return minutes * 60;
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter minutes to convert into seconds: ");
        
        int minutes = scanner.nextInt();

        int seconds = convertMinutesToSeconds(minutes);

    }

}
