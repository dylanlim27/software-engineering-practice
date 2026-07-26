/*
 * 
 * This MyCircle class contains an attribute 'radius',
 * constructor, 2 methods to set/change radius,
 * and another method to compute the area of a circle.
 * 
 * <Lim Jin Zhi, Dylan>
 */

class MyCircle {
  
  // Attribute (Data member)
  private double radius;
  
  // This constructor creates a MyCircle object with zero radius
  public MyCircle() {
    radius = 0;
  }   
  
  // Retrieve radius of a MyCircle object
  public double getRadius() {
    return radius;
  }   
  
  // Set radius of a MyCircle object
  public void setRadius(double rad) {
    radius = rad;
  }
  
  // Compute area of a MyCircle object
  public double computeArea() {
    return Math.PI*radius*radius; 
  }
}