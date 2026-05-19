package bai1;

public class Developer extends Employee implements Loginable {
    public Developer(String name, int baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public void login() {
        System.out.println(getName()+" dev login thành công");
    }
    @Override
    public double calculateSalary() {
     return  getBaseSalary()+ 500;
    }
    @Override
    public void work() {
        System.out.println(getName()+" dev backend ");
    }
}
