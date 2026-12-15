// Method: This is the deposit method which allows the user to first choose from one of their accounts to deposit money into
package omnibank.actions;

import omnibank.input.ChooseOpenAccount;
import omnibank.input.ReadAmount;
import omnibank.model.Account;

public class Deposit {
  public static void deposit() {
    // Calls the method created to allow the user to input one of their currently
    // open accounts
    Account account = ChooseOpenAccount.chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to deposit?");
    // Calls the input method readAmount for number validation
    double amount = ReadAmount.readAmount();
    account.deposit(amount);
    System.out.println("Deposit complete. " + account);
  }
}
