package Hospital_Project;

public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private String data;

    public Appointment(Doctor doctor, Patient patient, String data) {
        this.doctor = doctor;
        this.patient = patient;
        this.data = data;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void displayDetails(){
        System.out.println("The Doter is "+doctor.getName());
        System.out.println("The Patient is "+patient.getName());
        System.out.println("The Date is "+data);
        System.out.println("--------------------");
    }
}
