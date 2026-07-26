/*
 * 
 * <This program finds out the minimum number of coins needed for a given amount>
 * 
 * 
 */

import java.util.*;

class Coins {
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter amount in dollars: ");
    double amount = sc.nextDouble() * 100;
    
    int[] denoms = {100, 50, 20, 10, 5, 1};

    int[] counts = computeCoins((int) amount, denoms);

    int totalCoins = Arrays.stream(counts).sum();
    
    System.out.println("Minimum number of coins needed: " + totalCoins);

    for (int i = 0; i < denoms.length; i++)
    System.out.println("Denoms " + denoms [i] + "c: " + counts[i]);
    
  }
  
  // <This method determines the amoujnt of coins needed for a given amount>
  public static int[] computeCoins(int amount, int[] denoms) {
    // counts[0] will be the number of coins used for $1, etc.
    int[] counts = new int[denoms.length];  // all 0 by default

    for (int i = 0; i < denoms.length; i++) {
      while (amount >= denoms[i]) {
        amount -= denoms[i];
        counts[i]++;
      } 
    }
    return counts;
  }
}
