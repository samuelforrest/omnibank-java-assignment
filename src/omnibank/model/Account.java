package omnibank.model;

public class Account {
  private String type;
  private int accountNumber;
  private double balance;

  public Account(String type, double openingBalance) {
    this.type = type;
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
