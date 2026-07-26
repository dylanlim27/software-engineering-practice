/*
 * 
 * This program estimates the temperature in a freezer 
 * given the elapsed time (hours) since a power failure.
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class Freezer {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter hours and minutes since power failure: ");
    
    // read hours and minutes one by one
    
    int hours = sc.nextInt();
    int minutes = sc.nextInt();
    double temperature = ((4 * Math.pow(hours, 2)/(hours +2)) - 20);
    
    System.out.println("Temperature in freezer = " + temperature);
  }
}