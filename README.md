# BankFlow — Java Banking System

A console-based banking application built with Core Java, JDBC, and MySQL.

## Features
- Create savings or current accounts
- Deposit and withdraw money (with overdraft protection)
- View transaction history per account
- View deposit/withdrawal totals using SQL GROUP BY
- Custom exceptions for invalid operations

## Tech Stack
- Java (Core Java, OOP, Exception Handling)
- JDBC
- MySQL

## Project Structure
```
src/bankflow/
├── Main.java                          ← Entry point / console menu
├── model/
│   ├── Account.java                   ← Account data class
│   └── Transaction.java               ← Transaction data class
├── dao/
│   ├── DBConnection.java              ← JDBC connection
│   ├── AccountDAO.java                ← SQL queries for accounts
│   └── TransactionDAO.java            ← SQL queries for transactions
├── service/
│   └── BankService.java               ← Business logic
└── exception/
    ├── AccountNotFoundException.java
    └── InsufficientFundsException.java
```

## Setup & Run

### 1. Set up the database
Open MySQL and run:
```sql
source schema.sql
```

### 2. Update DB credentials
In `src/bankflow/dao/DBConnection.java`, set your MySQL username and password:
```java
private static final String USER     = "root";
private static final String PASSWORD = "your_password";
```

### 3. Add MySQL JDBC Driver
Download `mysql-connector-j-x.x.x.jar` from https://dev.mysql.com/downloads/connector/j/
and add it to your classpath.

### 4. Compile and run
```bash
# From the src/ directory
javac -cp .;path/to/mysql-connector.jar bankflow/Main.java
java  -cp .;path/to/mysql-connector.jar bankflow.Main
```
On Linux/Mac, replace `;` with `:`.

## Sample Output
```
--- Menu ---
1. Create Account
2. Deposit
3. Withdraw
...

Enter choice: 2
Enter Account ID: 1
Enter deposit amount: Rs. 5000
Deposited Rs. 5000.00. New Balance: Rs. 15000.00
```
