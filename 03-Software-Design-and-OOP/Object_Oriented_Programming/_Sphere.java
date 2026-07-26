/*
 * 
 * A sphere has one attribute: radius
 * 
 * <Lim Jin Zhi, Dylan>
 */

class Sphere {
  
  // Attribute
  private double radius;

  // Constructor
  public Sphere(double rad) {
    radius = rad;
  }
  
  // Return radius of a Sphere object
  public double getRadius() {
    return radius;  // this is a stub
  }
  
  // Return diameter of a Sphere object
  public double computeDiameter() {
    return radius*2;  // this is a stub
  }
  
  // Return circumference of a Sphere object
  public double computeCircumference() {
    return computeDiameter()*Math.PI;  // this is a stub
  }
  
  // Return surface area of a Sphere object
  public double computeSurfaceArea() {
    return 4*Math.PI*Math.pow(getRadius(),2);  // this is a stub
  }
  
  // Return volume of a Sphere object
  public double computeVolume() {
    return (4.0/3.0)*Math.PI*Math.pow(radius,3);  // this is a stub
  }
}