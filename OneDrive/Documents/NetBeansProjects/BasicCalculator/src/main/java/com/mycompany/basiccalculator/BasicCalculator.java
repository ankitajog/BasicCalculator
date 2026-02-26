
package com.mycompany.basiccalculator;

import java.util.Scanner;

public class BasicCalculator {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            char choice;
            
            do {
                // Taking user input
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();
                
                System.out.println("Choose an operation:");
                System.out.println("+ for Addition");
                System.out.println("- for Subtraction");
                System.out.println("* for Multiplication");
                System.out.println("/ for Division");
                
                char operator = sc.next().charAt(0);
                double result;
                
                // Using conditionals
                switch (operator) {
                    case '+' -> {
                        result = num1 + num2;
                        System.out.println("Result = " + result);
                    }
                        
                    case '-' -> {
                        result = num1 - num2;
                        System.out.println("Result = " + result);
                    }
                        
                    case '*' -> {
                        result = num1 * num2;
                        System.out.println("Result = " + result);
                    }
                        
                    case '/' -> {
                        if (num2 != 0) {
                            result = num1 / num2;
                            System.out.println("Result = " + result);
                        } else {
                            System.out.println("Error: Division by zero is not allowed.");
                        }
                    }
                        
                    default -> System.out.println("Invalid operator!");
                }
                
                // Loop control
                System.out.print("Do you want to continue? (y/n): ");
                choice = sc.next().charAt(0);
                
            } while (choice == 'y' || choice == 'Y');
        }
        System.out.println("Calculator closed.");
    }
}