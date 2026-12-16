// Method: UI method which prints the Omni Bank logo in blue ASCII art when the program starts
package omnibank.ui;

public class PrintBanner {

  public static void printBanner() {

    // ANSI Colouring
    final String BLUE = "\033[34m";
    final String RESET = "\033[0m";

    System.out.println(BLUE);

    System.out.println("===============================================================");
    System.out.println("");
    System.out.println("██████  ███    ███ ███    ██ ██ ██████   █████  ███    ██ ██   ██");
    System.out.println("██    ██ ████  ████ ████   ██ ██ ██   ██ ██   ██ ████   ██ ██  ██");
    System.out.println("██    ██ ██ ████ ██ ██ ██  ██ ██ ██████  ███████ ██ ██  ██ █████");
    System.out.println("██    ██ ██  ██  ██ ██  ██ ██ ██ ██   ██ ██   ██ ██  ██ ██ ██  ██");
    System.out.println(" ██████  ██      ██ ██   ████ ██ ██████  ██   ██ ██   ████ ██   ██");
    System.out.println();
    System.out.println("===============================================================");
    System.out.println("                 THE BANK FOR THE PEOPLE");
    System.out.println("===============================================================");

    System.out.println(RESET);
  }
}