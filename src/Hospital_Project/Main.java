package Hospital_Project;

import java.util.Scanner;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        Hospital hospital = new Hospital();
        int chose=0;

        do {
            System.out.println("1- Add Doctor");
            System.out.println("2- Add Patient");
            System.out.println("3- Book Appointment");
            System.out.println("4- View All Appointments");
            System.out.println("5- Exit");
            chose = input.nextInt();
            input.nextLine();
            switch (chose){
                case 1:
                   try {
                       System.out.println("Enter Doctor ID: ");
                       String Id = input.nextLine();
                       System.out.println("Enter Doctor Name: ");
                       String Name = input.nextLine();
                       System.out.println("Enter Doctor Age: ");
                       int Age = input.nextInt();
                       input.nextLine();
                       System.out.println("Enter Specialization: ");
                       String spec = input.nextLine();
                       System.out.println("Enter Consultation Fee: ");
                       double fee = input.nextDouble();
                       input.nextLine();

                       Doctor doctor = new Doctor(Id, Name, Age, spec, fee);
                       hospital.addDoctor(doctor);

                       System.out.println("\n"+"-------------------------------"+"\n");
                   } catch (Exception e) {
                       System.out.println("Eror");
                       System.out.println( e.getMessage());

                   }
                    break;

                case 2:
                    try {
                        System.out.print("Enter Patient ID: ");
                        String pId = input.nextLine();
                        System.out.print("Enter Patient Name: ");
                        String pName = input.nextLine();
                        System.out.print("Enter Patient Age: ");
                        int pAge = input.nextInt();
                        input.nextLine();
                        System.out.print("Enter Illness: ");
                        String illness = input.nextLine();

                        Patient patient = new Patient(pId, pName, pAge, illness);
                        hospital.addPatient(patient);
                        System.out.println("\n"+"-------------------------------"+"\n");
                    }catch (Exception e) {
                        System.out.println("Eror");
                        System.out.println( e.getMessage());

                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter Doctor ID: ");
                        String docId = input.nextLine();
                        System.out.print("Enter Patient ID: ");
                        String patId = input.nextLine();
                        System.out.print("Enter Appointment Date: ");
                        String date = input.nextLine();

                        hospital.bookAppointment(docId, patId, date);
                        System.out.println("\n"+"-------------------------------"+"\n");
                    }catch (Exception e) {
                        System.out.println("Eror");
                        System.out.println( e.getMessage());
                    }
                    break;

                case 4:
                    hospital.displayAllAppointments();
                    System.out.println("\n"+"-------------------------------"+"\n");
                    break;

                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Chose Number in 1-5");
                    break;
            }
        }while (chose !=5);
    }
}
