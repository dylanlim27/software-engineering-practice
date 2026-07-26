/*
 * 
 * This program calculates the hypotenuse for a right angle
 * triangle with known sides a and b.
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class Hypotenuse {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter a and b: ");

    double a = sc.nextDouble();
    double b = sc.nextDouble();
    double c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));
    
    System.out.println("c = " + c);
  }
}