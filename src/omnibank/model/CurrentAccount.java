package omnibank.model;

public class CurrentAccount extends Account {
  // constant overdraft limit
  private static final double OVERDRAFT_LIMIT = 1000;

  // only the opening balance is needed, as a CurrentAccount always knows its own
  // type.
  public CurrentAccount(double openingBalance) {
    super("Current", openingBalance);
  }
}
