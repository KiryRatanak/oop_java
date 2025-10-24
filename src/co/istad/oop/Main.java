package co.istad.oop;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        Card card = new Card();
                card.setCardNo("123123");
                card.setCvv(777);
                card.setPin("3434");
                card.setOverLimit(BigDecimal.valueOf(3030));
                card.setCardType("Ratanak");
                card.setCreateAt(LocalDate.of(2020,10,10));
                card.setExpireAt(LocalDate.of(2030,10,10));

        SavingAccount account = new SavingAccount(
                "123123",
                "KiryRatanak",
                BigDecimal.valueOf(7070),
                LocalDate.of(2022, 10,10),
                10,
                card
        );

//        savingAccount.actName                                                                                                                                                                                                                                                                                        = "KIRY RATANAK";
//        savingAccount.actNo = "10";
//        savingAccount.balance = BigDecimal.valueOf(71);
//        savingAccount.createdAt = LocalDate.of(2007, 1, 1);
//        savingAccount.interestRate = 10;

        do {
            System.out.println("-------------------------------------------");
            System.out.println("Welcome to Banking system");
            System.out.println("-------------------------------------------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdrawal");
            System.out.println("3. Check Balance");
            System.out.println("0. Exit");

            System.out.print("Enter option: ");
            int option = Integer.parseInt(scanner.nextLine());
            System.out.println("-------------------------------------------");

            switch (option) {
                case 1 -> {
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    account.deposit(BigDecimal.valueOf(amount));
                    System.out.println();
                }
                case 2 -> {
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    account.withdrawal(BigDecimal.valueOf(amount));
                    System.out.println();
                }
                case 3 -> {
                    account.checkBalance();
                    System.out.println();
                }

                case 0 -> System.exit(0);
            }
        } while (true);

    }
}
