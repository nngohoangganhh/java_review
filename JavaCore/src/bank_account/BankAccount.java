package bank_account;

import bank_account.exception.InsufficientBalanceException;
import bank_account.exception.InvalidAmountException;
import bank_account.exception.InvalidPasswordException;

public class BankAccount {
    private String ownerName;
    private String accountNumber;
    private String password;
    private double balance;

    public BankAccount(String ownerName, String accountNumber, String password, double balance) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;
        this.password = password;
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPassword() {
        return password;
    }

    public boolean setPassword(String password) {
        this.password = password;
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
       if (amount <= 0){
           throw new InvalidAmountException("số tiền không được nhỏ hơn 0");
       }
       balance = balance + amount;

        System.out.println("Nạp thành công: " + amount);
        System.out.println("Số dư hiện tại: " + balance);
    }
    public void withdraw(double amount, String password) {
        if (!this.password.equals(password)) {
            throw new InvalidPasswordException("Mật khẩu không đúng");
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Số tiền phải lớn hơn 0");
        }

        if (balance < amount) {
            throw new InsufficientBalanceException("Số dư không đủ để rút");
        }

        balance = balance - amount;

        System.out.println("Rút thành công: " + amount);
        System.out.println("Số dư còn lại: " + balance);
    }

    public void transfer(BankAccount receiver, double amount, String password){
       if (receiver == null){
           throw new InsufficientBalanceException("Tài khoản người nhận không tồn tại ");
       }
       this.withdraw(amount,password);
       receiver.deposit(amount);
        System.out.println("Chuyển tiền thành công: "+ amount);
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }
}
