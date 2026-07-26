/*
 * 
 * <Fill in a short description of this program>
 * 
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class BMI {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter your gender (0 for female, 1 for male): ");

    int gender = sc.nextInt();
    
    System.out.print("Enter your weight (kg) and height (m): ");     
    
    double weight = sc.nextDouble();

    double height = sc.nextDouble();

    bodyType(gender, weight, height);

    sc.close();
  
  }
  
  // <Write a short description of the method here>
  public static void bodyType(int gender, double weight, double height) {
    double BMI = (weight / Math.pow(height, 2));

    if (gender == 0) {
      if (BMI <= 19) {
        System.out.println("Stuff yourself with more food!");
      } else if (BMI > 19 && BMI <= 24) {
        System.out.println("Great! Maintain it!");
      } else {
        System.out.println("Time to join the gym!");
      }
    } else {
      if (BMI <= 20) {
        System.out.println("Stuff yourself with more food!");
      } else if (BMI > 20 && BMI <= 25) {
        System.out.println("Great! Maintain it!");
      } else {
        System.out.println("Time to join the gym!");
      }
    }
  }
}
