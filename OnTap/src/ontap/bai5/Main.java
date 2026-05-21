package ontap.bai5;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> danhsach = new ArrayList<>();

        danhsach.add(new Student("ANH",20,9));
        danhsach.add(new Student("anh ngô",19,7));
        danhsach.add(new Student("Hoàng Anh",18,7));

        for (Student hs : danhsach){
            if (hs.getScore() > 8){
                System.out.println(hs);
            }
        }
    }
}
