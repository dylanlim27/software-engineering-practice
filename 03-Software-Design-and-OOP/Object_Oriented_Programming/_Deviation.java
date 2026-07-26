/*
 * 
 * <This program determines the standard deviation for the numbers in an array>
 * 
 * 
 * <Lim Jin Zhi, Dylan>
 */

import java.util.*;
import java.text.*;

class Deviation {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter the size of the array: ");
    int size = sc.nextInt();
    double[] arr = new double[size];

    System.out.print("Enter " + size + " elements: ");
    for (int i = 0; i < size; i++) {
      arr[i] = sc.nextDouble();
    }
    
    double stddev = computeDeviation(arr);
    System.out.println("Standard deviation is: " + String.format("%.2f", stddev));
  }
  
  // <This method computes the standard deviation>
  public static double computeDeviation(double[] val) {
    double average = average(val);
    double dev = 0;

    for (int i = 0; i < val.length; i++) {
      dev += Math.pow((val[i]-average),2);
    }

    double stddev = Math.sqrt(dev/val.length);
    return stddev;
  }
  
  // <This method computes the average of the array>
  public static double average(double[] val) {
    double sum = 0;
    
    for (int i = 0; i < val.length; i++) {
      sum += val[i];
    }
    return sum / val.length;
  }
}