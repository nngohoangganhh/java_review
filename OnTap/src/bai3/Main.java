package bai3;

import java.util.ArrayList;
import java.util.List;

public class  Main {
    public static void main(String[] args) {
        try {
            Order order = new Order("Hoàng Anh");
            order.addItem(new FoodItem("Pizza ", 10000, 3));
            order.addItem(new FoodItem("pizza ", 10000, 5));
            order.addItem(new FoodItem("Thịt lợn ",10000,7));
            order.addItem(new FoodItem("Thịt gà ",10000,7));
            order.addItem(new FoodItem("Thịt lợn ",10000,7));
            order.addItem(new FoodItem("Thịt lợn ",10000,7));
            order.showOrder();
            order.removeItem("Thịt mèo");
            System.out.println("--------XÁC NHẬN ĐƠN-----------");
            order.confirmOrder();
            System.out.println("--------TÌM MÓN----------------");
            FoodItem result = order.searchItem("cá chiên");
            if (result != null){
                System.out.println("tìm thấy món ăn: " + result);
            }else {
                System.out.println("không tìm thấy món ăn cần tìm");
            }
            System.out.println("--------Giao Hàng---------------");
            order.deliverOrder();
            System.out.println("--------Đơn sau cùng------------");
            order.showOrder();
        }catch (InvalidOrderException e ){
            System.out.println("Lỗi:"+e.getMessage());
        }finally {
            System.out.println("KẾT THÚC QUY TRÌNH CHÚC NGON MIỆNG");
        }
    }
}
