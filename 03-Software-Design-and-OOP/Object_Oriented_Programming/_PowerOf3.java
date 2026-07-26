/*
 * 
 * <This program counts how many numbers in a range are a power of 3>
 * 
 * 
 */

import java.util.*;

class PowerOf3 {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter start and end: ");
    int start = sc.nextInt();
    int end = sc.nextInt();
    
  
    System.out.println("Answer = " + countNumbers(start, end));
  }
  
  // Count the number of integers from start to
  // end (both inclusive) that are power of 3
  public static int countNumbers(int start, int end) {
    
    int num = 3, count = 0;

    while (num <= end) {
      if (num >= start) {
        count++;
      }
      num *=3;
    }

    return count;
  }
}