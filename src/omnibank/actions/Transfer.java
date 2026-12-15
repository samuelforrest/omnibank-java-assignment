// Method: Transfer allows the user to transfer money between their opened accounts
package omnibank.actions;

import omnibank.input.ChooseOpenAccount;
import omnibank.input.ReadAmount;
import omnibank.model.Account;

public class Transfer {
  public static void transfer() {
    System.out.println("Transfer From:");
    // Select from by using chooseOpenAccount input method (with validation)
    Account from = ChooseOpenAccount.chooseOpenAccount();
    if (from == null) {
      return;
    }
    System.out.println("Transfer To:");
    // Select from to by using chooseOpenAccount input method (with validation)
    Account to = ChooseOpenAccount.chooseOpenAccount();
    if (to == null) {
      return;
    }
    // They may accidently select to the same open account (e.g. curren to current )
    // and that is impossible
    if (from == to) {
      System.out.println("You cannot transfer to the same account.");
      return;
    }
    // no other if is required even if they have only 1 account total as the above
    // last if statement will have an error for that

    System.out.println("How much would you like to transfer?");
    // readAmount method for input validation
    double amount = ReadAmount.readAmount();
    // The actual methods from the account model to complete the changing of
    // balances to facilitate the transfer between the accounts
    if (from.withdraw(amount)) {
      to.deposit(amount);
      // Show where the transfer was done
      System.out.println("Transfer complete.");
      System.out.println(from);
      System.out.println(to);
    } else {
      // If not enough money, appropriate error message if that balance transfer was
      // impossible, says which account from did not have enough to complete this
      // transfer transaction.
      System.out.println("You do not have enough money. " + from);
    }
  }
}