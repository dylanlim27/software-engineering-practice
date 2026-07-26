/*
 * 
 * <This program reads an array of integers and reverse the 
 * values in the array>
 * 
 * 
 */

import java.util.*;

class ReverseArray {
  
  public static void main(String[] args) {
    
    int[] arr = readArray();
    
    reverseArray(arr);
    
    System.out.print("Reversed: [");

    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i]);

      
      if (i < arr.length - 1) {
          System.out.print(", "); 
      }
    }
  
    System.out.print("]"); 
    System.out.println();
  }
  
  // Read and return an array
  public static int[] readArray() {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("How many values in the array? ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " values: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }
    
    return arr;
  }
  
  // <This method reverses the array>
  public static void reverseArray(int[] arr) {
    int start = 0;
    int end = arr.length - 1;

    for (int i = 0; i < arr.length; i++)
      while (start < end) {
      int temp = arr[start];
      arr[start] = arr[end];
      arr[end] = temp;
      start++;
      end--;
    }
  }
}