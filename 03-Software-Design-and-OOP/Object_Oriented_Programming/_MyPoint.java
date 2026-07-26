

/*
 * 
 * This class provides various routines to
 * manipulate points in the coordinate plane (x, y).
 * 
 */

class MyPoint {
  
  // The x- and y- coordinates of a point
  private double xCoord, yCoord;
  
  // Constructor
  public MyPoint(double xInit, double yInit) {
    xCoord = xInit;
    yCoord = yInit;
  }
  
  // Return the x-coordinate of a point
  public double getX() {
    return xCoord;  // stub
  }
  
  // Return the y-coordinate of a point
  public double getY() {
    return yCoord;  // stub
  }
  
  // Change the value of the x-coordinate of a point
  public void setX(double x) {
    xCoord = x;
  }
  
  // Change the value of the y-coordinate of a point
  public void setY(double y) {
    yCoord = y;
  }
  
  // Compute the Euclidean distance between 'this' and 'another' points
  public double distanceTo(MyPoint another) {
    double dx = xCoord - another.getX();
    double dy = yCoord - another.getY();
    return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
  }
  
  // Compute the area of a rectangle whose sides are
  // parallel to the x- or y-axis and has 'this' and
  // 'another' points as two opposite corners.
  public double computeRectArea(MyPoint another) {
    double length = Math.abs(xCoord - another.getX());
    double width = Math.abs(yCoord - another.getY());
    return length * width;
  }
  
  // Return string representation of a point
  // Format: (x, y) where x and y are shown in 3 decimal places
  public String toString() {
    return "(" + String.format("%.3f", xCoord) + ", " + String.format("%.3f", yCoord) + ")";
  }
}