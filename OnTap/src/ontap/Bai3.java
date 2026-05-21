package ontap;

public class Bai3 {
    public static void main(String[] args) {
        int[] a= {3,7,2,9,5};
        int max  = a[0];
        for (int i = 1; i <a.length;i++){
            if (a[i] > max){
                max = a[i];
            }
        }
        System.out.println("số lớn nhất là : " + max);
    }
}
