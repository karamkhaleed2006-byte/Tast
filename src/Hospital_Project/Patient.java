package Hospital_Project;

public class Patient extends Person{
    private String illness;

    public Patient(String id, String name, int age, String illness) {
        super(id, name, age);
        this.illness = illness;
    }

    public String getIllness() {
        return illness;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("The illness is "+illness);
    }
}
