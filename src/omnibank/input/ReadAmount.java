// Method: This is the readAmount method which, for each of the methods related
// to the transfer of money, for example deposit, withdraw and transfer, it will
// perform appropriate validation of that amount

package omnibank.input;

import omnibank.Main;

public class ReadAmount {
  public static double readAmount() {
    while (true) {
      System.out.println("Enter an amount in £:");
      String input = Main.scanner.nextLine();
      try {
        double amount = Double.parseDouble(input);
        if (amount < 0) {
          System.out.println("The amount cannot be negative.");
        } else if (amount != Math.round(amount * 100) / 100.0) {
          // Fixes failed test and only allows 2 decimal places due to nature of money
          System.out.println("The amount can only have up to 2 decimal places. Example: 25.50");
        } else {
          return amount;
        }
      } catch (NumberFormatException e) {
        System.out.println("That is not a valid number.");
      }
    }
  }
}