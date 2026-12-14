// Method: 

public class ChooseOpenAccount {
  public static Account chooseOpenAccount() {
    int index = ChooseAccountType.chooseAccountType();
    if (BankingApp.accounts[index] == null) {
      System.out.println("You do not have a " + BankingApp.accountTypes[index] + " account.");
    }
    return BankingApp.accounts[index];
  }
}
