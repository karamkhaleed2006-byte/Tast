package Inheritance.University;

public class Student extends Person {

    private int level;
    private String major;
    private double gpa;

    public Student(String name, int age, String address, int level, String major, double gpa) {
        super(name, age, address);
        this.level = level;
        this.major = major;
        this.gpa = gpa;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Level: " + level);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
    }
}