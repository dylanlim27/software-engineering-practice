/*
 * 
 * This program computes the amount earned given principal amount,
 * interest rate, and number of years, based on compound interest.
 * 
 * <Type your name here>
 */

import java.util.*;

class Investment {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter principal amount: ");

    double principalAmount = sc.nextDouble();
    
    System.out.print("Enter interest rate   : ");
    
    double interestRate = sc.nextDouble();
    
    System.out.print("Enter number of years : ");
    
    double numberOfYears = sc.nextDouble();

    double amount = ((principalAmount * (1 - Math.pow((interestRate / 100),(numberOfYears+1)))) / (1 - (interestRate / 100)));
    
    System.out.printf("Amount = $%.2f", amount);
  }
}