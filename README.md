# Omni Bank Account Digital Artefact

This is my bank account digital artefact, which I am making for my first Java programming assignment as part of my degree apprenticeship with Manchester Metropolitan University and Barclays.

This digital artefact will be marked in December 2026.

GitHub Source Code URL: [https://github.com/samuelforrest/omnibank-java-assignment](https://github.com/samuelforrest/omnibank-java-assignment)

## About the program

Omni Bank is a console-based banking app written in Java, everything is local and data is deleted after program is quitted. It incorporates the following programming concepts as required by the assignment:

- Classes
- Objects
- Inheritance
- Console Output
- Selection (if, else, switch)
- User input
- Methods
- Arrays / Indexes
- Testing
- Input handling and validation

In order to obtain extra marks, I incorporated these addition things:

- Git version control (good history on GitHub)
- Advanced OOP with the Current Account class extending / inheritance from Account class
- Learnt and implemented regex (regular expression) for input validation
- Colours for text
- Mathematical calculation for compound interest calculator

## Main Features / Menu

| Key | Option                       |
| --- | ---------------------------- |
| `O` | Open an account              |
| `D` | Deposit                      |
| `W` | Withdraw                     |
| `T` | Transfer                     |
| `C` | Compound interest calculator |
| `X` | Close an account             |
| `V` | View your details            |
| `Q` | Quit                         |

## Project structure

```
src/omnibank/
├── Main.java          Starts the program and runs the menu loop. Stores the user's details and accounts
├── actions/           What each menu option does (OpenAccount, Deposit, Withdraw, Transfer,
│                      CompoundInterestCalculator, CloseAccount) and CreateUser
├── input/             Reading and checking user input (HandleMenuSelection, ChooseAccountType,
│                      ChooseOpenAccount, ReadAmount)
├── model/             Account class, and CurrentAccount, which extends it (inheritance) to add the overdraft
└── ui/                Printing the banner, the menu and the user details (V)
```

## Testing

The test cases for my app are all in the spreadsheet `test-cases.xlsx`.

## Self Assesment

The self assesment document is in the word document `self-assessment-samuel-forrest`.

## How to run

Go into project root folder (just the folder itself omnibank-java-assignment), and then run this:

```bash
javac -d out $(find src -name "*.java")
java -cp out omnibank.Main
```

## Documentation & Help

[https://www.w3schools.com/java/default.asp](https://www.w3schools.com/java/default.asp)
[https://docs.oracle.com/javase/tutorial/](https://docs.oracle.com/javase/tutorial/)
[https://regex101.com/](https://regex101.com/)
[https://chatgpt.com](https://chatgpt.com)
[https://git-scm.com/docs](https://git-scm.com/docs)
[https://junit.org/](https://junit.org/)
