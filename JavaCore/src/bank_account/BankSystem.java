package bank_account;

import bank_account.exception.InsufficientBalanceException;
import bank_account.exception.InvalidPasswordException;

import java.util.ArrayList;
import java.util.List;

public class BankSystem {
    List<BankAccount> accounts;

    public BankSystem() {
        accounts = new ArrayList<>();
    }


    public void addAccount(BankAccount account) {
        if (account == null){
            throw new RuntimeException("Tài khoản không null");
        }
        BankAccount existedAccount = findAccount(account.getAccountNumber());

        if (existedAccount != null ){
            throw new RuntimeException("số tài khoản đã tồn tại ");
        }
        accounts.add(account);

    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount account : this.accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public void showAllAccounts() {
        for (BankAccount account : accounts) {
            System.out.println(account);
        }
    }

    public BankAccount login(String accountNumber, String password) {
             BankAccount acc = findAccount( accountNumber);

             if (acc == null){
                 throw new InsufficientBalanceException("tài khoản không tồn tại");
             }

             if (!acc.getPassword().equals(password)){
                 throw new InvalidPasswordException("mật khẩu không chính xác");
             }
              System.out.println("Đăng nhập thành công: "+acc.getOwnerName());
              return acc;
    }


}


