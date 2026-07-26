/*
 * 
 * <This program determines if any integer is repeated twice>
 * 
 * 
 */

import java.util.*;

class FindTwice {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the number of elements: ");
    int size = sc.nextInt();
    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }

    int result = findTwice(arr);

    if (result == 0) {
      System.out.println("Array doesn't contain duplicated data");
    } else {
      System.out.println(result + " is the first element that appears at least twice"); 
    }
  }
  
  // <This methods looks for duplicate values in an array>
  public static int findTwice(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
          if (arr[i] == arr[j])
        return arr [i];
      }
    }
    return 0;  // stub
  }
}