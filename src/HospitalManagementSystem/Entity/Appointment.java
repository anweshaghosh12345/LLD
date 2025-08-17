package HospitalManagementSystem.Entity;

import javax.print.Doc;
import java.time.LocalDate;

public class Appointment {
    private Integer appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDate date;

    public Appointment(Integer appointmentId, Patient patient,
                       Doctor doctor, LocalDate date) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    public Integer getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }


    public Doctor getDoctor() {
        return doctor;
    }


    public LocalDate getDate() {
        return date;
    }

}
