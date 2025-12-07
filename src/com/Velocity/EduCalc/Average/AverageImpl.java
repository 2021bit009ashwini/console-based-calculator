package com.Velocity.EduCalc.Average;

import java.util.Scanner;

public class AverageImpl implements Average {

    // Creating Scanner object
    Scanner sc = new Scanner(System.in);

    // Method to read only digits from user
    private int readDigitOnly(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt); // Show message
            input = sc.nextLine();    // Take input as String

            if (input.matches("\\d+")) { // Only digits (0-9) allowed
                return Integer.parseInt(input); // Convert to int and return
            } 
            else {
                System.out.println("Invalid input! Please enter digits only.");
            }
        }
    }

    // Implementation of interface method
    @Override
    public void getAverage() {
        try {
            int num1 = readDigitOnly("Enter the first number >> ");
            int num2 = readDigitOnly("Enter the second number >> ");
            int num3 = readDigitOnly("Enter the third number >> ");

            double average = (num1 + num2 + num3) / 3.0; // Operator usage
            System.out.println("Average is >> " + average);
        } catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
