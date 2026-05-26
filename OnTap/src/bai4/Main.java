package bai4;
public class Main {
    public static void main(String[] args) {
        Drink coffee = new Drink("Cà phê muối",30000);
        Drink tradao = new Drink("Trà Đào",20000);
        Drink bacsiu = new Drink("Bạc Sỉu",25000);
        Guest guest = new Guest("Hoang Anh",22);
        guest.addDrink(coffee);
        guest.addDrink(tradao);
        guest.addDrink(bacsiu);
        guest.showOrder();
        guest.totalPrice();
        guest.searchDrink("Bạc Sỉu");

    }
}
