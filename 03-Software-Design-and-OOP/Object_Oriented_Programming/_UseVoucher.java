/*
 * 
 * This program helps Mr. Tan to use a couple of vouchers
 * wisely together with cash such that there is no overpay anytime.
 * 
 */

import java.util.*;

class UseVoucher {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    
    System.out.print("Enter voucher name: ");
    String voucherName = scanner.nextLine();
  
    System.out.print("Enter voucher face value: $");
    int voucherValue = scanner.nextInt();
    
    System.out.print("Enter the number of vouchers: ");
    int voucherAmt = scanner.nextInt();
    
    // create a Voucher object with 3 values read
    
    System.out.print("Enter the price to pay: $");
    int price = scanner.nextInt();

    Voucher voucher = new Voucher(voucherName, voucherValue, voucherAmt);

    int vouchersToUse = voucher.useVoucher(price);
    int cashPayment = price - (vouchersToUse * voucher.getValue());

    // Call userVoucher() method to compute the number
    // of vouchers to be used
    
    System.out.println("Use " + vouchersToUse + " " + voucher.getName() + " voucher(s)");
    System.out.println("Cash payment: $" + cashPayment);
    System.out.println("There remains " + (voucher.getAmt()- vouchersToUse)+ " voucher(s)");
  }
}