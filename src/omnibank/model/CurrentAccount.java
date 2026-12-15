package omnibank.model;

public class CurrentAccount extends Account {
  // constant overdraft limit
  private static final double OVERDRAFT_LIMIT = 1000;

  // only the opening balance is needed, as a CurrentAccount always knows its own
  // type.
  public CurrentAccount(double openingBalance) {
    super("Current", openingBalance);
  }

  // overrides Account's withdraw- the Current account can go below 0, down to
  // -£1000, so the limit is the balance plus the overdraft
  @Override
  public boolean withdraw(double amount) {
    if (amount > balance + OVERDRAFT_LIMIT) {
      return false;
    }
    balance = balance - amount;
    return true;
  }
}
