package omnibank.actions;
// Method: 

import omnibank.input.ReadAmount;
import omnibank.input.ChooseOpenAccount;
import omnibank.model.Account;

public class Deposit {
  public static void deposit() {
    Account account = ChooseOpenAccount.chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to deposit?");
    double amount = ReadAmount.readAmount();
    account.deposit(amount);
    System.out.println("Deposit complete. " + account);
  }
}
