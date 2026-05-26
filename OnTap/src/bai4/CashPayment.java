package bai4;

public class CashPayment implements Payment  {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng thẻ: "+ amount);
    }
}
