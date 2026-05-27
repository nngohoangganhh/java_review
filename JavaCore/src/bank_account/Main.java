package bank_account;

import bank_account.BankAccount;
import bank_account.BankSystem;

public class Main {

    public static void main(String[] args) {

        BankSystem system = new BankSystem();

        BankAccount acc1 = new BankAccount(
                "Hoang Anh",
                "9999",
                "1234",
                10000
        );

        BankAccount acc2 = new BankAccount(
                "Nam",
                "8888",
                "5678",
                50000
        );

        system.addAccount(acc1);
        system.addAccount(acc2);

        system.showAllAccounts();

        System.out.println();

        BankAccount currentUser = system.login("9999", "1234");

        BankAccount receiver = system.findAccount("8888");

        currentUser.transfer(receiver, 5000, "1234");

        System.out.println();

        system.showAllAccounts();
    }
}