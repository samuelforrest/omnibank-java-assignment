package omnibank.actions;
// Method:

import omnibank.Main;
import omnibank.input.ReadAmount;
import omnibank.input.ChooseAccountType;
import omnibank.model.Account;

public class OpenAccount {
  public static void openAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (Main.accounts[index] != null) {
      System.out.println("You already have a " + Main.accountTypes[index] + " account.");
      return;
    }
    System.out.println("How much would you like to deposit to start with?");
    double amount = ReadAmount.readAmount();
    Main.accounts[index] = new Account(Main.accountTypes[index], amount);
    System.out.println("Account opened: " + Main.accounts[index]);
  }
}