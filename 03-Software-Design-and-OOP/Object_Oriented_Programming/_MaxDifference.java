/*
 * 
 * <This program finds the biggest diffence between adjacent array elements>
 * 
 * 
 */

import java.util.*;

class MaxDifference {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the size of the array: ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }
    
    System.out.println("Max difference = " + maxDifference(arr));
  }
  
  // <This method finds the difference for every adjacent array element>
  public static int maxDifference(int[] arr) {
    int max = Integer.MIN_VALUE;

    for (int i = 0; i < arr.length - 1; i++) {
        int difference = Math.abs(arr[i] - arr[i+1]);

        if (difference > max) {
          max = difference;
      }   
    } 

    return max;
  }
}