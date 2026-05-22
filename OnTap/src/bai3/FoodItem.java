package bai3;

public class FoodItem   {
    private String name;
    private double price;
    private double quantity;

    public FoodItem(String name, double price, double quantity) {
        if (name == null || name.isBlank()){
            throw new InvalidOrderException("tên không được để trống ");
        }
       if (quantity < 0){
           throw new InvalidOrderException("số lượng không được âm");
       }
        if (price < 0){
            throw new InvalidOrderException("giá tiền không được âm");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public  String getName (){
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice(){
        return price * quantity;
    }


    @Override
    public String toString() {
        return  "Tên món: " + name + ",Gía tiền: " + price + ",Số lượng suất ăn: " + quantity;
    }


}
