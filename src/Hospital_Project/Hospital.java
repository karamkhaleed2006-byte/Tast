package Hospital_Project;

import java.util.ArrayList;

public class Hospital {
    private ArrayList<Doctor> doctors= new ArrayList<>();
    private ArrayList <Patient> patients= new ArrayList<>();
    private ArrayList <Appointment> appointments = new ArrayList<>();

    private Doctor findDoctor(String id) {
        for (Doctor d : doctors) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    private Patient findPatient(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void addDoctor(Doctor doctor){
        if (findDoctor(doctor.getId()) !=null){
            System.out.println(" Error , ID Doctor is present ");
        }else {
            doctors.add(doctor);
            System.out.println("Doctor Added Successfully");
        }
    }

    public void addPatient(Patient patient){
        if (findPatient(patient.getId()) !=null){
            System.out.println(" Error , ID Patient is present ");
        }else {
             patients.add(patient);
             System.out.println("Patient Added Successfully");
        }
    }

    public void bookAppointment( String doctorId,String patientId, String date){
        Doctor doctor = findDoctor(doctorId);
        Patient patient = findPatient(patientId);


        if (patient == null || doctor == null) {
            System.out.println("Error: doctor or patient not found.");
            return;
        }else {
            appointments.add(new Appointment(doctor,patient,date));
            System.out.println("Successfully");
            return;
        }


    }

    public void displayAllAppointments(){
        for (Appointment a :appointments){
            a.displayDetails();
        }
    }

}
