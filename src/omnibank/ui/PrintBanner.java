// Method: UI method which prints the Omni Bank logo in blue ASCII art when the program starts
package omnibank.ui;

public class PrintBanner {

  public static void printBanner() {

    final String BLUE = "\033[34m";
    final String RESET = "\033[0m";

    System.out.println(BLUE);

    System.out.println("  ===============================================================");
    System.out.println("  ");
    System.out.println("   ██████  ███    ███ ███    ██ ██ ██████   █████  ███    ██ ██   ██");
    System.out.println("  ██    ██ ████  ████ ████   ██ ██ ██   ██ ██   ██ ████   ██ ██  ██");
    System.out.println("  ██    ██ ██ ████ ██ ██ ██  ██ ██ ██████  ███████ ██ ██  ██ █████");
    System.out.println("  ██    ██ ██  ██  ██ ██  ██ ██ ██ ██   ██ ██   ██ ██  ██ ██ ██  ██");
    System.out.println("   ██████  ██      ██ ██   ████ ██ ██████  ██   ██ ██   ████ ██   ██");
    System.out.println("  ");
    System.out.println("  ===============================================================");
    System.out.println("                         OUR SERVICES");
    System.out.println("  ===============================================================");
    System.out.println();
    System.out.println("       [01]  ACCOUNT MANAGEMENT");
    System.out.println("             Open, close and view your accounts");
    System.out.println();
    System.out.println("       [02]  MONEY TRANSFERS");
    System.out.println("             Send and receive money between your accounts easily.");
    System.out.println();
    System.out.println("       [03]  TRANSACTION HISTORY");
    System.out.println("             Review and track your spending.");
    System.out.println();
    System.out.println("       [04]  COMPOUND INTEREST CALCULATIONS");
    System.out.println("             Predict the returns on your investments.");
    System.out.println();
    System.out.println("  ===============================================================");
    System.out.println("              SECURE  |  SIMPLE  |  ACCESSIBLE");
    System.out.println("  ===============================================================");

    System.out.println(RESET);
  }
}
