package omnibank.input;
// Method: 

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
