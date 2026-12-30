package Inheritance.University;

public class HourlyEmployee extends Employee {

    private int hours;
    private double hourRate;

    public HourlyEmployee(String name, int age, String address, double salary, String job,
                          int hours, double hourRate) {
        super(name, age, address, salary, job);
        this.hours = hours;
        this.hourRate = hourRate;
    }

    public double calculatePay() {
        return hours * hourRate;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Hours: " + hours);
        System.out.println("Hour Rate: " + hourRate);
        System.out.println("Total Pay: " + calculatePay());
    }
}
