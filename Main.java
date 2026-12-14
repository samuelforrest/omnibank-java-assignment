// This is the Java file for the Main class, where the program starts
// The order of the menu kind of dictates the order of the methods in this file

// O - Open an account
// D - Deposit
// W - Withdraw
// T - Transfer between accounts
// H - Transaction history
// C - Compound interest calculator
// X - Close an accounts
// V - View your details
// Q - Quit the program

import java.util.Scanner;

public class Main {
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
    PrintBanner.printBanner();
    CreateUser.createUser();

    String option = "";

    while (!option.equals("q")) {
      PrintMenu.printMenu();
      option = HandleMenuSelection.handleMenuSelection();
    }

    System.out.println("Thank you for banking with Omni Bank.");
  }
}
