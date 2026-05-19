package bai1;

public class Manager extends Employee implements  Loginable{
    public Manager(String name, int baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public double calculateSalary() {
        return getBaseSalary()+ 1000;
    }
    @Override
    public void work() {
        System.out.println(getName()+"quản lý dev và test");
    }
    @Override
    public void login() {
        System.out.println(getName()+"quản lý login thành công");
    }
}
