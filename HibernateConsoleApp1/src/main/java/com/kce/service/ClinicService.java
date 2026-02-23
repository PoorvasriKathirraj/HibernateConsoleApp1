package com.kce.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.Appointment;
import com.kce.util.HibernateUtil;

public class ClinicService {

    public void addAppointment(Appointment appointment) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            session.persist(appointment);

            tx.commit();
            System.out.println("✅ Appointment inserted successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}