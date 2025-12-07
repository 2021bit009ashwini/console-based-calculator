package com.Velocity.EduCalc.Subtraction;

import java.util.Scanner;

public class SubtractionImpl implements Subtraction {

    // creating Scanner objects
    Scanner sc = new Scanner(System.in);

    // Method to read only digits from user
    private int readDigitOnly(String prompt) {
        String input;
        while (true) {  
            System.out.print(prompt); //show message
            input = sc.nextLine(); // take input as String

            if (input.matches("\\d+")) { // Only digits (0-9) allowed
                return Integer.parseInt(input); //convert to int and return
            } 
            else {
                System.out.println("Invalid input! Please enter digits only.");
            }
        }
    }

    // Implementation of interface method
    @Override
    public void getSubtraction() {
        try {
            int num1 = readDigitOnly("Enter the first number >> ");
            int num2 = readDigitOnly("Enter the second number >> ");

            int diff = num1 - num2; // Operator usage
            System.out.println("Subtraction is >> " + diff);
        } catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
