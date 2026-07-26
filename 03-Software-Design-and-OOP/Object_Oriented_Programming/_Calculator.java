/*
 * 
 * This program implements a simple calculator that can perform
 * addition, subtraction, multiplication and division on integers.
 * 
 */

import java.util.*;
import java.text.*;

class Calculator {
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    // Ask for the number of operations
    System.out.print("Enter the number of operations: ");
    int numOperations = scanner.nextInt();
    
    // Consume the remaining newline character after nextInt()
    scanner.nextLine();
    
    // Loop through the number of operations
    for (int i = 0; i < numOperations; i++) {
      // Read the operation
      String operation = scanner.nextLine();
      
      // Split the operation into operands and operator
      String[] parts = operation.split(" ");
      
      int operand1 = Integer.parseInt(parts[0]);
      String operator = parts[1];
      int operand2 = Integer.parseInt(parts[2]);
      
      double result = 0;
      
      // Perform the operation based on the operator
      switch (operator) {
        case "+":
          result = operand1 + operand2;
          break;
        case "-":
          result = operand1 - operand2;
          break;
        case "*":
          result = operand1 * operand2;
          break;
        case "/":
          result = (double) operand1 / operand2;
          break;
        default:
          System.out.println("Invalid operator.");
          continue;
      }
      
      // Format the result for division to 2 decimal places
      if (operator.equals("/")) {
        System.out.printf("%d %s %d = %.2f\n", operand1, operator, operand2, result);
      } else {
        // For other operations, print the result as an integer
        System.out.printf("%d %s %d = %.0f\n", operand1, operator, operand2, result);
      }
    }
    
    scanner.close();
  }
}
 