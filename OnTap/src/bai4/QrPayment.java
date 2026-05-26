package bai4;

public class QrPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng tài khoản: "+amount);
    }
}
