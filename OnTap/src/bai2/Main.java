package bai2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        List<BankAcount> acounts = new ArrayList<>();
        acounts.add(new BankAcount("Hoàng Anh","1234",1000));
        acounts.add(new BankAcount("Hoàng Anh","5678",10000));
        BankAcount acount = acounts.get(0);
        acount.printShow();
        acount.deposit(500);
        acount.withDraw(300,"1234");
    }
}
