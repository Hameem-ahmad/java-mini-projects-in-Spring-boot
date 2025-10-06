package com.billa.ahmad.atm;

import java.util.Scanner;

public class AtmController {

    private final AtmService atmService;

    public AtmController(AtmService atmService) {
        this.atmService = atmService;
    }

    public void startAtm() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to  ATM ");

        System.out.print("Enter your PIN: ");
        int Pin = scanner.nextInt();

        if (!atmService.checkPin(Pin)) {
            System.out.println(" Incorrect PIN");
            return;
        }

        System.out.println(" Login \n");

        boolean running = true;

        while (running) {
            System.out.println("Choose an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println(" Balance: " + atmService.checkBalance());
                case 2 -> {
                    System.out.print("Enter amount to deposit: ");
                    double dep = scanner.nextDouble();
                    if (atmService.deposit(dep))
                        System.out.println(" deposit " + dep);
                    else
                        System.out.println(" invalid amount");
                }
                case 3 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double wd = scanner.nextDouble();
                    if (atmService.withdraw(wd))
                        System.out.println(" withdrawn " + wd);
                    else
                        System.out.println("  invalid amount");
                }
                case 4 -> {
                    System.out.println(" exit");
                    running = false;
                }
                default -> System.out.println(" invalid choice");
            }
            System.out.println();
        }

        scanner.close();
    }
}
