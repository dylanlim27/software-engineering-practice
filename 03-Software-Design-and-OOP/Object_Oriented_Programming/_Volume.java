/*
 * 
 * This program reads length, width and height of a box, computes its volume.
 * 
 * <Type your name here>
 */

import java.util.Scanner; // to use Scanner for data input

class Volume {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter length: ");
    int length = sc.nextInt();
    
    System.out.print("Enter width: ");
    int width = sc.nextInt();
    
    System.out.print("Enter height: ");
    int height = sc.nextInt();
    
    // correct the following two statements
    int volume = length * width;
      System.out.println("Answer is " + volume);
  }
}