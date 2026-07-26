/*
 * 
 * <This program determines if the user's input is a perfect square>
 * 
 * 
 */

import java.util.*;

class SquareNumber {
  public static void main(String[] args) {

    System.out.print("Enter an integer: ");

    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();

    int i = 1;
    while (i*i < num) {
      i++;
    }

    if (i*i == num) {
      System.out.println(num + " is a square number");
    } else {
      System.out.println(num + " is not a square number");
    }
  }
}