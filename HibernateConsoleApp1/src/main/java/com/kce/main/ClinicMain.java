package com.kce.main;

import java.util.Date;

import com.kce.bean.Appointment;
import com.kce.service.ClinicService;

public class ClinicMain {

    public static void main(String[] args) {

        ClinicService service = new ClinicService();

        Appointment appt = new Appointment();

        appt.setPatientID("P101");
        appt.setDoctorID("D10");
        appt.setAppointmentDate(new Date());
        appt.setAppointmentTime("10:30 AM");
        appt.setStatus("ACTIVE");

        service.addAppointment(appt);
    }
}