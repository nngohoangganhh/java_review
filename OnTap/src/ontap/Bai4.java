package ontap;

import java.util.ArrayList;
import java.util.List;

public class Bai4 {
    public static void main(String[] args) {
        List<String> nameList = new ArrayList<>();
       String[] inputNames = {"hoang anh","anh ngo","tuyen","duy","anh","Long","sơn"};
        for (String name : inputNames) {
            if(name.length() == 3){
                nameList.add(name);
            }
        }
        System.out.println(" tên hợp lệ là:" + nameList);
    }
}


//import java.util.ArrayList;
//import java.util.List;
//
//public class Main {
//    public static void main(String[] args) {
//        List<String> namesList = new ArrayList<>();
//
//        // Giả sử có mảng dữ liệu đầu vào
//        String[] inputNames = {"An", "Bình", "Minh", "Tuấn", "Nam", "Khoa", "Đức"};
//
//        for (String name : inputNames) {
//            // Kiểm tra độ dài chuỗi bằng hàm length()
//            if (name.length() == 4) {
//                namesList.add(name); // Chỉ thêm nếu thỏa mãn điều kiện
//            }
//        }
//
//        System.out.println("Danh sách các tên có 4 ký tự: " + namesList);
//        // Kết quả: [Minh, Tuấn, Khoa]
//    }
//}

