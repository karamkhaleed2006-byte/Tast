package Inheritance.University;

public class SalariedEmployee extends Employee {

    private double bonus;
    private double deduction;

    public SalariedEmployee(String name, int age, String address, double salary,
                            String job, double bonus, double deduction) {
        super(name, age, address, salary, job);
        this.bonus = bonus;
        this.deduction = deduction;
    }

    public double calculatePay() {
        return salary + bonus - deduction;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Bonus: " + bonus);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Pay: " + calculatePay());
    }
}
