// Method: OpenAccount allows a user to open an account of the type: current, investment or savings,
// only one of each. It uses methods such as ChooseAccountType and readAmount to set up the 
// account and add an initial deposit.
package omnibank.actions;

import omnibank.Main;
import omnibank.input.ChooseAccountType;
import omnibank.input.ReadAmount;
import omnibank.model.Account;

public class OpenAccount {
  public static void openAccount() {
    // Method ChooseAccountType to collect the users input
    int index = ChooseAccountType.chooseAccountType();
    // If that account is not equal to null, hence there is already an account for
    // that, alert the user and do not allow them to open another account
    if (Main.accounts[index] != null) {
      System.out.println("You already have a " + Main.accountTypes[index] + " account.");
      return;
    }
    // Allow user to deposit an initial amount
    System.out.println("How much would you like to deposit to start with?");
    // Use the method readAmount for verification of amount
    double amount = ReadAmount.readAmount();
    // Add the account to the model
    Main.accounts[index] = new Account(Main.accountTypes[index], amount);
    // Say which account the user opened
    System.out.println("Account opened: " + Main.accounts[index]);
  }
}