# Omni Bank – Digital Artefact

Omni Bank is a console-based banking app written in Java. I made it for my first Java programming assignment (6G4Z0044 Introduction to Programming, 2CWK50 Digital Artefact), as part of my degree apprenticeship with Manchester Metropolitan University and Barclays.

GitHub source code: [https://github.com/samuelforrest/omnibank-java-assignment](https://github.com/samuelforrest/omnibank-java-assignment)

## What's in this submission

| File / folder                        | What it is                                      |
| ------------------------------------ | ----------------------------------------------- |
| `src/omnibank/`                      | All of the Java source code                     |
| `test-cases.xlsx`                    | The test plan, with expected and actual results |
| `self-assesment-samuel-forrest.docx` | My self-assessment against the mark scheme      |
| `README.md`                          | This file                                       |
| `assignment-brief.pdf`               | The assignment brief, for reference             |

## How to run

You need a Java JDK (version 8 or later). From the project root folder (`omnibank-java-assignment`), run:

```bash
javac -d out $(find src -name "*.java")
java -cp out omnibank.Main
```

The `find` command works on macOS and Linux. On Windows, use Git Bash or WSL, or open the project in an IDE and run `omnibank.Main`.

The banner and menu use ANSI colour codes. Most terminals show them as blue text, but some older Windows consoles show the codes instead.

## Main Features / Menu

The program first gathers lots of the user's personal informaton as a bank would.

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

### Banking rules

- You can have one account of each type: Current, Savings and Investment.
- The Current account has a £1000 overdraft, so its balance can go down to -£1000. Savings and Investment accounts cannot go below £0.
- Amounts cannot be negative and can have at most 2 decimal places (pence).
- You cannot transfer money from an account into the same account.
- An overdrawn account cannot be closed until the overdraft is paid off.
- Everything is stored in memory only, so all data is deleted when the program quits.

## Core Required Programming Concepts Used

| Concept             | Where to find it                                                                                                                                                      |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Console output      | Every class. `PrintBanner`, `PrintMenu` and `ViewDetails` handle the main screens                                                                                     |
| User input          | A single shared `Scanner` in `Main`, used by `CreateUser`, `ReadAmount`, `ChooseAccountType` and others                                                               |
| Selection           | `switch` in `HandleMenuSelection`. `if` / `else if` / `else` throughout, e.g. `ChooseAccountType`                                                                     |
| Loops               | The menu `while` loop in `Main`, validation loops in `CreateUser` and `ReadAmount`, `for` loops in `ViewDetails` and `CompoundInterestCalculator`                     |
| Methods             | Each action is its own method. Reusable input methods are `ReadAmount`, `ChooseAccountType` and `ChooseOpenAccount`                                                   |
| Arrays              | `Main.accounts` (one slot per account type, `null` when not open), `Main.accountTypes`, and the days-in-month array in `CreateUser`                                   |
| Classes and objects | `Account` and `CurrentAccount` objects. Fields are private with getters, except `balance`, which is `protected` so `CurrentAccount` can apply its own withdrawal rule |
| Inheritance         | `CurrentAccount extends Account`                                                                                                                                      |
| Polymorphism        | `CurrentAccount` overrides `withdraw` to allow the overdraft. Code that calls `withdraw` on an `Account` gets the right rules automatically                           |
| Exception handling  | `try` / `catch (NumberFormatException)` when reading numbers                                                                                                          |
| Testing             | The test plan in `test-cases.xlsx`                                                                                                                                    |

### Extra features (beyond the taught syllabus)

- **Regular expressions (regex)** to validate the profile questions: names, email, phone number, date of birth, country, occupation, income and UK postcode
- **Real date checking** with leap years, and `java.time.LocalDate` to reject dates of birth in the future.
- **Inheritance and method overriding** for the Current account's overdraft.
- **Compound interest calculator.**
- **Coloured console output** with ANSI escape codes and an ASCII art banner
- **Git version control** throughout development consistenly and clear git commit messages.

## Project Strucutre

```
src/omnibank/
├── Main.java        Starts the program and runs the menu loop. Stores the user's details and accounts
├── actions/         What each menu option does: OpenAccount, Deposit, Withdraw, Transfer,
│                    CompoundInterestCalculator, CloseAccount, plus CreateUser
├── input/           Reading and checking user input: HandleMenuSelection, ChooseAccountType,
│                    ChooseOpenAccount, ReadAmount
├── model/           Account, and CurrentAccount, which extends it to add the overdraft
└── ui/              Printing the banner, the menu and the user's details
```

## References and help used

- [W3Schools Java tutorial](https://www.w3schools.com/java/default.asp)
- [Oracle Java tutorials](https://docs.oracle.com/javase/tutorial/)
- [regex101](https://regex101.com/), for building and testing regular expressions
- [Git documentation](https://git-scm.com/docs)
- [ChatGPT](https://chatgpt.com)
