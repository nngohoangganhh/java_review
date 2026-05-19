package bai1;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Manager("hoàng anh ", 20000);
        System.out.println(e1.getName() + "salary " + e1.calculateSalary());
        e1.work();
        Employee e2 = new Developer("hoàng anh ngô ", 2000);
        System.out.println(e2.getName()+ "lương " + e2.calculateSalary());
        e2.work();
        Employee e3 = new Tester("anh ngô ",1000);
        System.out.println(e3.getName()+"lương " + e3.calculateSalary());
        e3.work();

    }
}