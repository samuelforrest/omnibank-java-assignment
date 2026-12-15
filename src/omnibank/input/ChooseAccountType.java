// Method: This is the chooseAccountType method which allows the user to choose

// which type of account for opening accounts / making transfers, this method is
// used within some of the other methods in this application. It simply reads
// the users choice using a Scanner and then applies that choice. It has
// appropriate error valudation, and automatically converts their choice to
// lowercase so that both a lowercase or uppercase character entry by the user
// will be accepted.
package omnibank.input;

import omnibank.Main;

public class ChooseAccountType {
  public static int chooseAccountType() {
    while (true) {
      System.out.println("Which account? C - Current, S - Savings, I - Investment");
      String choice = Main.scanner.nextLine().toLowerCase();
      if (choice.equals("c")) {
        return 0;
      } else if (choice.equals("s")) {
        return 1;
      } else if (choice.equals("i")) {
        return 2;
      }
      System.out.println("Invalid option, please try again.");
    }
  }
}
