package com.Velocity.EduCalc.Operation;

import java.util.Scanner;

import com.Velocity.EduCalc.Addition.AdditionImpl;
import com.Velocity.EduCalc.Average.AverageImpl;
import com.Velocity.EduCalc.Cube.CubeImpl;
import com.Velocity.EduCalc.Division.DivisionImpl;
import com.Velocity.EduCalc.EvenOdd.EvenOddImpl;
import com.Velocity.EduCalc.Factors.FactorsImpl;
import com.Velocity.EduCalc.Modulus.ModulusImpl;
import com.Velocity.EduCalc.Multiplication.MultiplicationImpl;
import com.Velocity.EduCalc.Square.SquareImpl;
import com.Velocity.EduCalc.Subtraction.SubtractionImpl;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println(" Welcome to console-based application  ");
			System.out.println(" \n 1. Addition of two numbers");
			System.out.println(" 2. Subtraction of two numbers");
			System.out.println(" 3. Multiplication of two numbers");
			System.out.println(" 4. Division of two numbers");
			System.out.println(" 5. Modulus of two numbers");
			System.out.println(" 6. Square of two numbers");
			System.out.println(" 7. Cube of two numbers");
			System.out.println(" 8. Average of two numbers");
			System.out.println(" 9. Factors of two numbers");
			System.out.println(" 10. find Even or Odd number");
	
			boolean continueChoice = true;
			while(continueChoice) {
				System.out.println("\nEnter your choice >> ");
				int choice = sc.nextInt();
				
			switch(choice) {
			case 1: 
				new AdditionImpl().getAddition(); 
			break;
            case 2: 
            	new SubtractionImpl().getSubtraction();
            break;
            case 3: 
            	new MultiplicationImpl().getMultiplication(); 
            break;
            case 4: 
            	new DivisionImpl().getDivision();
            break;
            case 5: 
            	new ModulusImpl().getModulus(); 
            break;
            case 6: 
            	new SquareImpl().getSquare(); 
            break;
            case 7:
            	new CubeImpl().getCube();
            break;
            case 8: 
            	new AverageImpl().getAverage(); 
            break;
            case 9: new FactorsImpl().getFactors(); 
           break;
            case 10:
            	new EvenOddImpl().getEvenOdd();
            break;
            default: 
            	System.out.println("Invalid choice!");
				
			}
			
			System.out.print("\nDo you want to enter another choice- Yes or No: ");
            String again = sc.next();
            if (!again.equalsIgnoreCase("Yes")) {
                continueChoice = false;
                System.out.println("\nThank you for using EduCalc Application!");
		}
		
	}
			sc.close();

 }
}	
