package HospitalManagementSystem.service;

import HospitalManagementSystem.Entity.*;

import java.time.LocalDate;

public class Main {
    public static void main(String args[]){
        Hospital hospital=new Hospital.HospitalBuilder().hospitalName("CityHospital").address("ABC").build();
        Doctor doc1=new Doctor(1,"Dr. Amit","Cardio");
        doc1.addAvailability(LocalDate.now());

        Patient patient1=new Patient(101,"Anwesha",25,"F");
        hospital.addPatient(patient1);
        Appointment appt=new Appointment(5001,patient1,doc1,LocalDate.now());
        hospital.addAppointment(appt);
        Payment payment=hospital.generateBill(appt,500.0,"Card");
        System.out.println("Bill Status :"+payment.getStatus());

    }
}
