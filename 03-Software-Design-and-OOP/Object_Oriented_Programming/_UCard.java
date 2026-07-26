/*
 * 
 * <This program generates a check number based on the user's input,
 * and then determines which branch the uCard number belongs to.>
 * 
 * 
 */

import java.util.*;

class UCard {
  // Generates a checking number, keeping in mind to multiply every second digt from the right by 2
  public static int generateCheckNumber(int uCardNumber) {

    int sum = 0; // To hold the sum of the digits
    boolean doubleDigit = false; // Flag to indicate whether to double the digit
    
    while (uCardNumber > 0) {
      int currentDigit = uCardNumber % 10; // extract the last digit
      uCardNumber /= 10; // remove the last digit

      if (doubleDigit) {
        currentDigit *= 2;
      
        // Split the digits
        if (currentDigit > 9) {
          currentDigit -= 9;
        }
      }

    sum += currentDigit; // add current digit to sum;
    doubleDigit = !doubleDigit; // toggle the flag to alternate between double digit and not doubling
    }

    return sum;
  }

  // Main method to display result
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter uCard Number: ");
    int uCard = sc.nextInt();
    int checkNumber = generateCheckNumber(uCard);

    System.out.println("The check number is " + checkNumber);
    
    if (checkNumber%7 == 0) {
      System.out.println("Valid");
      checkBranch(uCard);
    } else {
      System.out.println("Invalid");
    }

    sc.close();
  }

  // <Gets the first 2 digits of the uCard number>
  public static int firstTwoDigits(int uCard) {

    while (uCard >= 100) {
      uCard /= 10;
    }

    return uCard;
  }

  // <Checks which branch uCard belongs to>
  public static void checkBranch(int uCard) {
    int firstTwo = firstTwoDigits(uCard);

    if (firstTwo >= 31 && firstTwo <= 35) {
      System.out.println("Issued by East branch");
    } else if (firstTwo >= 51 && firstTwo <= 55) {
      System.out.println("Issued by West branch");
    } else
      System.out.println("Issued by Central branch");
  }
}


  