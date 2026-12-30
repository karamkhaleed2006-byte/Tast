package Inheritance.University;

public class Employee extends Person {

    protected double salary;
    protected String job;

    public Employee(String name, int age, String address, double salary, String job) {
        super(name, age, address);
        this.salary = salary;
        this.job = job;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Job: " + job);
        System.out.println("Salary: " + salary);
    }
}