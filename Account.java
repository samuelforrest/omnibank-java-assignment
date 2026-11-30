// A single bank account (current, savings or investment)
public class Account {
  private String type;
  private int accountNumber;
  private double balance;

  public Account(String type, double openingBalance) {
    this.type = type;
    // Give the account a random 6 digit account number
    this.accountNumber = (int) (Math.random() * 900000) + 100000;
    this.balance = openingBalance;
  }

  public String getType() {
    return type;
  }

  public int getAccountNumber() {
    return accountNumber;
  }

  public double getBalance() {
    return balance;
  }

  public void deposit(double amount) {
    balance = balance + amount;
  }

  // Returns false if there is not enough money in the account
  public boolean withdraw(double amount) {
    if (amount > balance) {
      return false;
    }
    balance = balance - amount;
    return true;
  }

  public String toString() {
    return type + " Account (number " + accountNumber + "): £" + String.format("%.2f", balance);
  }
}
