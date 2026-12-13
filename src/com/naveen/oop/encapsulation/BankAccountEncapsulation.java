package com.naveen.oop.encapsulation;

/**
 * <b>Encapsulation.</b>
 *
 * <p>The balance is {@code private}; the only way to change it is through methods that
 * enforce the rules (no negative deposits, no overdraft). Callers cannot corrupt the state
 * with {@code account.balance = -1}.
 *
 * <p>This object is also <i>mutable</i>: its state changes after creation. Compare with
 * {@code immutability.ImmutableClass}.
 */
public class BankAccountEncapsulation {

    static class BankAccount {
        private double balance;

        BankAccount(double openingBalance) {
            if (openingBalance < 0) {
                throw new IllegalArgumentException("opening balance cannot be negative");
            }
            this.balance = openingBalance;
        }

        void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("deposit must be positive");
                return;
            }
            balance += amount;
        }

        void withdraw(double amount) {
            if (amount <= balance) {
                balance -= amount;
            } else {
                System.out.println("insufficient balance for withdrawal of " + amount);
            }
        }

        double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.deposit(5000);
        account.withdraw(50_000); // rejected
        account.withdraw(500);
        System.out.println("balance: " + account.getBalance()); // 5500.0
    }
}
