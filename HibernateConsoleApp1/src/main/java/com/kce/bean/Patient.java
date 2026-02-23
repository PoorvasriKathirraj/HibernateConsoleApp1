package com.kce.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "PATIENT_TBL")
public class Patient {

    @Id
    @Column(name = "PATIENT_ID")
    private String patientID;

    @Column(name = "PATIENT_NAME")
    private String patientName;

    private int age;
    private String gender;
    private String phone;

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}