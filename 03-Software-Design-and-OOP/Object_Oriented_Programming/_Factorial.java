/*
 * 
 * <This program computes the n factorial>
 * 
 * 
 */

import java.util.*;

class Factorial {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter n: ");
    
    int n = sc.nextInt();
    int result = 1;

    for (int i = 1; i <= n; i++) { // calculate factorial using loop
      result *= i;
    }
    
    System.out.print(result);
    System.out.println();
  }
}
