/*
 * 
 * <Fill in a short description of this program>
 * 
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class SAT {
  
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter scores: ");

    int verbal = sc.nextInt();
    int maths = sc.nextInt();
    int writing = sc.nextInt();

    double IQ = computeIQScore(verbal, maths);
      
    System.out.println("The SAT score is in the " +  computePercentile(verbal, maths, writing) + " percentile.");
    
    System.out.println("The IQ score is " + String.format("%.2f", IQ));

    if (verbal > 600 && maths > 600 && writing > 600 || IQ >= 120) {
      System.out.println("Wow, this is amazing!");
    }
    
  }
  
  // <Write a short description of the method here>
  public static int computePercentile(int verbal, int maths, int writing) {
      double SAT = verbal + maths + writing;
      int percentile = 0;

      if (SAT >= 2200) {
        percentile = 99;
      } else if (SAT >= 2000) {
        percentile = 95;
      } else if (SAT > 1500) {
        percentile = 50;
      } else {
        percentile = 10;
      }
      return percentile;
  }
  
  // <Write a short description of the method here>
  public static double computeIQScore(int verbal, int maths) {
    double IQ = (0.095 * maths) + (0.003 * verbal) + 50.241;
    return IQ;  // stub, to be replaced by your code
  }
}