/*
 * 
 * <This program estimates the value of pi using the user's input>
 * 
 * 
 */

import java.util.*;

class EstimatePI {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the size of the list: ");
    int size = sc.nextInt();
    int[] list = new int[size];
    
    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      list[i] = sc.nextInt();
    }
    
    System.out.println("Estimated pi = " + String.format("%.4f", estimatePI(list)));
  }

  // <This method checks if there is a pair in the array>
  public static double estimatePI(int[] list) {

    int pidivisor = 0;
    int totalPairs = 0;

    for (int i = 0; i < list.length; i++) {
      for (int j = i + 1; j < list.length; j++) {
          int a = list[i];
          int b = list[j];
      
          while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
          }

          if (a == 1) {
            pidivisor++;
          }
          totalPairs++;
      }
    }
    
    double result = Math.sqrt(6.0 * totalPairs / pidivisor);
    return result;
  
  }
}