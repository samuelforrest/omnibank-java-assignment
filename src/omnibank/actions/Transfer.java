package omnibank.actions;
// Method:

import omnibank.input.ReadAmount;
import omnibank.input.ChooseOpenAccount;
import omnibank.model.Account;

public class Transfer {
  public static void transfer() {
    System.out.println("Transfer FROM:");
    Account from = ChooseOpenAccount.chooseOpenAccount();
    if (from == null) {
      return;
    }
    System.out.println("Transfer TO:");
    Account to = ChooseOpenAccount.chooseOpenAccount();
    if (to == null) {
      return;
    }
    if (from == to) {
      System.out.println("You cannot transfer to the same account.");
      return;
    }

    System.out.println("How much would you like to transfer?");
    double amount = ReadAmount.readAmount();
    if (from.withdraw(amount)) {
      to.deposit(amount);
      System.out.println("Transfer complete.");
      System.out.println(from);
      System.out.println(to);
    } else {
      System.out.println("You do not have enough money. " + from);
    }
  }
}