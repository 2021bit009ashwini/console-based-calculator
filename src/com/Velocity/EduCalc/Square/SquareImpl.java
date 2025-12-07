package com.Velocity.EduCalc.Square;

import java.util.Scanner;

public class SquareImpl implements Square {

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
    public void getSquare() {
        try {
            int num = readDigitOnly("Enter the number >> ");
            int square = num * num; // square calculation
            System.out.println("square is >> " + square);
        } catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
