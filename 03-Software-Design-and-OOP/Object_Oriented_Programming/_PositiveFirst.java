/*
 * 
 * <This program places the positive numbers in an array first>
 * 
 * 
 * <Lim Jin Zhi, Dylan>
 */

import java.util.*;

class PositiveFirst {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the number of elements: ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }
    
    if (isPositiveFirst(arr)) {
      System.out.println("Positive numbers appear before non-positive numbers");
    } else {
      System.out.println("Some positive numbers appear after non-positive numbers");
  
    }
  }  

  // <This method determines if the positive numbers are in the array first>
  public static boolean isPositiveFirst(int[] arr) {
    boolean foundNonPositive = false;

    for (int value : arr) {
      if (value <= 0) {        
        foundNonPositive = true;
      } else if (foundNonPositive) {
        return false;
      }
    } 
    
    return true;
  }
}