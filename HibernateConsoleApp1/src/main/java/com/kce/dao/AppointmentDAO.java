
package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.Appointment;
import com.kce.util.HibernateUtil;

public class AppointmentDAO {

    public void recordAppointment(Appointment appt) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        session.save(appt);

        tx.commit();
        session.close();
    }
}
