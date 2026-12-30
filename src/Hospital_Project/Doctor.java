package Hospital_Project;

public class Doctor extends Person {
    private String specialization;
    private double consultationFee;

    public Doctor(String id, String name, int age, String specialization, double consultationFee) {
        super(id, name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("The Specialization  is "+specialization);
        System.out.println("The ConsultationFee is "+consultationFee );
    }

}
