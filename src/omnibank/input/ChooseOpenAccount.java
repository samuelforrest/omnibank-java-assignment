// Method: Allows the user to choose their open account, takes the index 
// number from chooseAccountType, which is 0, 1 or 2 depending on account selected
package omnibank.input;

import omnibank.Main;
import omnibank.model.Account;

public class ChooseOpenAccount {
  public static Account chooseOpenAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (Main.accounts[index] == null) {
      System.out.println("You do not have a " + Main.accountTypes[index] + " account.");
    }
    return Main.accounts[index];
  }
}
