package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.Patient;
import com.kce.util.HibernateUtil;

public class PatientDAO {

    public Patient findPatient(String patientID) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Patient patient = session.get(Patient.class, patientID);

        session.close();
        return patient;
    }

    public void savePatient(Patient patient) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        session.save(patient);

        tx.commit();
        session.close();
    }
}