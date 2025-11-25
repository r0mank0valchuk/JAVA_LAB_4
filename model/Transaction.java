package ua.model;

import java.time.LocalDate;


public record Transaction(
        long id,
        TransactionType type,
        Account fromAccount,
        Account toAccount,
        double amount,
        LocalDate date
) {

    public Transaction {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        if (type == null) throw new IllegalArgumentException("type must not be null");
        if (amount <= 0) throw new IllegalArgumentException("amount must be > 0");
        if (date == null) date = LocalDate.now();
    }

    public static Transaction deposit(long id, Account to, double amount) {
        return new Transaction(id, TransactionType.DEPOSIT, null, to, amount, LocalDate.now());
    }

    public static Transaction withdrawal(long id, Account from, double amount) {
        return new Transaction(id, TransactionType.WITHDRAWAL, from, null, amount, LocalDate.now());
    }

    public static Transaction transfer(long id, Account from, Account to, double amount) {
        return new Transaction(id, TransactionType.TRANSFER, from, to, amount, LocalDate.now());
    }

    public static Transaction payment(long id, Account from, double amount) {
        return new Transaction(id, TransactionType.PAYMENT, from, null, amount, LocalDate.now());
    }
}
