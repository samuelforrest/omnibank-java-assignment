// Model: Account stores an account's type, number and balance,
// and contains the methods that actually change the balance.
package omnibank.model;

public class Account {
  private String type;
  private int accountNumber;
  // protected so subclasses (e.g. CurrentAccount) can apply their own withdrawal
  // rules, while other classes still have to use deposit / withdraw
  protected double balance;

  public Account(String type, double openingBalance) {
    this.type = type;
    // generates a random 6-digit account number (100000 to 999999) (not used for
    // any implementation or logic though)
    this.accountNumber = (int) (Math.random() * 900000) + 100000;
    this.balance = openingBalance;
  }

  // returns the type of account when called
  public String getType() {
    return type;
  }

  // returns the accountnumber variable when called
  public int getAccountNumber() {
    return accountNumber;
  }

  // returns balance variable when called
  public double getBalance() {
    return balance;
  }

  // adds money to the account (amount already validated by ReadAmount)
  public void deposit(double amount) {
    balance = balance + amount;
  }

  // returns false without changing the balance if there is not enough money, used
  // within transfer / withdraw methods
  public boolean withdraw(double amount) {
    if (amount > balance) {
      return false;
    }
    balance = balance - amount;
    return true;
  }

  // shows the account when printed, with the balance to 2 decimal places
  public String toString() {
    return type + " Account (number " + accountNumber + "): £" + String.format("%.2f", balance);
  }
}