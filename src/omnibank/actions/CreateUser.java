package omnibank.actions;
// Method: This is the createUser method which takes lots of information from

// the user, similarly to how brick and mortar banks such as Barclays and Lloyds
// do, in order to personalise the customer's experience and fulfil regulatory
// needs. All of the inputs here are then assigned to the variables declared in
// the Main class.
//
// While loop & String.matches check with regex (regular expression) to check if the string matches a regular expression
//   [A-Za-z]  means any one letter, upper or lower case
//   \\d       means any one digit (0-9)
//   {1,49}    means the thing before it must appear 1 to 49 times
//   +         means the thing before it must appear at least once
//   ?         means the thing before it is optional

import java.time.LocalDate;
import omnibank.Main;

public class CreateUser {
  public static void createUser() {
    System.out.println(
        "\nWe are about to ask you a few personal questions in order to create a new user account with Omni Bank.\n\nThese are required to fulfill our regulatory obligations globally.\n\nThese details are stored locally and deleted when the program is quit.");

    // First name: letters only, 1 to 49 characters (under 50).
    boolean valid = false;
    while (!valid) {
      System.out.println("\nWhat is your first name?");
      Main.firstName = Main.scanner.nextLine().trim();
      valid = Main.firstName.matches("[A-Za-z]{1,49}");
      if (!valid) {
        System.out.println("Error: Please enter your first name using letters only (under 50 characters).");
      }
    }

    // Middle name: letters only, under 50 characters. The minimum is 0 rather
    // than 1 because some people might not enter anything if they dont have a
    // middle name, so it would be 0
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your middle name? (Leave empty if you have none)");
      Main.middleName = Main.scanner.nextLine().trim();
      valid = Main.middleName.matches("[A-Za-z]{0,49}");
      if (!valid) {
        System.out
            .println(
                "Error: Please enter your middle name using letters only (under 50 characters), or leave it empty.");
      }
    }

    // Last name: letters only, 1 to 49 characters (under 50).
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your last name?");
      Main.lastName = Main.scanner.nextLine().trim();
      valid = Main.lastName.matches("[A-Za-z]{1,49}");
      if (!valid) {
        System.out.println("Error: Please enter your last name using letters only (under 50 characters).");
      }
    }

    // Email: characters, a @, characters, a dot, then at least two letters
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your email address? (Format: hello@example.com)");
      Main.email = Main.scanner.nextLine().trim();
      valid = Main.email.matches("[^@ ]+@[^@ ]+\\.[A-Za-z]{2,}");
      if (!valid) {
        System.out.println("Error: That email address is not in the right format. Example: hello@example.com");
      }
    }

    // Phone: a + sign followed by 10 to 15 digits
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your phone number? (Format: +441234567890)");
      Main.phone = Main.scanner.nextLine().trim();
      valid = Main.phone.matches("\\+\\d{10,15}");
      if (!valid) {
        System.out.println("Error: That phone number is not in the right format. Example: +441234567890");
      }
    }

    // Date of birth: DD/MM/YYYY. First the regex checks the format, then the day
    // and month are checked to make sure the date exists (e.g. 14/14/2026 or
    // 31/04/2000 are rejected). February has 29 days in a leap year: a year
    // divisible by 4, except century years unless they are divisible by 400.
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your date of birth? (Format: DD/MM/YYYY)");
      Main.dob = Main.scanner.nextLine().trim();
      valid = Main.dob.matches("\\d{2}/\\d{2}/\\d{4}");
      if (!valid) {
        System.out.println("Error: That date is not in the right format. Example: 15/06/1990");
      } else {
        // checks to see if date is formatted valid, but is not a real date: (fixes
        // TC-013 test)
        int day = Integer.parseInt(Main.dob.substring(0, 2));
        int month = Integer.parseInt(Main.dob.substring(3, 5));
        int year = Integer.parseInt(Main.dob.substring(6));
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        int[] daysInMonth = { 31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        valid = month >= 1 && month <= 12 && day >= 1 && day <= daysInMonth[month - 1];
        if (!valid) {
          System.out.println("Error: That date does not exist. Example: 15/06/1990");
        } else if (LocalDate.of(year, month, day).isAfter(LocalDate.now())) {
          // the date is real, but nobody can be born after today (fixes TC-062
          // test). LocalDate is only created here, once the date is known to exist,
          // because LocalDate.of throws an error for dates like 31/04/2000
          valid = false;
          System.out.println("Error: Your date of birth cannot be in the future.");
        }
      }
    }

    // Country: starts with a letter, then any mix of letters, spaces,
    // apostrophes and hyphens. The * means the 2nd part can appear as many times as
    // it wants or not
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your country of nationality?");
      Main.country = Main.scanner.nextLine().trim();
      valid = Main.country.matches("[A-Za-z][A-Za-z' -]*");
      if (!valid) {
        System.out.println("Error: Please enter your country using letters only.");
      }
    }

    // Occupation: the same pattern as the country
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your occupation?");
      Main.occupation = Main.scanner.nextLine().trim();
      valid = Main.occupation.matches("[A-Za-z][A-Za-z' -]*");
      if (!valid) {
        System.out.println("Error: Please enter your occupation using letters only.");
      }
    }

    // Income: digits only (1 to 9 of them), so a £ sign, commas,
    // a decimal point or a minus sign are all rejected. User can enter whatever
    // high they want though.
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your income, in GBP? (Format: 45000)");
      Main.income = Main.scanner.nextLine().trim();
      valid = Main.income.matches("\\d{1,9}");
      if (!valid) {
        System.out.println("Error: Please enter your income in whole pounds using digits only. Example: 45000");
      }
    }

    // Postcode: the UK format, e.g. WA14 9AL, That is 1 or 2
    // letters, a digit, an optional letter or digit, an optional space, then
    // a digit and 2 letters. It is converted to upper case first to standardise
    valid = false;
    while (!valid) {
      System.out.println("\nWhat is your postcode? (Format: WA14 9AL)");
      Main.postcode = Main.scanner.nextLine().trim().toUpperCase();
      valid = Main.postcode.matches("[A-Z]{1,2}\\d[A-Z\\d]? ?\\d[A-Z]{2}");
      if (!valid) {
        System.out.println("Error: That postcode is not in the right format. Example: WA14 9AL");
      }
    }

    // References user's first name to increase personalisation

    System.out.println("\nThank you, " + Main.firstName + ". Your profile has been created.");
  }
}