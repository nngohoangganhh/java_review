package bai2;

public class BankAcount {
    private String ownerName;
    private String password;
    private double balance;

    public BankAcount(String ownerName, String password, double balance) {
        this.ownerName = ownerName;
        this.password = password;
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAcount{" +
                "ownerName='" + ownerName + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }
    public void deposit(double amount) throws Exception {
        if (amount <= 0){
            throw new Exception("Số tiền không được âm");
        }else{
           this.balance = balance + amount;
        }
        System.out.println("số tiền đã nạp thành công là :"+this.balance);
    }
    public void withDraw(double amount,String password) throws Exception{
        if(!this.password.equals(password) ){
            throw new Exception("mật khẩu đã bị sai");
        }
        if(amount <= 0 ){
            throw new Exception("số tiền không dược âm");
        } else if (amount > balance){
            throw new Exception("rút tiền không hợp lệ");
        }else {
         this.balance= balance - amount;
        }
        System.out.println("số tiền đã rút thành công là: "+ this.balance);
    }
    public void tranfer(BankAcount receiver,double amount,String password) throws  Exception{
        if(!this.password.equals(password) ){
            throw new Exception("mật khẩu đã bị sai");
        }
        if(amount <= 0 ){
            throw new Exception("số tiền không dược âm");
        } else if (amount > balance){
            throw new Exception("rút tiền không hợp lệ");
        }else {

            balance-=amount;
            receiver.balance+=amount;
        }
        System.out.println("chuyển tien thanh cong ");

    }

    public void printShow(){
        System.out.println("Tên: "+ getOwnerName() + " Số dư: "+ getBalance() );
    }


}
