package com.kce.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "APPOINTMENT_TBL")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appt_seq")
    @SequenceGenerator(
            name = "appt_seq",
            sequenceName = "APPOINTMENT_SEQ",
            allocationSize = 1)
    @Column(name = "appointmentID")
    private int appointmentID;

    @Column(name = "patientID")
    private String patientID;

    @Column(name = "doctorID")
    private String doctorID;

    @Temporal(TemporalType.DATE)
    @Column(name = "appointmentDate")
    private Date appointmentDate;

    @Column(name = "appointmentTime")
    private String appointmentTime;

    @Column(name = "status")
    private String status;

    // Getters and Setters

    public int getAppointmentID() {
        return appointmentID;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(String doctorID) {
        this.doctorID = doctorID;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}