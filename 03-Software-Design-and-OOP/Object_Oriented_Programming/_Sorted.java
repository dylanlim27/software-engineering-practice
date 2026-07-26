/*
 * 
 * <This program determines if the array is sorted in non-decreasing order>
 * 
 * 
 */

import java.util.*;

class Sorted {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the size of the array: ");
    int size = sc.nextInt();

    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }

    if (isSorted(arr)) {
      System.out.println("Given array is sorted.");
    } else {
      System.out.println("Given array is not sorted.");
    }

    sc.close();
  }
  
  // <This method determines if the elements in the array are sorted in non-descending order>
  public static boolean isSorted(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
      if (arr[i] > arr[i+1]) {
        return false;
      }   
    } 
    return true;
  }
}
