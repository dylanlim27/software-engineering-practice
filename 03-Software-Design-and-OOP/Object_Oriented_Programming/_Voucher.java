/*
 * 
 * A voucher has three attributes: name (word),
 * face value (int) and amount of vouchers (int)
 * 
 */

class Voucher {
  
  // Attributes
  private String name;
  private int value;
  private int amount;
  
  // Constructor
  public Voucher(String voucherName, int voucherValue, int voucherAmt) {
    name = voucherName;
    value = voucherValue;
    amount = voucherAmt;
  
  }
  
  // Return name of a voucher
  public String getName() {
    return name;  // stub
  }
  
  // Return face value of a voucher
  public int getValue() {
    return value;  // stub
  }
  
  // Return the number of vouchers
  public int getAmt() {
    return amount;  // stub
  }
  
  // Compute the number of vouchers to use given a price
  // such that there is no overpay
  public int useVoucher(int price) {

    int vouchersNeeded = price/value; 
    if (vouchersNeeded > amount) {
      return amount;
    } else {
      return vouchersNeeded;
    }
  }
}