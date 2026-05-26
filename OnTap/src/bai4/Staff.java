package bai4;

public class Staff extends Person {
    public Staff(String name, int age) {
        super(name, age);
    }
    public void makeDrink(String drinkName){
        System.out.println("Nhân viên: "+ this.getName() + " Đang pha chế đồ uống");
    }
}
