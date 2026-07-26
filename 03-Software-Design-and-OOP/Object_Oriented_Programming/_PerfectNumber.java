/*
 * 
 * <This program determines if the user's input os a perfect number>
 * 
 * 
 */

import java.util.*;

class PerfectNumber {
  
  public static void main(String[] args) {
    
    System.out.print("Enter a positive integer: ");

    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int sum = 0;
    int i = 1;
    
    while (i <= num/2) {
      if (num % i == 0) {
        sum += i;
      }
      i++;
    }
    
    if (sum == num) {
      System.out.println(num + " is a perfect number");
    } else {
      System.out.println(num + " is not a perfect number, its sum of proper divisors is " + sum);
    }
  }
}