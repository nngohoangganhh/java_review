package bai4;

public class Order {
    private Guest guest;
    private Drink drink;
    private Payment payment;
    private Staff staff;
    private OrderStatus status;

    public Order(Guest guest, Drink drink, Payment payment,Staff staff) {
        this.guest = guest;
        this.drink = drink;
        this.payment = payment;
        this.staff = staff;
        this.status = OrderStatus.PENDING;
    }

    public void processOrder(){

        System.out.println("--------ĐƠN HÀNG-------------------");
        status =OrderStatus.PROCESSING;
        System.out.println("Trạng Thái: "+ status);
        guest.order(drink.getName());
        System.out.println("Đơn hàng đang được xử lý");
        staff.makeDrink(drink.getName());
        payment.pay(drink.getPrice());
        status = OrderStatus.COMPLETED;
        System.out.println("Trạng thái: "+ status);
        System.out.println("--------HOÀN TẤT-------------------");
    }
}
