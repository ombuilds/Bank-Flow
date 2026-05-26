-- BankFlow Database Schema
-- Run this file first before starting the application

CREATE DATABASE IF NOT EXISTS bankflow;
USE bankflow;

CREATE TABLE IF NOT EXISTS accounts (
    account_id   INT AUTO_INCREMENT PRIMARY KEY,
    holder_name  VARCHAR(100) NOT NULL,
    account_type ENUM('SAVINGS', 'CURRENT') NOT NULL,
    balance      DECIMAL(12, 2) NOT NULL DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    account_id     INT NOT NULL,
    type           ENUM('DEPOSIT', 'WITHDRAWAL') NOT NULL,
    amount         DECIMAL(12, 2) NOT NULL,
    timestamp      DATETIME NOT NULL,
    FOREIGN KEY (account_id) REFERENCES accounts(account_id)
);
