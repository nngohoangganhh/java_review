package bai2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        BankAcount acount1 = new BankAcount("Hoàng Anh","1234",1000);
      BankAcount  acount2 = new BankAcount("Hoàng Anh Ngô","5678",10000);

        acount1.tranfer(acount2,300,"1234");
        acount2.printShow();
    }
}
