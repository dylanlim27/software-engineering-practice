/*
 * 
 * This program computes the centroid (G) of a triangle
 * given the coordinates of three vertices.
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class TriangleCentroid {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Coordinates of 1st vertex: ");

    double vertexOneX = sc.nextDouble();
    double vertexOneY = sc.nextDouble();
    
    System.out.print("Coordinates of 2nd vertex: ");

    double vertexTwoX = sc.nextDouble();
    double vertexTwoY = sc.nextDouble();
    
    System.out.print("Coordinates of 3rd vertex: ");

    double vertexThreeX = sc.nextDouble();
    double vertexThreeY = sc.nextDouble();

    double calculateCentroidX = (vertexOneX + vertexTwoX + vertexThreeX) / 3;
    double calculateCentroidY = (vertexOneY + vertexTwoY + vertexThreeY) / 3;
    
    System.out.printf("Coordinates of centroid = (%.2f, %.2f)" , calculateCentroidX, calculateCentroidY);
  }
}