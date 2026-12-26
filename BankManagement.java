/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bankaccount;
import java.util.Scanner;
import java.util.ArrayList;

class BankAccount {
    private String name;
    private int accountNumber;
    private double balance;

    ArrayList<String> history = new ArrayList<>();

    BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        balance += amount;
        history.add("Deposited: " + amount);
        System.out.println("Deposit Successful!");
    }

    void withdraw(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if (amount > balance)
            throw new IllegalArgumentException("Insufficient Balance");

        balance -= amount;
        history.add("Withdrawn: " + amount);
        System.out.println("Withdrawal Successful!");
    }

    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    void showHistory() {
        System.out.println("Transaction History:");
        for (String t : history) {
            System.out.println(t);
        }
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
    }
}

public class BankManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount acc = new BankAccount("Arun", 101, 5000);

        int choice = 0;

        do {
            System.out.println("\n--- Banking Management System ---");
            System.out.println("1. Account Details");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        acc.display();
                        break;

                    case 2:
                        System.out.print("Enter Amount: ");
                        double d = Double.parseDouble(sc.nextLine());
                        acc.deposit(d);
                        break;

                    case 3:
                        System.out.print("Enter Amount: ");
                        double w = Double.parseDouble(sc.nextLine());
                        acc.withdraw(w);
                        break;

                    case 4:
                        acc.checkBalance();
                        break;

                    case 5:
                        acc.showHistory();
                        break;

                    case 6:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 6);

        sc.close();
    }
}