// Method:

public class OpenAccount {
  public static void openAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (BankingApp.accounts[index] != null) {
      System.out.println("You already have a " + BankingApp.accountTypes[index] + " account.");
      return;
    }
    System.out.println("How much would you like to deposit to start with?");
    double amount = ReadAmount.readAmount();
    BankingApp.accounts[index] = new Account(BankingApp.accountTypes[index], amount);
    System.out.println("Account opened: " + BankingApp.accounts[index]);
  }
}
