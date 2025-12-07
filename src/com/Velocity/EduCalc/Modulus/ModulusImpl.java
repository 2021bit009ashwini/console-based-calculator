package com.Velocity.EduCalc.Modulus;

import java.util.Scanner;

public class ModulusImpl implements Modulus {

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
    public void getModulus() {
        try {
            int num1 = readDigitOnly("Enter the first number >> ");
            int num2 = readDigitOnly("Enter the second number >> ");

            int modulus = num1 % num2; // Operator usage
            System.out.println("Modulus is >> " + modulus);
        } catch (NumberFormatException e) {
            System.out.println("Error in number format: " + e.getMessage());
        }
    }
}
