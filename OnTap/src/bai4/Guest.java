package bai4;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Guest extends  Person{

    private List<Drink> drinks = new ArrayList<>();
    public Guest(String name, int age) {
        super(name, age);
    }
    public void order(String drinkName){
        System.out.println("Khách Hàng: "+getName()+" Gọi đồ uống: "+ drinkName);
    }
    public void addDrink( Drink drink){
        drinks.add(drink);
    }

    public void showOrder(){
        System.out.println("--------------------Danh sách đồ uống----------------- ");
        for(Drink d: drinks){
            System.out.println(d.getName() +" - " +d.getPrice());
        }
    }
    public void totalPrice(){
        double total=0;

        for(Drink d:drinks){
            total+=d.getPrice();
        }
        System.out.println("Tổng tiền:"+ total);
    }
    public void searchDrink(String keyword){
        drinks.stream()
                .filter(drink -> drink.getName().toLowerCase().contains(keyword.toLowerCase()))
               // .forEach(System.out::println);
                .forEach( drink ->System.out.println(drink.getName()+ "-" +drink.getPrice()));
    }

    @Override
    public String toString() {
        return "Guest{" +
                "drinks=" + drinks +
                '}';
    }
}
