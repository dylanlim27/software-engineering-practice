/*
 * 
 * <This program checks if two different array elements equates to the key>
 * 
 * 
 */

import java.util.*;

class Pair {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the number of distinct elements: ");
    int size = sc.nextInt();
    int[] arr = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextInt();
    }
    
    System.out.print("Enter key: ");
    int key = sc.nextInt();

    boolean result = checkPair(arr, key);

    if (result == true) {
      System.out.println("Exist");
    } else {
      System.out.println("Not exist");
    }
  }
  
  // <This method checks if there is a pair in the array>
  public static boolean checkPair(int[] arr, int key) {
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
          if (arr[i] + arr[j] == key) {
            return true;
          }
      }
    }
    return false;
  }
}