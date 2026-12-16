// This is the Java file for the Main class, where the program is ultimately run

package omnibank;

import java.util.Scanner;
import omnibank.actions.CreateUser;
import omnibank.input.HandleMenuSelection;
import omnibank.model.Account;
import omnibank.ui.PrintBanner;
import omnibank.ui.PrintMenu;

public class Main {
  // Stores all of the variables for the account and user creation
  public static Scanner scanner = new Scanner(System.in);
  public static String firstName = "";
  public static String middleName = "";
  public static String lastName = "";
  public static String email = "";
  public static String phone = "";
  public static String dob = "";
  public static String country = "";
  public static String occupation = "";
  public static String income = "";
  public static String postcode = "";
  public static String[] accountTypes = { "Current", "Savings", "Investment" };
  public static Account[] accounts = new Account[3];

  // Method: This is the main method which runs when the program starts / iterates
  // options to keep the program alive as long as the user desires.
  public static void main(String[] args) {
    // When the program starts, these two methods must always run
    PrintBanner.printBanner();
    CreateUser.createUser();

    String option = "";

    // The menu is iterated as is constantly used to control program flow by the
    // user's own discretion
    while (!option.equals("q")) {
      PrintMenu.printMenu();
      option = HandleMenuSelection.handleMenuSelection();
    }

    // Thank you message to be nice
    System.out.println("Thank you for banking with Omni Bank.");
  }
}