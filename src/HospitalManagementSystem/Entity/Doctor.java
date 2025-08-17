package HospitalManagementSystem.Entity;

import java.time.LocalDate;
import java.util.*;

public class Doctor {
    private Integer doctorId;
    private String doctorName;
    private String specialization;
    private List<LocalDate> availability;

    public Doctor(Integer doctorId, String doctorName,
                  String specialization) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.availability = new ArrayList<>();
    }

    public List<LocalDate> addAvailability(LocalDate date){
        availability.add(date);
        return availability;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public List<LocalDate> getAvailability() {
        return availability;
    }

    public void setAvailability(List<LocalDate> availability) {
        this.availability = availability;
    }
}
