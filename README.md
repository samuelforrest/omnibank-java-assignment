# Omni Bank Account Digital Artefact

This is my bank account digital artefact, which I am making for my first Java programming assignment as part of my degree apprenticeship with Manchester Metropolitan University and Barclays.

This digital artefact will be marked in December 2026.

## Instructions for Digital Artefact

### Assignments

There will be 2 assignment submissions:
2CWK50 – Digital Artefact + Testing Document
1CWK50 – Report
See Deadlines via Moodle (STC

### 2CWK50 – Digital Artefact

We have already started giving one exercise per lab as ‘Digital Artefact’
Each week builds on the skills needed from the previous week.

The following skills will be evidenced through the digital artefact:

- Console output (Bootcamp)
- User input (Bootcamp)
- Selection (Bootcamp and Week 1)
- Loops (Week 2)
- Methods (Week 3)
- Arrays (Week 5)
- Testing (Week 6) (including a test case document in submission)
- Objects (Week 7-9)

Additionally we will reward features which extend the functionality of the code
These will require significantly more effort, and we do not expect all students to
complete these to get a passing grade.

The code you submit must be in an appropriate code style.
We have already discussed, e.g., indentation, variable names, etc.

- You should submit your work via Moodle
- You must submit a single zip file containing all your code for your final digital
  artefact + Testing template
- When you submit, you will be asked to propose a mark for your submission based
  on the features you have implemented. This will be reviewed and adjusted.
- Feedback on Digital Artefact exercises is available and encouraged during lab
  sessions
- Digital artefact exercises are very directed at early stage (It should be obvious if your
  code is correct)
- Later stage exercises will be more difficult and may require more support

### 1CWK50 – Report

- You will create a Blog post using a popular blogging platform, describing the work
  that you have undertaken for your digital artefact
- Your blog should contain a detailed walkthrough and description of your code
- The style of the blog post should be explanatory and informative in tone.
- You should consider that you are writing the blog post as an employee of a
  company who has been tasked to write a piece for the company website.
- You should use professional language in your blog post.
- All blog posts must be in English, although the style of language and your use of
  English including grammar and spelling will not be assessed.
- The expected word count is 1500 words (excluding any code).
- We will not mark content after the word limit.

### Contingency Submission

What if I didn’t submit anything for 2CWK50, but I still want to complete 1CWK50?
We will make a piece of code available as contingency code. You will need to work
on it anyway to get a good mark for this assessment.
This is available to any student. If you wish to use it, you will need to speak to Ayah.

## My Idea

My idea for the digital artefact is a bank account system in Java. It will allow users to:

- Create a current account
- Create a savings account
- Transfer money from current account to savings account
- Transfer money from savings account to current account
- Log transactions in and out, such as income and expenses
- View compound interest predictions

## How to Run

From the project root folder:

```
javac -d out $(find src -name "*.java")
java -cp out omnibank.Main
```

## Package Structure

- `omnibank` – `Main`, the entry point that starts the program
- `omnibank.model` – classes that hold the bank's data (`Account`)
- `omnibank.actions` – things the user can do that change data (open, close, deposit, withdraw, transfer, create user, compound interest)
- `omnibank.input` – reading and validating what the user types, including the menu choice
- `omnibank.ui` – printing to the screen and the menu
