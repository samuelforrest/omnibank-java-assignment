package omnibank.model;

public class CurrentAccount extends Account {
  private int overdraftLimit;

  // only the opening balance is needed, as a CurrentAccount always knows its own
  // type.
  public CurrentAccount(double openingBalance) {
    super("Current", openingBalance);
  }
}
