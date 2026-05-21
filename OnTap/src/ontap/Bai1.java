package ontap;
import java.util.Scanner;
public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tuổi:");
        int tuoi = sc.nextInt();
        if(tuoi< 18){
            System.out.println("chưa đủ tuổi");
        } else if (tuoi > 18 && tuoi < 60) {
            System.out.println("người lớn");
        }else {
            System.out.println(" người già");
        }
    }
}
