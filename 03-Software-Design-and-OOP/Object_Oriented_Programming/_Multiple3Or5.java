/*
 * 
 * <Fill in a short description of this program>
 * 
 * 
 * <Type your name here>
 */

import java.util.*;

class Multiple3Or5 {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter n: ");

    int n = sc.nextInt();
    
    int multiple = checkNumber(n);
    
    System.err.println(multiple);

    sc.close();
  }

  public static int checkNumber(int n) {
    int count = 0;
    for (int i = 1; i < n; i++) {
      if (i % 3 == 0 || i % 5 == 0) {
        count++;
      }
    }
    return count;
  }
}

