// Method: This is the createUser method which takes lots of information from
// the user, similarly to how brick and mortar banks such as Barclays and Lloyds
// do, in order to personalise the customer's experience and fulfil regulatory
// needs. All of the inputs here are then assigned to the variables declared in
// the BankingApp class
public class CreateUser {
  public static void createUser() {
    System.out.println(
        "\nWe are about to ask you few personal questions in order to create a new user account with omnibank.\n\nThese are required to fulfill our regulatory obligations globally.");
    System.out.println("\nWhat is your first name?");
    BankingApp.firstName = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your middle name?");
    BankingApp.middleName = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your last name?");
    BankingApp.lastName = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your email address?");
    BankingApp.email = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your phone number?");
    BankingApp.phone = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your date of birth? (Format: DD/MM/YYYY)");
    BankingApp.dob = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your country of nationality? (Format: +441234567890)");
    BankingApp.country = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your occupation?");
    BankingApp.occupation = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your income, in GBP? (Format: 45000)");
    BankingApp.income = BankingApp.scanner.nextLine();
    System.out.println("\nWhat is your postcode? (Format: WA14 9AL)");
    BankingApp.postcode = BankingApp.scanner.nextLine();
    System.out.println("\nThank you, " + BankingApp.firstName + ". Your profile has been created.");
  }
}