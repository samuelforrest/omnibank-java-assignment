package omnibank.actions;
// Method:

import omnibank.input.ReadAmount;
import omnibank.input.ChooseOpenAccount;
import omnibank.model.Account;

public class Withdraw {
  public static void withdraw() {
    Account account = ChooseOpenAccount.chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to withdraw?");
    double amount = ReadAmount.readAmount();
    if (account.withdraw(amount)) {
      System.out.println("Withdrawal complete. " + account);
    } else {
      System.out.println("You do not have enough money. " + account);
    }
  }
}
