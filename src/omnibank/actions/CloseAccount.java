package omnibank.actions;
// Method:

import omnibank.Main;
import omnibank.input.ChooseAccountType;

public class CloseAccount {
  public static void closeAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (Main.accounts[index] == null) {
      System.out.println("You do not have a " + Main.accountTypes[index] + " account.");
      return;
    }

    System.out.println("Are you sure you want to close your " + Main.accounts[index] + "? (Y/N)");
    String confirm = Main.scanner.nextLine().toLowerCase();
    if (confirm.equals("y")) {
      System.out
          .println("£" + String.format("%.2f", Main.accounts[index].getBalance()) + " has been paid out to you.");
      Main.accounts[index] = null;
      System.out.println("Your " + Main.accountTypes[index] + " account has been closed.");
    } else {
      System.out.println("Your account has not been closed.");
    }
  }
}
