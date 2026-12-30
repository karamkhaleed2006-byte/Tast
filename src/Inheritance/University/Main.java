package Inheritance.University;

public class Main {

    public static void main(String[] args) {

        Person person = new Person("Karam",20,"Gaza");
        person.print();
        Student student = new Student("Lina Khaled", 20, "Hebron", 2, "Computer Science", 3.6);
        student.print();
        Employee employee = new Employee("Lina Khaled", 20, "Hebron", 500,"Computer");
        employee.print();
        HourlyEmployee hourly = new HourlyEmployee("Omar Saleh", 28, "Nablus", 0, "Technician", 120, 15.5);
        hourly.print();
        SalariedEmployee salaried = new SalariedEmployee("Dana Yousef", 35, "Ramallah", 4000, "Accountant", 500, 150);
        salaried.print();

    }
}