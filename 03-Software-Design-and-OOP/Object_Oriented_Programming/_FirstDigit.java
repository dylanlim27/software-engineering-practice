/*
 * 
 * <This program prints out the first digit of an integer>
 * 
 * 
 */

import java.util.*;

class FirstDigit {
  
  public static void main(String[] args) {
    
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter an integer: ");

    int num = sc.nextInt();

    for (int i = 1; num >= 10; i++) {
      num = num / 10;
    }
    
    System.out.println("Leftmost digit is " + num);
  }
}