// This is the Java file for the main BankingApp class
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

public class BankingApp {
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
    printBanner();
    createUser();

    String option = "";

    while (!option.equals("q")) {
      printMenu();
      option = handleMenuSelection();
    }

    System.out.println("Thank you for banking with Omni Bank.");
  }

  // Method: This prints the Omni Bank logo as ASCII art when the program starts.
  public static void printBanner() {
    System.out.println();
    System.out.println(" ██████  ███    ███ ███    ██ ██ ██████   █████  ███    ██ ██   ██ ");
    System.out.println("██    ██ ████  ████ ████   ██ ██ ██   ██ ██   ██ ████   ██ ██  ██  ");
    System.out.println("██    ██ ██ ████ ██ ██ ██  ██ ██ ██████  ███████ ██ ██  ██ █████   ");
    System.out.println("██    ██ ██  ██  ██ ██  ██ ██ ██ ██   ██ ██   ██ ██  ██ ██ ██  ██  ");
    System.out.println(" ██████  ██      ██ ██   ████ ██ ██████  ██   ██ ██   ████ ██   ██ ");
    System.out.println();
  }

  // Method: This reads the user's menu choice and runs the matching action. The
  // choice is returned so that main's loop can see when the user has chosen to
  // quit.
  public static String handleMenuSelection() {
    String option = scanner.nextLine().toLowerCase();
    switch (option) {
      case "o":
        openAccount();
        break;
      case "d":
        deposit();
        break;
      case "w":
        withdraw();
        break;
      case "t":
        transfer();
        break;
      case "x":
        closeAccount();
        break;
      case "v":
        viewDetails();
        break;
      case "q":
        // break the program / end as it is quit
        break;
      default:
        System.out.println("Invalid option, please try again.");
        break;
    }
    return option;
  }

  public static void printMenu() {
    System.out.println();
    System.out.println("What would you like to do?");
    System.out.println("O - Open an account");
    System.out.println("D - Deposit");
    System.out.println("W - Withdraw");
    System.out.println("T - Transfer between accounts");
    System.out.println("H - Transaction history");
    System.out.println("C - Compound interest calculator");
    System.out.println("X - Close an account");
    System.out.println("V - View your details");
    System.out.println("Q - Quit");
  }

  // Method: This is the createUser method which takes lots of information from
  // the user, similarly to how brick and mortar banks such as Barclays and Lloyds
  // do, in order to personalise the customer's experience and fulfil regulatory
  // needs. All of the inputs here are then assigned to the variables declared in
  // the BankingApp class
  public static void createUser() {
    System.out.println(
        "\nWe are about to ask you few personal questions in order to create a new user account with omnibank.\n\nThese are required to fulfill our regulatory obligations globally.");
    System.out.println("\nWhat is your first name?");
    firstName = scanner.nextLine();
    System.out.println("\nWhat is your middle name?");
    middleName = scanner.nextLine();
    System.out.println("\nWhat is your last name?");
    lastName = scanner.nextLine();
    System.out.println("\nWhat is your email address?");
    email = scanner.nextLine();
    System.out.println("\nWhat is your phone number?");
    phone = scanner.nextLine();
    System.out.println("\nWhat is your date of birth?");
    dob = scanner.nextLine();
    System.out.println("\nWhat is your country of nationality?");
    country = scanner.nextLine();
    System.out.println("\nWhat is your occupation?");
    occupation = scanner.nextLine();
    System.out.println("\nWhat is your income, in £ GBP?");
    income = scanner.nextLine();
    System.out.println("\nWhat is your postcode?");
    postcode = scanner.nextLine();
    System.out.println("\nThank you, " + firstName + ". Your profile has been created.");
  }

  // Method: This is the readAmount method which, for each of the methods related
  // to the transfer of money, for example deposit, withdraw and transfer, it will
  // perform appropriate validation of that amount
  public static double readAmount() {
    while (true) {
      System.out.println("Enter an amount in £:");
      String input = scanner.nextLine();
      try {
        double amount = Double.parseDouble(input);
        if (amount >= 0) {
          return amount;
        }
        System.out.println("The amount cannot be negative.");
      } catch (NumberFormatException e) {
        System.out.println("That is not a valid number.");
      }
    }
  }

  // Method: This is the chooseAccountType method which allows the user to choose
  // which type of account for opening accounts / making transfers, this method is
  // used within some of the other methods in this application. It simply reads
  // the users choice using a Scanner and then applies that choice. It has
  // appropriate error valudation, and automatically converts their choice to
  // lowercase so that both a lowercase or uppercase character entry by the user
  // will be accepted.
  public static int chooseAccountType() {
    while (true) {
      System.out.println("Which account? C - Current, S - Savings, I - Investment");
      String choice = scanner.nextLine().toLowerCase();
      if (choice.equals("c")) {
        return 0;
      } else if (choice.equals("s")) {
        return 1;
      } else if (choice.equals("i")) {
        return 2;
      }
      System.out.println("Invalid option, please try again.");
    }
  }

  public static Account chooseOpenAccount() {
    int index = chooseAccountType();
    if (accounts[index] == null) {
      System.out.println("You do not have a " + accountTypes[index] + " account.");
    }
    return accounts[index];
  }

  public static void openAccount() {
    int index = chooseAccountType();
    if (accounts[index] != null) {
      System.out.println("You already have a " + accountTypes[index] + " account.");
      return;
    }
    System.out.println("How much would you like to deposit to start with?");
    double amount = readAmount();
    accounts[index] = new Account(accountTypes[index], amount);
    System.out.println("Account opened: " + accounts[index]);
  }

  public static void deposit() {
    Account account = chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to deposit?");
    double amount = readAmount();
    account.deposit(amount);
    System.out.println("Deposit complete. " + account);
  }

  public static void withdraw() {
    Account account = chooseOpenAccount();
    if (account == null) {
      return;
    }
    System.out.println("How much would you like to withdraw?");
    double amount = readAmount();
    if (account.withdraw(amount)) {
      System.out.println("Withdrawal complete. " + account);
    } else {
      System.out.println("You do not have enough money. " + account);
    }
  }

  public static void transfer() {
    System.out.println("Transfer FROM:");
    Account from = chooseOpenAccount();
    if (from == null) {
      return;
    }
    System.out.println("Transfer TO:");
    Account to = chooseOpenAccount();
    if (to == null) {
      return;
    }
    if (from == to) {
      System.out.println("You cannot transfer to the same account.");
      return;
    }

    System.out.println("How much would you like to transfer?");
    double amount = readAmount();
    if (from.withdraw(amount)) {
      to.deposit(amount);
      System.out.println("Transfer complete.");
      System.out.println(from);
      System.out.println(to);
    } else {
      System.out.println("You do not have enough money. " + from);
    }
  }

  public static void closeAccount() {
    int index = chooseAccountType();
    if (accounts[index] == null) {
      System.out.println("You do not have a " + accountTypes[index] + " account.");
      return;
    }

    System.out.println("Are you sure you want to close your " + accounts[index] + "? (Y/N)");
    String confirm = scanner.nextLine().toLowerCase();
    if (confirm.equals("y")) {
      System.out.println("£" + String.format("%.2f", accounts[index].getBalance()) + " has been paid out to you.");
      accounts[index] = null;
      System.out.println("Your " + accountTypes[index] + " account has been closed.");
    } else {
      System.out.println("Your account has not been closed.");
    }
  }

  public static void compoundInterestCalculator() {
  }

  public static void transactionHistory() {

  }

  public static void viewDetails() {
    System.out.println();
    System.out.println("--- Your Details ---");
    System.out.println("Full name: " + firstName + " " + middleName + " " + lastName);
    System.out.println("Email: " + email);
    System.out.println("Phone: " + phone);
    System.out.println("Date of Birth: " + dob);
    System.out.println("Country: " + country);
    System.out.println("Occupation: " + occupation);
    System.out.println("Income: £" + income);
    System.out.println("Postcode: " + postcode);
    System.out.println();
    System.out.println("--- Your Accounts ---");

    boolean hasAccount = false;

    for (int i = 0; i < accounts.length; i++) {
      if (accounts[i] != null) {
        System.out.println(accounts[i]);
        hasAccount = true;
      }
    }
    if (!hasAccount) {
      System.out.println("You have not opened any accounts yet.");
    }
  }
}