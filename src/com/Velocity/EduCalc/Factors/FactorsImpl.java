package com.Velocity.EduCalc.Factors;

import java.util.Scanner;

public class FactorsImpl implements Factors {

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
    public void getFactors() {
        try {
            int num = readDigitOnly("Enter the number >> ");

            System.out.print("Factors of " + num + " are >> ");
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    System.out.print(i + " ");
                }
            }
            System.out.println(); // Move to new line after printing factors
        } catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
