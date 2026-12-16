// Method: This is the method which allows the user to close an account.

package omnibank.actions;

import omnibank.Main;
import omnibank.input.ChooseAccountType;

public class CloseAccount {
  public static void closeAccount() {
    // Calls the reusable chooseAccountType method to allow user to select account
    // they want to delete
    int index = ChooseAccountType.chooseAccountType();
    // Cannot delete account which does not exist, this is resulting error code
    if (Main.accounts[index] == null) {
      System.out.println("You do not have a " + Main.accountTypes[index] + " account.");
      return;
    }
    // An overdrawn account cannot be closed, otherwise the negative balance would
    // be "paid out" and the overdraft debt would disappear (fixes TC-052 test).
    // The user must pay it off first, e.g. by a deposit or transfer.
    if (Main.accounts[index].getBalance() < 0) {
      System.out.println("Your " + Main.accounts[index] + " is overdrawn. Please pay off the overdraft before closing it.");
      return;
    }
    // If succeeded in selection, there is a confirmation message sent to user which
    // also references the account which they selected using chooseAccountType
    // method earlier.
    System.out.println("Are you sure you want to close your " + Main.accounts[index] + "? (Y/N)");
    String confirm = Main.scanner.nextLine().toLowerCase();
    // Deletes the account type by simply setting that account to null, as an empty
    // slot tells the app that this account is freed up and available to make a new
    // one
    if (confirm.equals("y")) {
      // money is paid out to them, it is not just lost as that would be a bad bug.
      System.out.println("£" + String.format("%.2f", Main.accounts[index].getBalance()) + " has been paid out to you.");
      Main.accounts[index] = null;
      System.out.println("Your " + Main.accountTypes[index] + " account has been closed.");
    } else {
      System.out.println("Your account has not been closed.");
    }
  }
}