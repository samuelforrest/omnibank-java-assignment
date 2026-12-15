package input;
// Method: This reads the user's menu choice and runs the matching action. The

// choice is returned so that main's loop can see when the user has chosen to
// quit.

import Main;
import actions.CloseAccount;
import actions.CompoundInterestCalculator;
import actions.Deposit;
import actions.OpenAccount;
import actions.Transfer;
import actions.ViewDetails;
import actions.Withdraw;

public class HandleMenuSelection {
  public static String handleMenuSelection() {
    String option = Main.scanner.nextLine().toLowerCase();
    switch (option) {
      case "o":
        OpenAccount.openAccount();
        break;
      case "d":
        Deposit.deposit();
        break;
      case "w":
        Withdraw.withdraw();
        break;
      case "t":
        Transfer.transfer();
        break;
      case "c":
        CompoundInterestCalculator.compoundInterestCalculator();
        break;
      case "x":
        CloseAccount.closeAccount();
        break;
      case "v":
        ViewDetails.viewDetails();
        break;
      case "q":
        // break the program / end as it is quit
        break;
      default:
        System.out.println("Invalid option, please try again.");
        break;
    }
    return option;
  }
}