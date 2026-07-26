/*
 * 
 * <This program asks the users for their age and counts the number of attempts taken>
 * 
 * 
 */

import java.util.*;

class Age {
  
  public static void main(String[] args) {
  
    Scanner sc = new Scanner(System.in);
    int count = 0;
    int age = -1; // Initialise with an invalid age so attempt is always minimum 1, and while loop is activated

    while (age <= 0 || age >= 100) {
      System.out.print("Enter age: ");
      age = sc.nextInt();
      count ++;
    }

    System.out.println("Your age is " + age);
    System.out.println("Number of attempts = " + count);
  }
}