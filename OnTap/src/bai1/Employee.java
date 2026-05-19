package bai1;

public abstract class Employee {
    private String name;
    private int baseSalary;
    public Employee(String name, int baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public int getBaseSalary() {
        return baseSalary;
    }
    public String getName() {
        return name;
    }
    public abstract double calculateSalary();
    public abstract void work();
}
