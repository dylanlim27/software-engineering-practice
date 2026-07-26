/*
 * 
 * <Fill in a short description of this program>
 * 
 * 
 * <Type your name here>
 */

import java.util.Scanner;

class Coins {
  
  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter amount in cents: ");

    int amount = sc.nextInt();

    int coinsNeeded = computeCoins(amount);
    
    System.out.println("Minimum number of coins needed: " + coinsNeeded);

    sc.close();
  }

  public static int computeCoins (int amount) {
    int coinsNeeded = 0;

    coinsNeeded += amount / 100;
    int remainingAmountFor50 = amount % 100;

    coinsNeeded += remainingAmountFor50 / 50;
    int remainingAmountFor20 = amount % 50;

    coinsNeeded += remainingAmountFor20 / 20;
    int remainingAmountFor10 = amount % 20;

    coinsNeeded += remainingAmountFor10 / 10;
    int remainingAmountFor5 = amount % 10;

    coinsNeeded += remainingAmountFor5 / 5;
    int remainingAmountFor1 = amount % 5;

    coinsNeeded += remainingAmountFor1 / 1;

    return coinsNeeded;
  }
}