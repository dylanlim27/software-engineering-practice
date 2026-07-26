/*
 * 
 * This program prints out time in hours and minutes.
 * 
 * <Type your name here>
 */

import java.util.Scanner;   // to use Scanner for data input

class TimeConversion {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter time in minutes: ");
    int time = sc.nextInt();
    int minutes = time%60;
    int hours = time/60;
    
    System.out.println(hours + " hours and " + minutes + " minutes");
  }
}