// Method: UI method to display the users data to prove input was successful
package omnibank.ui;

import omnibank.Main;

public class ViewDetails {
  public static void viewDetails() {
    System.out.println();
    System.out.println("--- Your Details ---");
    System.out.println("Full name: " + Main.firstName + " " + Main.middleName + " " + Main.lastName);
    System.out.println("Email: " + Main.email);
    System.out.println("Phone: " + Main.phone);
    System.out.println("Date of Birth: " + Main.dob);
    System.out.println("Country: " + Main.country);
    System.out.println("Occupation: " + Main.occupation);
    System.out.println("Income: £" + Main.income);
    System.out.println("Postcode: " + Main.postcode);
    System.out.println();
    System.out.println("--- Your Accounts ---");

    boolean hasAccount = false;

    // Loop through every account slot and print the ones that are open.
    // hasAccount records whether at least one account was printed.
    for (int i = 0; i < Main.accounts.length; i++) {
      if (Main.accounts[i] != null) {
        System.out.println(Main.accounts[i]);
        hasAccount = true;
      }
    }
    if (!hasAccount) {
      System.out.println("You have not opened any accounts yet.");
    }
  }
}