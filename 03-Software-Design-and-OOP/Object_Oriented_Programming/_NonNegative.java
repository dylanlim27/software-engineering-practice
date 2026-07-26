/*
 * 
 * <This program determines if the numbers in the array are positive>
 * 
 * 
 */

import java.util.*;

class NonNegative {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the size of the array: ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }
    
    if (nonNegative(arr)) {
      System.out.println("All array elements are non-negative");
    }
    else {
      System.out.println("Some array elements are negative");
    }
    
  }
  
  // <This determines if there are negative elements in the array are positive >
  public static boolean nonNegative(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] < 0) {
        return false;
      }   
    } 
    return true;
  }    
}
    
    // stub, to be replaced by your code
    
    /* We have seen the word 'stub' many times. What is a 'stub'?
     * 
     * A stub is a method which is incomplete, but has enough code to
     * be compiled and work with other methods. When programmers are writing
     * code together, they frequently use stubs as placeholders until
     * the programmer responsible has finished the work.
     * Even if you are working alone, you may use stubs for certain parts
     * of your code while you are focusing on other parts first. This is the
     * idea of incremental development. 
     * 
     * In a stub, the body of the method usually contains only a comment
     * like 'this is a stub'. If the method needs to return a value in order
     * to compile successfully, the programmer will add a line to return
     * a dummy value, such as zero. 
     */

