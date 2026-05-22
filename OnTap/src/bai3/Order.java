package bai3;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String customerName;
    private List<FoodItem> items;
    private OrderStatus status ;

    public Order(String customerName) {
        if (customerName == null || customerName.isBlank()){
            throw new InvalidOrderException("Tên khách hàng không được trống ");
        }
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.status =OrderStatus.CREATED;
    }
    public void addItem(FoodItem item) {
      if (item == null){
          throw new InvalidOrderException(" mặt hàng không được trống ");
      }
        for (FoodItem currantItem : items) {
            if (currantItem.getName().equalsIgnoreCase(item.getName())){
                currantItem.setQuantity(currantItem.getQuantity()+ item.getQuantity());
                return;
            }
        }
        items.add(item);
    }
    public void removeItem(String name){
        FoodItem foodItem = null;
        for (FoodItem item : items){
            if (item.getName().equalsIgnoreCase(name.trim())){
                foodItem = item;
                break;
            }
        }
        if (foodItem == null){
            throw new InvalidOrderException("Không tìm thấy món ăn");
        }
        items.remove(foodItem);
    }
    public double calculateTotal(){
     double total = 0;
        for (FoodItem item : items) {
            total+=item.getTotalPrice();
        }
        return total;
    }

    public void confirmOrder(){
        if (items.isEmpty()){
            throw new InvalidOrderException(" không thể xác nhận đơn hàng ");
        }
        status =OrderStatus.CONFIRMED;
    }
    public void deliverOrder(){
        if (this.status != OrderStatus.CONFIRMED){
            throw new InvalidOrderException("Dơn hàng chưa được xác nhận");
        }
        status = OrderStatus.DELIVERED;
    }
    public FoodItem searchItem(String name){

        for (FoodItem item : items) {
            if(item.getName().equalsIgnoreCase(name)){
                return item;
            }
        }
        return null;
    }
    public void showOrder(){
        System.out.println("Khách: "+ customerName);
        System.out.println("Danh sách món: ");
        for (FoodItem item : items) {
            System.out.println("- "+item);
        }
        System.out.println("Tổng tiền: " +calculateTotal());
        System.out.println("Trạng thái: "+status);

    }

}
