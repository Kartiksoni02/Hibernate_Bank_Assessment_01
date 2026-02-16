package com.capg.wallet.controller;

import java.util.Scanner;

import com.capg.wallet.service.WalletService;
import com.capg.wallet.service.WalletServiceImpl;

public class WalletController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        WalletService service = new WalletServiceImpl();

        while (true) {

            System.out.println("\n===== ABC BANK WALLET =====");
            System.out.println("Enter your choice:");
            System.out.println("1. Create Account");
            System.out.println("2. Show Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Enter Account Number:");
                long accNo = sc.nextLong();

                System.out.println("Enter Name:");
                String name = sc.next();

                System.out.println("Enter Mobile Number:");
                long mobile = sc.nextLong();

                System.out.println("Enter Initial Balance:");
                double bal = sc.nextDouble();

                service.createAccount(accNo, name, mobile, bal);
                System.out.println("Account Created Successfully");
                break;

            case 2:
                System.out.println("Enter Account Number:");
                accNo = sc.nextLong();
                System.out.println("Balance: " + service.showBalance(accNo));
                break;

            case 3:
                System.out.println("Enter Account Number:");
                accNo = sc.nextLong();
                System.out.println("Enter Amount:");
                double amt = sc.nextDouble();
                service.deposit(accNo, amt);
                System.out.println("Amount Deposited Successfully");
                break;

            case 4:
                System.out.println("Enter Account Number:");
                accNo = sc.nextLong();
                System.out.println("Enter Amount:");
                amt = sc.nextDouble();
                service.withdraw(accNo, amt);
                System.out.println("Amount Withdrawn Successfully");
                break;

            case 5:
                System.out.println("Thank You for Using ABC Bank");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}
