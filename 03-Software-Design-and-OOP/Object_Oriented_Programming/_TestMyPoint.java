
/*
 * 
 * This class demonstrates the use of MyPoint class.
 * It reads a double seed and generates 2 points p and q as follows:
 *   p's x-coordinate: divide seed by 17 and take the quotient
 *   p's y-coordinate: divide seed by 53 and take the remainder
 *   q's x-coordinate: divide seed by 11 and take the quotient
 *   q's y-coordinate: divide seed by 41 and take the remainder
 * It then computes, by invoking appropriate member methods of the MyPoint class,
 * the Euclidean distance between the two points, and the area of the
 * rectangle bounded by these 2 points as the opposite corners.
 * 
 */

import java.util.*;

class TestMyPoint {
  
  public static void main (String [] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter seed: ");
    double seed = scanner.nextDouble();
    
    // create point p
    double xp = seed / 17;
    double yp = seed % 53;
    MyPoint p = new MyPoint(xp, yp);

    // create point q
    double xq = seed / 11;
    double yq = seed % 41;
    MyPoint q = new MyPoint(xq, yq);

    System.out.println("p = " + p.toString());
    System.out.println("q = " + q.toString());
    System.out.println("Distance = " + String.format("%.5f", p.distanceTo(q)));
    System.out.println("Area = " + String.format("%.5f", p.computeRectArea(q)));
  }
}