# 🏦 Bank Management System

A desktop banking application built with **Java** and **JavaFX**, demonstrating core **Object-Oriented Programming** concepts including abstraction, inheritance, polymorphism, encapsulation, and custom exception handling.

## ✨ Features

- 👤 **Create Accounts** — Savings or Current type
- 💰 **Deposit & Withdraw** with input validation
- 🔁 **Transfer money** between accounts
- 📜 **Transaction History** for every account
- ⚠️ **Custom exceptions** for insufficient balance / invalid input
- 🎨 **Modern JavaFX UI** with custom CSS styling

## 🧩 OOP Concepts Demonstrated

| Concept | Where it's used |
|--------|-----------------|
| **Abstraction** | `Account` abstract class with abstract methods `getAccountType()` and `getMinimumBalance()` |
| **Inheritance** | `SavingsAccount` and `CurrentAccount` extend `Account` |
| **Polymorphism** | Subclasses override `getAccountType()` and `getMinimumBalance()` differently |
| **Encapsulation** | All fields are `private` with controlled access via methods |
| **Custom Exception** | `InsufficientBalanceException` for invalid withdrawals |

## 🛠️ Tech Stack

- **Language:** Java 17
- **UI Framework:** JavaFX 21
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA

## 📁 Project Structure

```
src/main/java/com/bank/
├── model/
│   ├── Account.java          (abstract base class)
│   ├── SavingsAccount.java   (4% interest, min balance 1000)
│   ├── CurrentAccount.java   (no minimum balance)
│   └── Transaction.java
├── exception/
│   └── InsufficientBalanceException.java
├── service/
│   └── BankService.java      (in-memory account store)
└── ui/
    ├── BankApp.java          (JavaFX entry point)
    ├── DashboardView.java    (main screen)
    ├── CreateAccountDialog.java
    ├── DepositDialog.java
    ├── WithdrawDialog.java
    ├── TransferDialog.java
    └── HistoryDialog.java
```

## 🚀 How to Run

### Prerequisites
- JDK 17 or higher
- Maven (or use IntelliJ's bundled Maven)

### From Command Line
```bash
mvn clean mvn javafx:run  
```

## 👨‍💻 Author

**Aman Gupta**
- GitHub: https://github.com/amangupt11
- LinkedIn: https://www.linkedin.com/in/aman-gupta-938a14225


