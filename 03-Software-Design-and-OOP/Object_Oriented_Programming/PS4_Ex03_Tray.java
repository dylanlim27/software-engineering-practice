/*
 * 
 * A rectangle tray has two attributes: length and width.
 * 
 */

class Tray {
  
  // Attributes
  private double length;
  private double width;
  
  // Constructor
  public Tray(double side1, double side2) {
    length = side1;
    width = side2;
  }
  
  // Fold a tray into halves once, either along the x-axis or the y-axis
  // such that the resulting tray has minimum perimeter.
  public void fold() {
    if (length > width) {
      length = length / 2;
    } else {
      width = width / 2;
    }
  }
  
  // Return the perimeter of a tray object
  public double computePerimeter() {
    return 2*length + 2*width;  // this is a stub
  }
}