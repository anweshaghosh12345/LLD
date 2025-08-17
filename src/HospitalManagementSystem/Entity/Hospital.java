package HospitalManagementSystem.Entity;
import java.util.*;

public class Hospital {
    private final String hospitalName;
    private final String address;
    private final List<Doctor> doctors;
    private final List<Patient> patients;
    private final List<Appointment> appointments;

    public static class HospitalBuilder{
        private  String hospitalName;
        private String address;
        private List<Doctor> doctors=new ArrayList<>();
        private List<Patient> patients=new ArrayList<>();
        private List<Appointment> appointments=new ArrayList<>();

        public HospitalBuilder hospitalName(String hospitalName){
            this.hospitalName=hospitalName;
            return this;
        }
        public HospitalBuilder address(String address){
            this.address=address;
            return this;
        }
        public HospitalBuilder addDoctor(List<Doctor> doctor){
            this.doctors=doctor;
            return this;
        }
        public HospitalBuilder addPatient(List<Patient> patient){
            this.patients=patient;
            return this;
        }
        public HospitalBuilder addAppointment(List<Appointment> appointment){
            this.appointments=appointment;
            return this;
        }
        public Hospital build(){
            return new Hospital(this);
        }
    }

    public Hospital(HospitalBuilder hospitalBuilder) {
        this.hospitalName = hospitalBuilder.hospitalName;
        this.address = hospitalBuilder.address;
        this.patients=hospitalBuilder.patients;
        this.doctors =hospitalBuilder.doctors;
        this.appointments=hospitalBuilder.appointments;
    }
    public void addDoctor(Doctor doctor)
    {
        doctors.add(doctor);
    }
    public void addPatient(Patient patient){
        patients.add(patient);
    }
    public void addAppointment(Appointment appointment){
        appointments.add(appointment);
    }
    public Payment generateBill(Appointment appointment,double amount,String method){
        Payment payment=new Payment(amount,method);
        payment.markAsPaid();
        return payment;
    }
}
