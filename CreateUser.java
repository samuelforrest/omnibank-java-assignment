// Method: This is the createUser method which takes lots of information from
// the user, similarly to how brick and mortar banks such as Barclays and Lloyds
// do, in order to personalise the customer's experience and fulfil regulatory
// needs. All of the inputs here are then assigned to the variables declared in
// the Main class
public class CreateUser {
  public static void createUser() {
    System.out.println(
        "\nWe are about to ask you few personal questions in order to create a new user account with omnibank.\n\nThese are required to fulfill our regulatory obligations globally.");
    System.out.println("\nWhat is your first name?");
    Main.firstName = Main.scanner.nextLine();
    System.out.println("\nWhat is your middle name? (Leave empty if you have none)");
    Main.middleName = Main.scanner.nextLine();
    System.out.println("\nWhat is your last name?");
    Main.lastName = Main.scanner.nextLine();
    System.out.println("\nWhat is your email address? (Format: hello@example.com)");
    Main.email = Main.scanner.nextLine();
    System.out.println("\nWhat is your phone number? (Format: +441234567890)");
    Main.phone = Main.scanner.nextLine();
    System.out.println("\nWhat is your date of birth? (Format: DD/MM/YYYY)");
    Main.dob = Main.scanner.nextLine();
    System.out.println("\nWhat is your country of nationality?");
    Main.country = Main.scanner.nextLine();
    System.out.println("\nWhat is your occupation?");
    Main.occupation = Main.scanner.nextLine();
    System.out.println("\nWhat is your income, in GBP? (Format: 45000)");
    Main.income = Main.scanner.nextLine();
    System.out.println("\nWhat is your postcode? (Format: WA14 9AL)");
    Main.postcode = Main.scanner.nextLine();
    System.out.println("\nThank you, " + Main.firstName + ". Your profile has been created.");
  }
}