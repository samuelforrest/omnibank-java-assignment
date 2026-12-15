package omnibank.actions;
// Method: this is the compound interest calculator. The user enters an initial

// deposit, a rate of return per year and the number of years, and the method
// shows how much the deposit grows to.

import omnibank.Main;
import omnibank.input.ReadAmount;

public class CompoundInterestCalculator {

  public static void compoundInterestCalculator() {
    System.out.println("How much is the initial deposit?");
    // use readAmount for auto checking from that method
    double deposit = ReadAmount.readAmount();
    double rate;

    // Input a valid rate of return which must be 0 to 100 inclusive
    while (true) {
      System.out.println("Enter the yearly rate of return in %:");
      String input = Main.scanner.nextLine();
      try {
        rate = Double.parseDouble(input);
        if (rate >= 0 && rate <= 100) {
          break;
        }
        System.out.println("The yearly return must be between 0 and 100.");
      } catch (NumberFormatException e) { // standard java function to output error if number not valid
        System.out.println("That is not a valid number.");
      }
    }

    // read the number of years as a whole number which must be between 0 to 100
    // inclusive.
    int years;
    while (true) {
      System.out.println("Enter the number of years:");
      String input = Main.scanner.nextLine();
      try {
        years = Integer.parseInt(input);
        if (years >= 1 && years <= 100) {
          break;
        }
        System.out.println("The number of years must be between 1 and 100.");
      } catch (NumberFormatException e) { // standard java function to output error if number not valid
        System.out.println("That is not a valid whole number.");
      }
    }

    // recursively loopingly add one year's interest at a time, so each year earns
    // interest on the
    // interest from the years before which is what compound interest does
    double finalAmount = deposit;
    for (int year = 1; year <= years; year++) {
      finalAmount = finalAmount + finalAmount * rate / 100;
    }
    double interestEarned = finalAmount - deposit;

    // String formatting to round to 2 decimal places as that is how money works.
    System.out.println("Final amount: £" + String.format("%.2f", finalAmount));
    System.out.println("Interest earned: £" + String.format("%.2f", interestEarned));
  }
}