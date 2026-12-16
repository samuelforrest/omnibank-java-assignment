// Method: UI method to print the menu the user selects from
package omnibank.ui;

public class PrintMenu {
  public static void printMenu() {

    // Colouring
    final String BLUE = "\033[34m";
    final String RESET = "\033[0m";

    System.out.println(BLUE);

    System.out.println();
    System.out.println("What would you like to do?");
    System.out.println("O - Open an account");
    System.out.println("D - Deposit");
    System.out.println("W - Withdraw");
    System.out.println("T - Transfer between accounts");
    System.out.println("C - Compound interest calculator");
    System.out.println("X - Close an account");
    System.out.println("V - View your details");
    System.out.println("Q - Quit");

    System.out.println(RESET);
  }
}