package HospitalManagementSystem.Entity;
import java.util.*;

public class Patient {
    private Integer id;
    private String  patientName;
    private int age;
    private String gender;
    private List<String> medicalHistory;

    public Patient(Integer id, String patientName, int age,
                   String gender) {
        this.id = id;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.medicalHistory = new ArrayList<>();
    }

    public void addMedicalHistory(String record){
        medicalHistory.add(record);
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setMedicalHistory(List<String> medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public Integer getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public List<String> getMedicalHistory() {
        return medicalHistory;
    }
}
