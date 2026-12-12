# Expense-tracker
Java-based personal finance and budget tracker

# 💰 Expense Tracker
A console-based Expense Tracker application built using **Core Java**. This project helps users manage their daily expenses, organize spending by category, track monthly expenditure, and maintain records through file handling.

## 📌 About the Project

The Expense Tracker is a menu-driven Java application that allows users to perform basic expense management operations. It uses Object-Oriented Programming concepts and Java Collections to organize and manage expense records.

The application also uses file handling to save expense data permanently, allowing previously recorded expenses to be loaded whenever the program starts.

## ✨ Features

- **Add Expenses:** Record expenses with a title, amount, category, and date.
- **View Expenses:** Display all recorded expenses.
- **Search by ID:** Find a specific expense using its unique ID.
- **Search by Category:** Find expenses belonging to a particular category.
- **Update Expenses:** Modify existing expense details.
- **Delete Expenses:** Remove unwanted expense records.
- **Calculate Total:** Calculate the total amount spent.
- **Category-wise Summary:** View total expenditure for each category.
- **Monthly Summary:** Track expenses month by month.
- **Input Validation:** Prevent invalid amounts, empty fields, and incorrect inputs.
- **File Handling:** Save and load expense records using a text file.
- **Automatic ID Generation:** Assign unique IDs to expenses, including after restarting the application.

## 🛠️ Technologies Used

- Java
- Java Collections Framework
  - ArrayList
  - HashMap
  - TreeMap
- Java File Handling
- Exception Handling
- Java Time API (`LocalDate`, `YearMonth`)
- Visual Studio Code

## 📂 Project Structure

Expense Tracker/
│
├── Main.java
├── Expense.java
├── ExpenseManager.java
├── FileManager.java
├── expenses.txt
└── README.md
```

### Class Overview

| File | Responsibility |
|---|---|
| `Main.java` | Main menu and user interaction |
| `Expense.java` | Expense model and data encapsulation |
| `ExpenseManager.java` | Expense management operations and summaries |
| `FileManager.java` | Saving and loading expense records |
| `expenses.txt` | Persistent expense storage |

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) installed.
- Visual Studio Code or another Java IDE.
- Basic knowledge of running Java programs.

### Installation and Execution

**1. Clone the repository**

```bash
git clone https://github.com/sundus-25/Java-Expense-Tracker.git
```

**2. Navigate to the project directory**

```bash
cd Java-Expense-Tracker
```

**3. Compile the Java files**

```bash
javac *.java
```

**4. Run the application**

```bash
java Main
```

The application will display a menu in the terminal. Follow the instructions to manage your expenses.

## 💾 Data Storage

The application uses a text file named `expenses.txt` to store expense records.

Each expense is saved in the following format:

```text
ID,Title,Category,Amount,Date
```

Example:

```text
1,Groceries,Food,500.0,2026-12-12
2,Transport,Travel,150.0,2026-12-12
```

The application automatically loads previously saved records when it starts and updates the file whenever expenses are added, modified, or deleted.

## 📚 Java Concepts Practiced

This project helped me practice and implement:

- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- Methods and Method Overloading
- ArrayList and Collections
- HashMap and TreeMap
- Loops and Conditional Statements
- Switch Statements
- Exception Handling
- File Reading and Writing
- Input Validation
- LocalDate and YearMonth

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Designing a Java application using OOP principles.
- Organizing code into multiple classes.
- Managing data using Java Collections.
- Implementing CRUD operations.
- Working with file storage and data persistence.
- Handling invalid user inputs and exceptions.
- Building a complete menu-driven application.

## 🔮 Future Improvements

Potential enhancements include:

- Graphical user interface (GUI).
- Database integration using MySQL.
- Data visualization and spending charts.
- Exporting expense reports.
- User authentication.
- Web-based version using Java Spring Boot.

## 👩‍💻 Author

**[Sundus Arshad Rais]**

Aspiring Software Developer | Java Learner

GitHub: [Your GitHub Profile](https://github.com/sundus-25)

---

⭐ If you find this project useful, feel free to explore the repository!

*Built with Java and a lot of debugging.* 
