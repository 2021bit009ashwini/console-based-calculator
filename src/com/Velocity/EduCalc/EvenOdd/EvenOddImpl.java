package com.Velocity.EduCalc.EvenOdd;

import java.util.Scanner;

public class EvenOddImpl implements EvenOdd {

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
            } else {
                System.out.println("Invalid input! Please enter digits only.");
            }
        }
    }

    // Implementation of interface method
    @Override
    public void getEvenOdd() {
        try {
            int num = readDigitOnly("Enter the number >> ");

            if (num % 2 == 0) {
                System.out.println(num + " is Even.");
            } 
            else {
                System.out.println(num + " is Odd.");
            }
        } 
        catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
