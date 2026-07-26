/*
 * 
 * <This reads how many of the user's integer inputs 
 * are positive>
 * 
 * 
 */

import java.util.Scanner;

class CountPositive {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int countPositive = 0;

    System.out.print("Enter 5 integers: ");
    
    for (int i = 0; i < 5; i++) {
      int number = sc.nextInt();
      if (number > 0) {
        countPositive++;
      }
    }
    
    System.out.println("Count = " + countPositive);
    
    sc.close();
  }
}