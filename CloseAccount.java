// Method:

public class CloseAccount {
  public static void closeAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (BankingApp.accounts[index] == null) {
      System.out.println("You do not have a " + BankingApp.accountTypes[index] + " account.");
      return;
    }

    System.out.println("Are you sure you want to close your " + BankingApp.accounts[index] + "? (Y/N)");
    String confirm = BankingApp.scanner.nextLine().toLowerCase();
    if (confirm.equals("y")) {
      System.out
          .println("£" + String.format("%.2f", BankingApp.accounts[index].getBalance()) + " has been paid out to you.");
      BankingApp.accounts[index] = null;
      System.out.println("Your " + BankingApp.accountTypes[index] + " account has been closed.");
    } else {
      System.out.println("Your account has not been closed.");
    }
  }
}
