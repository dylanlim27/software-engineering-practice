/*
 * 
 * This program computes the area of the given composite shape.
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class CompositeShape {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter length of rectangle: ");
    double length = sc.nextDouble();
    
    System.out.print("Enter width of rectangle: ");
    double width = sc.nextDouble();

    double areaRectangle = length * width;

    double areaSemicircle = 0.5 * Math.PI * Math.pow(length/2 , 2);

    double totalArea = areaRectangle + areaSemicircle;

    System.out.println("Area = " + String.format("%.4f", totalArea));
  }
}
