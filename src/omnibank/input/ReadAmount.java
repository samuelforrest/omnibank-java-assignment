package omnibank.input;

import omnibank.Main;

// Method: This is the readAmount method which, for each of the methods related
// to the transfer of money, for example deposit, withdraw and transfer, it will
// perform appropriate validation of that amount

public class ReadAmount {
  public static double readAmount() {
    while (true) {
      System.out.println("Enter an amount in £:");
      String input = Main.scanner.nextLine();
      try {
        double amount = Double.parseDouble(input);
        if (amount >= 0) {
          return amount;
        }
        System.out.println("The amount cannot be negative.");
      } catch (NumberFormatException e) {
        System.out.println("That is not a valid number.");
      }
    }
  }
}