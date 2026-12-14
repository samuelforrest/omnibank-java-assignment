// Method:

public class ViewDetails {
  public static void viewDetails() {
    System.out.println();
    System.out.println("--- Your Details ---");
    System.out.println("Full name: " + BankingApp.firstName + " " + BankingApp.middleName + " " + BankingApp.lastName);
    System.out.println("Email: " + BankingApp.email);
    System.out.println("Phone: " + BankingApp.phone);
    System.out.println("Date of Birth: " + BankingApp.dob);
    System.out.println("Country: " + BankingApp.country);
    System.out.println("Occupation: " + BankingApp.occupation);
    System.out.println("Income: £" + BankingApp.income);
    System.out.println("Postcode: " + BankingApp.postcode);
    System.out.println();
    System.out.println("--- Your Accounts ---");

    boolean hasAccount = false;

    for (int i = 0; i < BankingApp.accounts.length; i++) {
      if (BankingApp.accounts[i] != null) {
        System.out.println(BankingApp.accounts[i]);
        hasAccount = true;
      }
    }
    if (!hasAccount) {
      System.out.println("You have not opened any accounts yet.");
    }
  }
}
