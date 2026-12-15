// Method: Withdraw allows the user to take money out of an account. 
// (The money effectively dissapaers from the program and taken in real life)
package omnibank.actions;

import omnibank.input.ChooseOpenAccount;
import omnibank.input.ReadAmount;
import omnibank.model.Account;

public class Withdraw {
  public static void withdraw() {
    // ChooseOpenAccount method called for validation
    Account account = ChooseOpenAccount.chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to withdraw?");
    // readAmount input method called for validation
    double amount = ReadAmount.readAmount();
    // the actual withdrawal of money takes place, from the method within the
    // Account model.
    if (account.withdraw(amount)) {
      System.out.println("Withdrawal complete. " + account);
    } else {
      // appropriate error message
      System.out.println("You do not have enough money. " + account);
    }
  }
}
