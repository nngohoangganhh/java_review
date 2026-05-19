package bai1;

public class Tester extends Employee implements Loginable {
    public Tester(String name, int baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public void login() {
        System.out.println (getName()+"TESTER login thành công" );
    }
    @Override
    public double calculateSalary() {
         return getBaseSalary() + 300;
    }
    @Override
    public void work() {
        System.out.println(getName()+"kiểm thử hệ thống");
    }

}
